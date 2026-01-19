package com.selenium.rediff;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import org.testng.Assert;
import java.io.File;

import org.testng.annotations.DataProvider;
import browser.ReportUtility;
import browser.Screenshot;
import browser.Browser;
import pages.HomePage;

/**
 * Unit test for the Application class.
 */
public class ApplicationTest {

	@DataProvider(name="urlVerification")

	public Object[][] getUrl() {
		Object[] []url = { {"https://register.rediff.com/register/register.php?FormName=user_details"} };
		return url;
	}
//	
//	@BeforeMethod
//	public void openBrowser() {
//		try {
//			Browser.openBrowser();
//			Browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
//			
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
	
	@Test(dataProvider = "urlVerification")
	public void clickOnButtonTest(String currentUrl) throws Exception {
		ReportUtility.extent.attachReporter(ReportUtility.reporter);
		ReportUtility.logger1 = ReportUtility.extent.createTest("Open Test");
		ReportUtility.logger1.log(Status.INFO, "Open the Application");
		
		try {
			Browser.openBrowser();
			Browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
			Thread.sleep(2000);
			
			String url =  HomePage.clickOnCreateAccount();
			Assert.assertEquals(currentUrl,url);
			ReportUtility.logger1.log(Status.PASS, "Application opened");
			
			
		} catch (Exception e) {
			// TODO: handle exception
			ReportUtility.logger1.log(Status.FAIL, "Failed Logout");
			Screenshot.screenshot();
			String filePath = System.getProperty("user.dir") 
					+File.separator+"src"
					+File.separator+"main"
					+File.separator+"resources"
					+File.separator+"create_account.png";
			
			ReportUtility.logger1.addScreenCaptureFromPath(filePath);
			
		}
		
		ReportUtility.extent.flush();
		
	}
	
//	@AfterMethod
//	public void afterTest() {
//		Browser.closeBrowser();
//	}

}
