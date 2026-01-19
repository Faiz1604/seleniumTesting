package smartBazzarMiniPro;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

@SuppressWarnings("unused")
public class LoginOrSignup {
	
	static void signUp(WebDriver driver) throws InterruptedException {
		driver.get("https://www.smartbazaar.co.uk/");
		Thread.sleep(3000);
		driver.findElement(By
				.xpath
				("//*[@id=\"brave_popup_40336__step__0\"]/div[1]/div[1]/div/div/div[1]/div/div")).click();
		
		
		WebElement userButton = driver.findElement(By
				.xpath("/html/body/div[1]/div[1]/div[2]/div[1]/div/div[3]/ul/li[3]/a"));
		 userButton.click();
		 
		 Thread.sleep(1000);
		 WebElement loginOrRegisterButton = driver.
				 findElement(By
						 .xpath
						 ("/html/body/div[1]/div[1]/div[2]/div[1]/div/div[3]/ul/li[3]/ul/li/a"));
		 loginOrRegisterButton.click();
		 
		 WebElement signUp = driver.findElement(By.xpath("//*[@id=\"headingOne\"]/h5/button"));
		 Actions action  = new Actions(driver);
		 Thread.sleep(2000);
		 action.moveToElement(signUp).click().perform();
		
	}
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		signUp(driver);
		
		
		 
		
		 
	}

}
