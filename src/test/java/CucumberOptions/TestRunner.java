package CucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features = "src/test/java/features/firstprogram.feature",
// dryRun = true,
 glue = "StepDefinitions",
 monochrome = true,
 tags = "@smoke",
 plugin = {"pretty","html:target/cucumber.html","json:target/cucumberreport.json"}
 
		)
public class TestRunner extends AbstractTestNGCucumberTests{

}
