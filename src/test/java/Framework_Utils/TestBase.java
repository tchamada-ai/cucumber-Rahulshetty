package Framework_Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBase {

	public WebDriver driver;
	FileInputStream fis;
	Properties prop;

	public WebDriver WebDriverManager() throws IOException {
		if (driver == null) {
			fis = new FileInputStream("src/test/resources/global.properties");
			prop = new Properties();
			prop.load(fis);
			
		String browser=	prop.getProperty("browser");
		String browser_maven= System.getProperty("browser");
		System.out.println("Headless: " + System.getProperty("headless"));
		boolean headlessMode= Boolean.parseBoolean(System.getProperty("headless")) ;
		
		System.out.println("From maven: "+browser_maven);
browser=browser_maven!=null?browser_maven:browser;
			if (browser.equalsIgnoreCase( "chrome") && headlessMode ==true) {
				ChromeOptions options = new ChromeOptions();
				 options.addArguments("--headless=new");
				driver = new ChromeDriver(options);
				driver.get(prop.getProperty("QAurl"));
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			} else if(browser.equalsIgnoreCase( "chrome") || headlessMode ) {
				driver = new ChromeDriver();
				driver.get(prop.getProperty("QAurl"));
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			}
			
			
			else if (prop.getProperty("") == "firefox") {
				driver = new FirefoxDriver();
				driver.get(prop.getProperty("QAurl"));
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			}

			fis.close();
		}

		return driver;
	}

}
