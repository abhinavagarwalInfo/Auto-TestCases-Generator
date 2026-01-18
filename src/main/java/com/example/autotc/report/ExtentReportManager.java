//package com.example.autotc.report;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
////import com.aventstack.extentreports.reporter.ExtentSparkReporter;
////import tech.grasshopper.pdf.extent.ExtentPdfReporter;
//
//import java.io.File;
//import java.io.IOException;
//
//public class ExtentReportManager {
//
//    private static ExtentReports extent;
//
//    public static ExtentReports getInstance() throws IOException {
//        if (extent == null) {
//            createInstance();
//        }
//        return extent;
//    }
//
//    private static void createInstance() throws IOException {
//        String baseDir = System.getProperty("user.dir") + "/src/main/reports/";
//
//        String htmlReport = baseDir + "ExtentReport.html";
//        String pdfReport  = baseDir + "ExtentReport.pdf";
//
//        // HTML reporter
//        ExtentSparkReporter spark = new ExtentSparkReporter(htmlReport);
//
//        // Load custom theme + CSS + JS (the file you added)
//        spark.loadJSONConfig(new File("src/main/resources/extent-config.json"));
//        // PDF Reporter
////        ExtentPDFReporter pdf = new ExtentPDFReporter(pdfReport);
//
//        extent = new ExtentReports();
////        extent.attachReporter(spark, pdf);   // ← BOTH ATTACHED HERE
//
//        extent.setSystemInfo("Framework", "Auto Test Generator");
//        extent.setSystemInfo("Environment", "QA");
//    }
//}
