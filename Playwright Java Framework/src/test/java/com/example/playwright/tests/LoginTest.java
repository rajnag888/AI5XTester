package com.example.playwright.tests;

import com.example.playwright.base.BaseTest;
import com.example.playwright.pages.InventoryPage;
import com.example.playwright.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void validCredentialsShouldOpenInventoryPage() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        Assert.assertEquals(page.url(), "https://www.saucedemo.com/inventory.html");
        Assert.assertEquals(new InventoryPage(page).getHeading(), "Products");
    }

    @Test
    public void invalidCredentialsShouldShowValidationMessage() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.open();
        loginPage.login("invalid_user", "wrong_password");

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
    }
}
