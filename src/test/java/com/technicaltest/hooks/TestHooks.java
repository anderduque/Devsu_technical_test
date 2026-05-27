package com.technicaltest.hooks;

import com.technicaltest.drivers.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class TestHooks {

    @After("@e2e")
    public void tearDown(Scenario scenario) {
        if (!DriverFactory.hasDriver()) {
            return;
        }
        WebDriver driver = DriverFactory.getDriver();
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "evidencia-fallo");
        }
        DriverFactory.quitDriver();
    }
}
