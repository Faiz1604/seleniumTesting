package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import browser.Browser;

public class CreateAccountPageLocators extends Browser{
	
//	static By inputTags = By.tagName("input");
//	static By availableList = By.xpath("//div[@id='recommend_text']/table/tbody/tr");
	
	@FindAll(@FindBy(tagName="input"))
	public
	List<WebElement> inputs;
	
	@FindAll(@FindBy(xpath="//div[@id='recommend_text']/table/tbody/tr"))
	public
	List<WebElement> list;
	
	

}
