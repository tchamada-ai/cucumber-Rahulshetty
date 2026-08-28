package Framework_TestRunner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//html,xml,json, junit extent reports
@CucumberOptions(
		features = "@target/Failed_Scenarios.txt",
		glue = "Framework_StepDefinitions",
		plugin = {"pretty","html:target/cucumber.html","json:target/cucumber.json",
"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
	//	dryRun = true
		)
public class FailedTestRunner extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider(parallel = true)
	public Object[][] scenarios(){
		
		return super.scenarios();
		
	}
}
