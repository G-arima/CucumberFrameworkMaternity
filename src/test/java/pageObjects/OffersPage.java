package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OffersPage {
	public WebDriver driver;

	public OffersPage(WebDriver driver) {
		this.driver = driver;
	}

	By search1 = By.xpath("//input[@id='search-field']");
	By prodName = By.xpath("(//table[contains(@class,'table-bordered')]/tbody/tr/td)[1]");

	public void searchProd(String shortname) {
		WebElement searchBox1 = driver.findElement(search1);
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait1.until(ExpectedConditions.visibilityOf(searchBox1));
		searchBox1.sendKeys(shortname);

	}

	public String getProdName() {
		WebElement prodName_OffersPage = driver.findElement(prodName);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		return wait.until(ExpectedConditions.visibilityOf(prodName_OffersPage)).getText();
		// return prodName_OffersPage.getText();

	}
}
