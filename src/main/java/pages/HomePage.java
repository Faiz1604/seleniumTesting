package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import browser.Browser;
import locators.HomepageLocator;

public class HomePage extends Browser {
	static HomepageLocator homePageLocator;
	
	public static String clickOnCreateAccount() throws InterruptedException {
		homePageLocator = PageFactory.initElements(driver, HomepageLocator.class);
	
//		wait.until(ExpectedConditions.visibilityOf(homePageLocator.logoimg));
		Thread.sleep(2000);
//		List<WebElement> links = homePageLocator.links;
//		for(WebElement link : links) {
//			if(link.getText().equalsIgnoreCase("Create Account")) {
//				link.click();
//				break;
//			}
//			
//		}
		WebElement link = driver.findElement(By.xpath("//*[@id=\"signin_info\"]/a[2]"));
		link.click();
		wait.until(ExpectedConditions.titleIs("Rediffmail Free Unlimited Storage"));
		return driver.getCurrentUrl();
	}

}
