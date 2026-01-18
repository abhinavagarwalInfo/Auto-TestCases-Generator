//package com.example.autotc.listener;
//
//import org.testng.ITestContext;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//
//import com.aventstack.extentreports.ExtentTest;
//import com.example.autotc.report.ExtentReportManager;
//
//import java.io.IOException;
//
//public class TestListener implements ITestListener {
//
//    private static ThreadLocal<ExtentTest> testReport = new ThreadLocal<>();
//
//    @Override
//    public void onTestStart(ITestResult result) {
//        ExtentTest test = null;
//        try {
//            test = ExtentReportManager.getInstance()
//                    .createTest(result.getMethod().getMethodName())
//                    .assignCategory(result.getTestContext().getName());
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//
//        testReport.set(test);
//    }
//
//    @Override
//    public void onTestSuccess(ITestResult result) {
//        testReport.get().pass("PASSED");
//    }
//
//    @Override
//    public void onTestFailure(ITestResult result) {
//        testReport.get().fail(result.getThrowable());
//    }
//
//    @Override
//    public void onFinish(ITestContext context) {
//        try {
//            ExtentReportManager.getInstance().flush();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
