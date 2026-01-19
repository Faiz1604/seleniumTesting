package smartBazzarMiniPro;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SeachItem {
	
	public static void seachItem(WebDriver driver) {
		driver.get("https://www.smartbazaar.co.uk/");
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.
				invisibilityOfElementLocated(By.
						xpath("//*[@id=\"slider-pro-3-33918\"]/div/div[3]/img")));
		
		WebElement popUpCloseButton = wait.
				until(ExpectedConditions.
						visibilityOfElementLocated(By
								.xpath("//*[@id=\"brave_popup_40336__step__0\"]/div[1]/div[1]/div/div/div[1]/div/div[1]")));
		
		popUpCloseButton.click();
		
		WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='s']")));
		input.sendKeys("rice",Keys.ENTER);
		
	}
	
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		seachItem(driver);
		
	}

}
