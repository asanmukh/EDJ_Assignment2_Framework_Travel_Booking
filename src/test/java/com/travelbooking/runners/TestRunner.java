package com.travelbooking.runners;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = {"classpath:features"},
    glue = {"com.travelbooking.steps"},
    plugin = {
        "pretty"
    },
    monochrome = true,
    stepNotifications = true,
    tags = "@TC_01 or @smoke or @critical"
)
public class TestRunner {
    // Serenity BDD Cucumber test runner for travel booking automation tests
}
