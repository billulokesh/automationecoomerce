package com.example.automationexercise.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.testng.IConfigurationListener;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ExtentReportListener implements ITestListener, IConfigurationListener, ISuiteListener {
    private final Map<ITestResult, ExtentTest> tests = new ConcurrentHashMap<>();
    private final AtomicInteger testNumber = new AtomicInteger();
    private ExtentReports extent;

    @Override
    public void onStart(ISuite suite) {
        Path reportPath = Paths.get("target", "extent-reports", "extent-report.html").toAbsolutePath();
        try {
            Files.createDirectories(reportPath.getParent());
        } catch (IOException exception) {
            throw new UncheckedIOException("Unable to create the ExtentReports output directory", exception);
        }

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath.toString());
        sparkReporter.config().setDocumentTitle("AutomationExercise Test Report");
        sparkReporter.config().setReportName("AutomationExercise UI Test Results");
        sparkReporter.config().enableOfflineMode(true);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Test framework", "TestNG");
        extent.setSystemInfo("Browser", "Microsoft Edge");
    }

    @Override
    public void onFinish(ISuite suite) {
        if (extent != null) {
            extent.flush();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        tests.put(result, createTest(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testFor(result).pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logFailure(testFor(result), result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest test = testFor(result);
        Throwable throwable = result.getThrowable();
        if (throwable == null) {
            test.skip("Test skipped by TestNG.");
        } else {
            test.skip(throwable);
        }
    }

    @Override
    public void onConfigurationSuccess(ITestResult result) {
    }

    @Override
    public void onConfigurationFailure(ITestResult result) {
        String methodName = result.getMethod() == null ? result.getName() : result.getMethod().getMethodName();
        ExtentTest test = extent.createTest("Setup: " + methodName).assignCategory("Configuration");
        logFailure(test, result.getThrowable());
    }

    @Override
    public void onConfigurationSkip(ITestResult result) {
        String methodName = result.getMethod() == null ? result.getName() : result.getMethod().getMethodName();
        ExtentTest test = extent.createTest("Setup skipped: " + methodName).assignCategory("Configuration");
        Throwable throwable = result.getThrowable();
        if (throwable == null) {
            test.skip("Configuration skipped by TestNG.");
        } else {
            test.skip(throwable);
        }
    }

    private ExtentTest createTest(ITestResult result) {
        String className = result.getTestClass().getRealClass().getSimpleName();
        String methodName = result.getMethod().getMethodName();
        String testName = className + "." + methodName + " #" + testNumber.incrementAndGet();
        return extent.createTest(testName).assignCategory(className);
    }

    private ExtentTest testFor(ITestResult result) {
        return tests.computeIfAbsent(result, this::createTest);
    }

    private void logFailure(ExtentTest test, Throwable throwable) {
        if (throwable == null) {
            test.fail("Test failed without exception details.");
        } else {
            test.fail(throwable);
        }
    }
}
