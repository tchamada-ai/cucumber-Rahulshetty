package Framework_StepDefinitions;

import java.io.Console;
import java.time.Duration;
import java.time.temporal.TemporalUnit;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Framework_PageObjects.PageObjectManager;
import Framework_PageObjects.landingPage;
import Framework_Utils.TestContextSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LandingPage_StepDefinition {
	
	 
	   String dealsPageItem;
	   String vegetableKartItem;
	   TestContextSetup test;
	   landingPage landingPage;
	   
	   public LandingPage_StepDefinition(TestContextSetup test) {
		   this.test = test;
		  
		   landingPage=   test.pom.getLandingPage();
	   }

@Given("User is on GreenKart landing Page")
public void user_is_on_green_kart_landing_page() {
	
	
}
@When("^User searched with shortname (.+) and extracted actual name of product$")
public void user_searched_with_shortname_and_extracted_actual_name_of_product(String vegetable) throws InterruptedException {
	
	
	landingPage.enterSearchItem(vegetable);

	//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[text()='Tomato - 1 Kg']")));
	Thread.sleep(Duration.ofSeconds(5));
	test.setSearchResult(landingPage.getSearchText().split(" -")[0]);
System.out.println(vegetableKartItem);

}


}
