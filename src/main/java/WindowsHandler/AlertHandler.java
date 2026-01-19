package WindowsHandler;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandler {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(2000);
		WebElement alertButton = driver.findElement(By.xpath("//button[text()='Click for JS Alert']"));

		Thread.sleep(1000);
		alertButton.click();
		driver.switchTo().alert().accept();

		// confirm button handling

		Thread.sleep(2000);
		WebElement confirmButton = driver.findElement(By.xpath("//button[text()='Click for JS Confirm']"));

		Thread.sleep(1000);
		confirmButton.click();
		driver.switchTo().alert().accept();

		// prompt button handling

		Thread.sleep(2000);
		WebElement promptButton = driver.findElement(By.xpath("//button[text()='Click for JS Prompt']"));

		Thread.sleep(1000);

		promptButton.click();
		Alert alert = driver.switchTo().alert();

		alert.sendKeys("Hello World");
		alert.accept();

	}
}
