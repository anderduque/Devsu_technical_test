package com.technicaltest.utils;

import com.technicaltest.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class WaitUtils {

    private WaitUtils() {
    }

    public static WebElement visible(WebDriver driver, By locator) {
        return wait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement clickable(WebDriver driver, By locator) {
        return wait(driver).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void click(WebDriver driver, By locator) {
        clickable(driver, locator).click();
    }

    public static void type(WebDriver driver, By locator, String text) {
        WebElement element = clickable(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    public static String text(WebDriver driver, By locator) {
        return visible(driver, locator).getText().trim();
    }

    private static WebDriverWait wait(WebDriver driver) {
        return new WebDriverWait(driver, ConfigReader.getDurationSeconds("timeout.seconds"));
    }
}
