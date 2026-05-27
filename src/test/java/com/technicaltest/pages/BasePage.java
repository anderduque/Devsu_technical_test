package com.technicaltest.pages;

import com.technicaltest.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {

    protected final WebDriver driver;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected void click(By locator) {
        WaitUtils.click(driver, locator);
    }

    protected void type(By locator, String value) {
        WaitUtils.type(driver, locator, value);
    }

    protected String text(By locator) {
        return WaitUtils.text(driver, locator);
    }
}
