package com.technicaltest.runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/saucedemo_purchase.feature",
        glue = {
                "com.technicaltest.steps",
                "com.technicaltest.hooks"
        },
        tags = "@e2e",
        plugin = {
                "pretty",
                "html:target/e2e-report.html",
                "json:target/e2e-report.json"
        },
        monochrome = true
)
public class E2ERunner {
}
