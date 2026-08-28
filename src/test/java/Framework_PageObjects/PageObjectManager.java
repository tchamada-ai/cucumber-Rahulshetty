package Framework_PageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
	public landingPage landingPage;
	public offersPage offerPage;
	WebDriver driver;
	
	public PageObjectManager(WebDriver driver) {
		this.driver = driver;
	}

	
	
	public landingPage getLandingPage() {
		landingPage=	new landingPage(driver);
		return landingPage;
	}
	
	public offersPage getOfferPage() {
		offerPage = new offersPage(driver);
		return offerPage;
	}
	

}
