package WindowsHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandler {
	
	static void frameHandlingByNameOrId(WebDriver driver) throws InterruptedException {
		driver.get("https://demo.guru99.com/selenium/deprecated.html");
		Thread.sleep(3000);
		
		driver.switchTo().frame("packageListFrame");
		
		WebElement link = driver.findElement(By.xpath("/html/body/div[2]/ul/li[1]/a"));
		
		link.click();
		
		driver.switchTo().defaultContent();
		
		
	}
	
	static void frameHandlingByIndex(WebDriver driver) throws InterruptedException {
		driver.get("https://demo.guru99.com/selenium/deprecated.html");
		Thread.sleep(3000);
		driver.switchTo().frame(1);
		
		WebElement button = driver.findElement(By.xpath("/html/body/div/ul/li[14]/a/i"));
		button.click();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		
	}
	
	static void frameHandlingByWebElement(WebDriver driver) throws InterruptedException {
		driver.get("https://demo.guru99.com/selenium/deprecated.html");
		Thread.sleep(3000);
		WebElement frame = driver.findElement(By.xpath("/html/frameset/frame"));
		driver.switchTo().frame(frame);
		
		driver.findElement(By.xpath("/html/body/div[3]/table/tbody[2]/tr[4]/td[1]/a")).click();
		driver.switchTo().defaultContent();
		
		
	}

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		try {
			frameHandlingByNameOrId(driver);
			frameHandlingByWebElement(driver);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
	

	}

}
