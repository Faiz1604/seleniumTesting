package WindowsHandler;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;

public class WindowHandler {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.rediff.com/");
		Thread.sleep(2000);
		WebElement createAccountButton = driver.findElement(By.xpath("//*[@id=\"signin_info\"]/a[2]"));
		createAccountButton.click();
		Thread.sleep(2000);
		WebElement termsAndCondition = driver.findElement(By.xpath("/html/body/div[2]/p/a[1]"));

		Actions action = new Actions(driver);
		action.moveToElement(termsAndCondition).click().perform();
		Thread.sleep(2000);

		Set<String> windows = driver.getWindowHandles();

		String currentWin = driver.getWindowHandle();
		String child = null;
		for (String s : windows) {
			if (!s.equals(currentWin)) {
				child = s;
				break;
			}
		}

		driver.switchTo().window(child);
		Thread.sleep(3000);
		System.out.println(driver.getTitle());
		driver.close();
		driver.switchTo().window(currentWin);
	}

}
