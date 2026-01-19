package browser;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Screenshot extends Browser {
	
	public static void screenshot() throws Exception{
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		String filePath = System.getProperty("user.dir") 
				+File.separator+"src"
				+File.separator+"main"
				+File.separator+"resources"
				+File.separator+"create_account.png";
		File dest = new File(filePath);
		FileUtils.copyFile(src, dest);
	}

}
