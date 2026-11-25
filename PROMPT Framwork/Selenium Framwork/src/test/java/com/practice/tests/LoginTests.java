package com.practice.tests;

import com.practice.base.BaseTest;
import com.practice.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(description = "Valid login should open the successful login page")
    public void validLoginShouldOpenDashboard() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("student", "Password123");

        Assert.assertTrue(loginPage.isLoginSuccessful(), "Valid login should open the successful login page.");
    }

    @Test(description = "Invalid username should show the invalid credentials message")
    public void invalidLoginShouldShowErrorMessage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("incorrectUser", "Password123");

        Assert.assertEquals(loginPage.getInvalidCredentialsMessage(), "Your username is invalid!",
                "An invalid username should show the expected validation message.");
    }
}
