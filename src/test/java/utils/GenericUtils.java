package utils;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class GenericUtils {
	public WebDriver driver;

	public GenericUtils(WebDriver driver) {
		this.driver = driver;
	}

//We can write here all the reusable code here, instead of writing that same code in the step definitions
	public void switchToChildWindow() {
		Set<String> windows = driver.getWindowHandles();
		System.out.println("The parent and the child window ids are : " + windows);
		Iterator it = windows.iterator();
		String parentWindowid = (String) it.next();
		String childWindowid = (String) it.next();
		System.out.println("The parent window id is : " + parentWindowid);
		System.out.println("The child window id is : " + childWindowid);
		driver.switchTo().window(childWindowid);
	}
	public void applyWait(int millisecs) throws InterruptedException {
		Thread.sleep(millisecs);
	}
}
