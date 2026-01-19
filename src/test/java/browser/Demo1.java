package browser;
import pages.CreateAccountPage;
import pages.HomePage;
public class Demo1 {
	
	public static void main(String[] args) throws Exception {
	
			Browser.openBrowser();
			Browser.navigate("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
			
			
			
			HomePage.clickOnCreateAccount();
			CreateAccountPage.enterData("Enter your full name", "Faiz Siddique");
			CreateAccountPage.enterData("Enter Rediffmail ID", "faiz");
			CreateAccountPage.clickOnAvalableButton("Check availability");
//			Browser.closeBrowser();
		
	}

}
