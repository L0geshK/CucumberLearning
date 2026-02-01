package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(
		features = "src/test/resources/FeatureFiles/Search.feature",
        glue = {"stepdefinitions","Hooks"},
       // tags="@smoke or @prod",
        plugin = {
                "pretty",
                "html:target/cucumber-report.html"
        },
        monochrome = true
		
		
		
		)
public class searchrunner extends AbstractTestNGCucumberTests {
	

}
