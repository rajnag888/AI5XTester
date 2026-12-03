package com.example.playwright.tests;

import com.example.playwright.base.BaseTest;
import com.example.playwright.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {
    @Test
    public void shouldOpenHomePageAndShowExpectedTitle() {
        HomePage homePage = new HomePage(page);

        homePage.open();

        Assert.assertEquals(homePage.getTitle(), "Example Domain");
    }
}
