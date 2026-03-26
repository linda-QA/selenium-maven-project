package com.linda.maven.utils;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ISuite;
import org.testng.ISuiteListener;

public class TestListenerUtils implements ITestListener, ISuiteListener {

    // ===== Suite =====

    @Override
    public void onStart(ISuite suite) {

        System.out.println("\nSuite started: "
                + suite.getName());
    }

    @Override
    public void onFinish(ISuite suite) {

        System.out.println("\nSuite finished: "
                + suite.getName());
    }


    // ===== Test =====

    @Override
    public void onTestStart(ITestResult result) {

        System.out.println(
                "\nTest started: "
                        + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        System.out.println(
                "Test passed: "
                        + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println(
                "Test failed: "
                        + result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        System.out.println(
                "Test skipped: "
                        + result.getName());
    }

}