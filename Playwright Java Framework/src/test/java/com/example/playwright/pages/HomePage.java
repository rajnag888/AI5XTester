package com.example.playwright.pages;

import com.microsoft.playwright.Page;

public class HomePage {
    private static final String URL = "https://example.com";
    private final Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(URL);
    }

    public String getTitle() {
        return page.title();
    }
}
