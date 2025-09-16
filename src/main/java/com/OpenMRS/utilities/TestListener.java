package com.OpenMRS.utilities;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.OpenMRS.ActionDriver.ActionDriver;
import com.OpenMRS.base.BaseClass;

public class TestListener extends BaseClass implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        ActionDriver action = new ActionDriver();
        action.screenShot(driver, result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ActionDriver action = new ActionDriver();
        action.screenShot(driver, result.getName());
    }
}
