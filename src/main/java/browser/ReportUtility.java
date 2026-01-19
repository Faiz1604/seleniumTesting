package browser;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportUtility {
   public	static ExtentReports extent = new ExtentReports();
   public static ExtentSparkReporter reporter = new ExtentSparkReporter
			(System.getProperty("user.dir")+"//target//Reports//extentReport1.html");
   public static ExtentTest logger1;
}
