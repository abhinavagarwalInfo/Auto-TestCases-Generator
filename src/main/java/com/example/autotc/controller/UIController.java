package com.example.autotc.controller;

import com.example.autotc.service.DomParser;
import com.example.autotc.service.PageFetcher;
import com.example.autotc.service.TestCaseGenerator;
import com.example.autotc.service.TestExecutor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

@Controller
public class UIController {

    private final PageFetcher fetcher = new PageFetcher();
    private final DomParser parser = new DomParser();
    private final TestCaseGenerator generator = new TestCaseGenerator();

    @GetMapping("/")
    public String home() { return "index"; }

    @PostMapping("/generate-tests")
    public String generateTests(@RequestParam("url") String url, Model model) {
        try {
            // use generator to produce tests. It should write file(s) into src/test/java/generatedtests/
            String generatedPath = generator.generateSmartTests(url);
            model.addAttribute("message", "Generated tests at: " + generatedPath);
            return "index";
        } catch (Exception e) {
            model.addAttribute("message", "Error generating tests: " + e.getMessage());
            return "index";
        }
    }

    @PostMapping("/run-tests")
    public String runTests(@RequestParam(value = "x", required = false) String x, Model model) {
        try {
            // find latest generated java test under src/test/java/generatedtests
            String projectDir = System.getProperty("user.dir");
            File dir = new File(projectDir, "src/test/java/generatedtests");
            if (!dir.exists() || !dir.isDirectory()) {
                model.addAttribute("message", "No generated test directory found!");
                return "index";
            }

            File[] files = dir.listFiles((d, name) -> name.startsWith("GeneratedTests") && name.endsWith(".java"));
            if (files == null || files.length == 0) {
                model.addAttribute("message", "No generated test files found! Please generate tests first.");
                return "index";
            }

            Arrays.sort(files, (f1, f2) -> Long.compare(f2.lastModified(), f1.lastModified()));
            File latest = files[0];

            // run tests (compiles + executes via TestNG) and get report path
            String reportAbsolutePath = TestExecutor.runGeneratedTests(latest.getAbsolutePath());

            // derive file name and redirect to /reports/{file}
            Path p = Paths.get(reportAbsolutePath);
            String fileName = p.getFileName().toString();

            System.out.println("****************** "+ fileName +" ******************");
            // Redirect to the resource-serving endpoint
            return "redirect:/reports/" + fileName;

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("message", "Error running tests: " + e.getMessage());
            return "index";
        }
    }

    @GetMapping("/reports/{fileName:.+}")
    @ResponseBody
    public ResponseEntity<Resource> getReport(@PathVariable("fileName") String fileName) throws Exception {
        Path reportPath = Paths.get(System.getProperty("user.dir"), "src", "main", "reports", fileName);
        System.out.println("Serving HTML report: " + reportPath);
        if (!Files.exists(reportPath)) {
            return ResponseEntity.notFound().build();
        }
        Resource resource = new FileSystemResource(reportPath);
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(resource);
    }

}
