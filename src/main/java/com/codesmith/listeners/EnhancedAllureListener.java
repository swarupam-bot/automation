
package com.codesmith.listeners;

import com.codesmith.driver.DriverFactory;
import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public class EnhancedAllureListener implements ITestListener {
    private static final Logger logger = LoggerFactory.getLogger(EnhancedAllureListener.class);

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("Test failed: {}", result.getName());
        try {
            Object drv = DriverFactory.getDriver();
            if (drv instanceof org.openqa.selenium.TakesScreenshot) {
                byte[] data = ((org.openqa.selenium.TakesScreenshot) drv).getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
                Allure.addAttachment(result.getName() + "-screenshot", new ByteArrayInputStream(data));
            }
            if (Files.exists(Paths.get("config/env.properties"))) {
                byte[] env = Files.readAllBytes(Paths.get("config/env.properties"));
                Allure.addAttachment("environment", new ByteArrayInputStream(env));
            }
        } catch (Exception e) {
            logger.error("Failed to attach artifacts to Allure", e);
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    }

    @Override
    public void onTestSkipped(ITestResult result) {
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    }

    @Override
    public void onStart(ITestContext context) {
    }

    @Override
    public void onFinish(ITestContext context) {
    }
}
