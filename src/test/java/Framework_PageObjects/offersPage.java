package Framework_PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class offersPage {
	WebDriver driver;
	
	public offersPage(WebDriver driver) {
		this.driver= driver;
	}
	
	By search =By.cssSelector("input#search-field");
	By  productName=By.cssSelector("tbody tr td:nth-child(1)");
	By topDealsLink=By.linkText("Top Deals");
	
	
	public void searchProduct(String name) {
		driver.findElement(search).sendKeys(name);
	}
	public String getProductName() {
		return driver.findElement(By.cssSelector("tbody tr td:nth-child(1)")).getText();
	}
	public void clickOnTopDealsLink() {
		driver.findElement(topDealsLink).click();
	}

}
