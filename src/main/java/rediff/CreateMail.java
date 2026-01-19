package rediff;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateMail {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.rediff.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

		WebElement createAccountButton = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"signin_info\"]/a[2]")));
		createAccountButton.click();

		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter your full name\']")))
				.sendKeys("Faiz Siddique");

		wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter Rediffmail ID']")))
				.sendKeys("faizsid");

		WebElement checkAvailability = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input")));
		checkAvailability.click();
		List<WebElement> list = wait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.xpath("//div[@id='recommend_text']/table/tbody/tr")));

		for (WebElement w : list) {
			System.out.println(w.getText());
		}
		driver.quit();

	}

}
