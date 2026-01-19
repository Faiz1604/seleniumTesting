package pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import browser.Browser;
import locators.CreateAccountPageLocators;

public class CreateAccountPage extends Browser {
	static CreateAccountPageLocators createAccountPageLocator;

	public static void enterData(String placeHolder, String data) {
		createAccountPageLocator = PageFactory.initElements(driver, CreateAccountPageLocators.class);
		try {
			List<WebElement> inputs = createAccountPageLocator.inputs;

			for (WebElement input : inputs) {
				if (input.getAttribute("placeholder").equalsIgnoreCase(placeHolder)) {
					input.sendKeys(data);
					break;
				}
			}

		} catch (Exception e) {
			System.out.println(e.toString());
			System.out.println(e);
		}

	}

	public static void clickOnAvalableButton(String value) {

		try {
			List<WebElement> inputs = createAccountPageLocator.inputs;
			for (WebElement input : inputs) {
				if (input.getAttribute("value").equalsIgnoreCase(value)) {
					input.click();
					break;
				}
			}

		} catch (Exception e) {
			System.out.println(e.toString());

		}

	}

}
