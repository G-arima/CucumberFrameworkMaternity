package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckOutPage
{
	public WebDriver driver;
	public CheckOutPage(WebDriver driver)
	{
		this.driver=driver;
	}

 By applyBtn=By.cssSelector("button.promoBtn");
By placeOrder=By.xpath("//button[text()='Place Order']");
By productName=By.xpath("//p[contains(@class,'product-name')]");

public String getProductName() {
	WebElement prodName_checkOutPage=driver.findElement(productName);
	return prodName_checkOutPage.getText();
}

public Boolean applyPromoCode() {
	WebElement applyPromo=driver.findElement(applyBtn);
	return applyPromo.isDisplayed();
}
public Boolean placeOrder() {
	WebElement placeTheOrder=driver.findElement(placeOrder);
	return placeTheOrder.isDisplayed();
}
	
}
