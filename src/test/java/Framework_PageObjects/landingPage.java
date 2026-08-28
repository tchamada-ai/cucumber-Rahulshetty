package Framework_PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Framework_Utils.TestContextSetup;

public class landingPage {
	WebDriver driver;
	By search = By.cssSelector("input[placeholder='Search for Vegetables and Fruits']");
By productName=By.cssSelector("div.product h4");


public landingPage(WebDriver driver) {
	this.driver=driver;
	
}

public void enterSearchItem(String name) {
	driver.findElement(search).sendKeys(name);

}

public String getSearchText() {
	return driver.findElement(productName).getText();
	
}
}
