package com.selenium.rediff;

import browser.Browser;
import pages.HomePage;

public class Test {
	public static void main(String[] args) throws Exception {
		Browser.openBrowser();
		Browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
		HomePage.clickOnCreateAccount();
	}

}
