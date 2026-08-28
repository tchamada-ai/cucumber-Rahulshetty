package Framework_StepDefinitions;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Framework_PageObjects.PageObjectManager;
import Framework_PageObjects.offersPage;
import Framework_Utils.TestContextSetup;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class offerPageStepDefinition {
	

TestContextSetup testSetup;
	   String dealsPageItem;
	   String vegetableKartItem;
	   offersPage offerPage;
	 

	   
	   public offerPageStepDefinition(TestContextSetup test) {
		   this.testSetup= test;
		   
		   offerPage=testSetup.pom.getOfferPage();
	   }
		
@Then("^User searched for same shortname  (.+) in offer page$")
public void user_searched_for_same_shortname_in_offer_page(String vegetable) throws InterruptedException {
	switchTOChildWindow(); //to follow srp principle we created this method
	
	
	offerPage.searchProduct(vegetable);
	Thread.sleep(3);
	dealsPageItem=offerPage.getProductName();
	System.out.println(dealsPageItem);
}

public void switchTOChildWindow() {
	
	offerPage.clickOnTopDealsLink();

	testSetup.utils.switchToOfferPage();
}
@And("Validate product name in offers page matches with landing page")
public void validate_product_name_in_offers_page_matches_with_landing_page() {
	Assert.assertEquals(testSetup.getSearchResult(), dealsPageItem);

}

}
