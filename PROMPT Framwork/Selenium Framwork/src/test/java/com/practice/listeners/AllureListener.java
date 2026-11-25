package com.practice.listeners;

import com.practice.base.BaseTest;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.lang.reflect.Field;

public class AllureListener implements ITestListener {
    @Attachment(value = "Page screenshot", type = "image/png")
    public byte[] saveScreenshot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Object testInstance = result.getInstance();
        if (testInstance instanceof BaseTest baseTest) {
            WebDriver webDriver = getDriver(baseTest);
            if (webDriver != null) {
                saveScreenshot(webDriver);
            }
        }
    }

    private WebDriver getDriver(BaseTest baseTest) {
        try {
            Field driverField = BaseTest.class.getDeclaredField("driver");
            driverField.setAccessible(true);
            Object value = driverField.get(baseTest);
            if (value instanceof WebDriver webDriver) {
                return webDriver;
            }
        } catch (NoSuchFieldException | IllegalAccessException exception) {
            exception.printStackTrace();
        }
        return null;
    }
}
