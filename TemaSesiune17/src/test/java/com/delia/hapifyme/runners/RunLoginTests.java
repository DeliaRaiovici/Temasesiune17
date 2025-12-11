
package com.delia.hapifyme.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/Login.feature",
        glue = {"com.delia.hapifyme.stepdefinitions", "com.delia.hapifyme.hooks"},
        plugin = {"pretty", "json:target/cucumber-login.json", "html:target/cucumber-login-html"},
        monochrome = true
)
public class RunLoginTests { }
