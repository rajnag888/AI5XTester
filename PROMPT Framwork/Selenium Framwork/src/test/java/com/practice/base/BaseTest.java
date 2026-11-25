package com.practice.base;

import com.practice.config.ConfigManager;
import com.practice.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;

public class BaseTest {
    protected WebDriver driver;
    protected ConfigManager config;

    @BeforeMethod
    public void setUp(Method method) {
        this.config = ConfigManager.getInstance();
        this.driver = DriverFactory.createDriver(config.getBrowser(), config.isHeadless());
        this.driver.manage().window().maximize();
        this.driver.get(config.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            driver.quit();
        }
    }
}
