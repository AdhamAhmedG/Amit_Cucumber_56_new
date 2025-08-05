package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/main/resources/features/login.feature",glue = "stepsdef",tags = "@Regression or @sanity",plugin = {"pretty", "html:target/report/LoginRepot.html"})

public class TestRunner extends AbstractTestNGCucumberTests {
}