package com.ui.selenium.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.ui.selenium"},
        tags = "@liverpool",
//        pluging = {"pretty", "html:target/cucumber-reports.html"},
        monochrome = true
)


public class TestRunner extends AbstractTestNGCucumberTests {
}