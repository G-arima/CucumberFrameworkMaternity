package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBase {
	public WebDriver driver;

	// The task of initializing the driver and launching the url will be done here
	// in this class
	public WebDriver WebDriverManager() throws IOException {
		// If the driver is not initialized then execute the below steps, if initialized
		// already then no need
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "//src//test//resources//global.properties");
		Properties prop = new Properties();
		// Properties is a class in java which has the ability to read the content/info
		// from .properties file.
		prop.load(fis);
		String url = prop.getProperty("QAUrl");
		String browser_properties=prop.getProperty("browser");
		String browser_maven=System.getProperty("browser");
		//java ternary Operator
		//result=testCondition?value1:value2;
		String browser=browser_maven!=null ? browser_maven : browser_properties;
		if (driver == null) {
			if (browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();// driver gets the life here
				// driver.get(url);
			} else if (browser.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
				// driver.get(url);
			} else {
				driver = new EdgeDriver();
			}
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(url);

			// The above URL mentioned will come from the properties file

		}
		return driver;
	}
	// Now all the page objects needs what, this driver initialized here in TestBase
	// class because page objects contains locators and the action methods

}
