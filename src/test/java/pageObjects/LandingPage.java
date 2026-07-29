package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LandingPage {
	public WebDriver driver;

	public LandingPage(WebDriver driver) {
		this.driver = driver;
	}

	By offersPage = By.xpath("//a[text()='Top Deals']");
	By search = By.xpath("//input[@type='search']");
	By productName = By.xpath("//h4[@class='product-name']");
	By incrementQuantity=By.xpath("//a[contains(@class,'increment')]");
	By addToCart=By.xpath("//button[text()='ADD TO CART']");
	By cartBag=By.xpath("//img[@alt='Cart']");
	By proceedToCheckOut=By.xpath("//button[text()='PROCEED TO CHECKOUT']");

	public void goToOffersLink() {
		WebElement Offers = driver.findElement(offersPage);
		Offers.click();
	}

	public void searchItem(String shortname) {
		WebElement searchBox = driver.findElement(search);
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait1.until(ExpectedConditions.visibilityOf(searchBox));
		searchBox.sendKeys(shortname);
	}

	public void getSearchText() {
		String text = driver.findElement(search).getText();
	}

	public String getProductName() throws InterruptedException {

		WebElement searchResult = driver.findElement(productName);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(searchResult));
		return searchResult.getText();

	}
	public void incrementQuantity(int quantity) {
		WebElement incremental=driver.findElement(incrementQuantity);
		int i=quantity-1;
		while(i>0)
		{
			incremental.click();
			i--;
		}
	}
	public void addToCart() {
	WebElement addBtn=driver.findElement(addToCart);
	WebDriverWait wait2=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait2.until(ExpectedConditions.visibilityOf(addBtn)).click();
	}
	public void bag() {
		WebElement bag=driver.findElement(cartBag);
		bag.click();
	}
	public void proceedToCheckOut() {
		WebElement proceedBtn=driver.findElement(proceedToCheckOut);
		WebDriverWait wait3=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait3.until(ExpectedConditions.visibilityOf(proceedBtn)).click();
	}
	public String getTitle() {
		return driver.getTitle();
	}
}
