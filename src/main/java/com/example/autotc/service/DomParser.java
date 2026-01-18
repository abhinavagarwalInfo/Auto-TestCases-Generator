package com.example.autotc.service;

import com.example.autotc.model.TestCase;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class DomParser {

    public List<TestCase> parse(String url, String html) {
        List<TestCase> cases = new ArrayList<>();
        try {
            Document doc = Jsoup.parse(html);

            // Links
            Elements links = doc.select("a[href]");
            for (Element a : links) {
                String text = a.text().trim();
                String href = a.absUrl("href");
                if (href.isEmpty()) continue;

                TestCase tc = new TestCase();
                tc.setId(UUID.randomUUID().toString());
                tc.setTitle("Validate link: " + (text.isEmpty() ? href : text));
                tc.setDescription("Ensure the link opens and loads without error.");
                tc.setSteps(Arrays.asList(
                        "Open browser and navigate to " + url,
                        "Click link with text: " + (text.isEmpty() ? href : text),
                        "Verify target page opens successfully"
                ));
                tc.setExpectedResult("Link should navigate to a valid page with HTTP 200");
                cases.add(tc);
            }

            // Buttons
            Elements buttons = doc.select("button, input[type=button], input[type=submit]"); 
            for (Element button : buttons) {
                String label = button.text().trim();
                if (label.isEmpty()) label = button.attr("value");
                if (label.isEmpty()) continue;

                TestCase tc = new TestCase();
                tc.setId(UUID.randomUUID().toString());
                tc.setTitle("Validate button: " + label);
                tc.setDescription("Ensure the button is visible and clickable.");
                tc.setSteps(Arrays.asList(
                        "Open browser and navigate to " + url,
                        "Locate button: " + label,
                        "Click the button and observe response"
                ));
                tc.setExpectedResult("Button click should trigger expected action");
                cases.add(tc);
            }

            // Images
            Elements images = doc.select("img");
            for (Element img : images) {
                String alt = img.attr("alt");
                String src = img.absUrl("src"); 
                if (src.isEmpty()) continue;

                TestCase tc = new TestCase();
                tc.setId(UUID.randomUUID().toString());
                tc.setTitle("Validate image: " + (alt.isEmpty() ? src : alt));
                tc.setDescription("Ensure the image is not broken and loads correctly.");
                tc.setSteps(Arrays.asList(
                        "Open browser and navigate to " + url,
                        "Verify image source: " + src,
                        "Ensure the image is displayed correctly"
                ));
                tc.setExpectedResult("Image should be visible and loaded successfully");
                cases.add(tc);
            }

            // Videos / Live TV
            Elements videos = doc.select("video, iframe[src*='youtube'], iframe[src*='live']");
            for (Element video : videos) {
                String src = video.hasAttr("src") ? video.absUrl("src") : video.baseUri();
                TestCase tc = new TestCase();
                tc.setId(UUID.randomUUID().toString());
                tc.setTitle("Validate live video playback: " + src);
                tc.setDescription("Ensure video/iframe loads and plays for a few seconds.");
                tc.setSteps(Arrays.asList(
                        "Open browser and navigate to " + url,
                        "Locate video/iframe with source: " + src,
                        "Trigger play() and verify playback for 5 seconds"
                ));
                tc.setExpectedResult("Video should play for at least 3 seconds without error");
                cases.add(tc);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return cases;
    }
}
