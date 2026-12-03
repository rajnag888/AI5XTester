package com.example.playwright.pages;

import com.microsoft.playwright.Page;

public class InventoryPage {
    private final Page page;

    public InventoryPage(Page page) {
        this.page = page;
    }

    public String getHeading() {
        return page.locator("[data-test='title']").innerText();
    }
}
