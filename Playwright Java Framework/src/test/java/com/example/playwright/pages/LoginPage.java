package com.example.playwright.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

public class LoginPage {
    private static final String URL = "https://www.saucedemo.com/";

    private final Page page;
    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginButton;
    private final Locator errorMessage;

    public LoginPage(Page page) {
        this.page = page;
        usernameInput = page.locator("[data-test='username']");
        passwordInput = page.locator("[data-test='password']");
        loginButton = page.locator("[data-test='login-button']");
        errorMessage = page.locator("[data-test='error']");
    }

    public void open() {
        page.navigate(URL);
    }

    public void login(String username, String password) {
        usernameInput.fill(username);
        passwordInput.fill(password);
        loginButton.click();
    }

    public String getErrorMessage() {
        return errorMessage.innerText();
    }
}
