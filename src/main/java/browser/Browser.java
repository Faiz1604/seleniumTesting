package browser;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Browser {

	public static WebDriver driver;
	public static Utility utility;
	public static Actions action;
	public static Select select;
	public static WebDriverWait wait;

	// method to open browser
	public static void openBrowser() throws Exception {

		try {
			String choice = utility.properties("browser");
			if (choice.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			}
			if (choice.equalsIgnoreCase("Edge")) {
				driver = new EdgeDriver();
			}
			if (choice.equalsIgnoreCase("Firefox")) {
				driver = new FirefoxDriver();
			}

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Browser - openBrowser");
		}

	}

	public static void navigate(String title) {
		try {
			String url = Utility.properties("url");
			driver.get(url);

			action = new Actions(driver);

			wait = new WebDriverWait(driver, Duration.ofSeconds(30));

			wait.until(ExpectedConditions.titleIs(title));

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void closeBrowser() {
		try {
			driver.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
