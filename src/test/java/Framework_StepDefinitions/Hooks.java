package Framework_StepDefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;

import com.google.common.primitives.Bytes;

import Framework_Utils.TestContextSetup;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class Hooks {
	TestContextSetup testsetup;
	
	public Hooks(TestContextSetup test) {
		this.testsetup= test;
	}
	
	
	
	@After
	public void AfterScenario() throws IOException {
		testsetup.testbase.WebDriverManager().quit();;
	
	}
	
	@AfterStep
	public void takeScreenshot(Scenario scenario) throws WebDriverException, IOException {
		if(scenario.isFailed()) {
			System.out.println("I am here");
		File sourcePath=	((TakesScreenshot)testsetup.testbase.WebDriverManager()).getScreenshotAs(OutputType.FILE);
		
		/*
		 scenario.attch() -- it expects file in bytes so we need to add dependecy apache commons.io
		 */
		//
		
      byte[] fileContent=  FileUtils.readFileToByteArray(sourcePath);
		scenario.attach(fileContent, "image/png", scenario.getName());
		}
		
	}

}
