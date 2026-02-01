package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/FeatureFiles/amazon.feature", glue = "stepdefinitions",
// tags="@smoke or @prod",
		plugin = { "pretty", "html:target/cucumber-report.html" }, monochrome = true)

public class amazonrunner extends AbstractTestNGCucumberTests {

}
