package Framework_Utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import Framework_PageObjects.PageObjectManager;

public class TestContextSetup {
	
	public  WebDriver driver ;
	   
	   String dealsPageItem;
	public    PageObjectManager pom;
	   
	
	public TestBase testbase;
	public GenericUtils utils;
	
	public TestContextSetup() throws IOException {
		testbase = new TestBase();
		pom = new PageObjectManager(testbase.WebDriverManager());
	utils = new GenericUtils(testbase.WebDriverManager());
	}
	
	
	
	 private String vegetableKartItem;

	    public void setSearchResult(String vegetableKartItem) {
	        this.vegetableKartItem = vegetableKartItem;
	    }

	    public String getSearchResult() {
	        return vegetableKartItem;
	    }

}
