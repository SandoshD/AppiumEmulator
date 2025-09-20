package sd;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
	
	public static ExtentReports getExtentReporter() {
		String filePath = System.getProperty("user.dir")+"//reports//index.html";
		ExtentSparkReporter extentReporter = new ExtentSparkReporter(filePath);
		ExtentReports extent = new ExtentReports();
		
		extentReporter.config().setReportName("Mobile Automation Report");
		extentReporter.config().setDocumentTitle("Mobile Test");
		
		extent.attachReporter(extentReporter);
		extent.setSystemInfo("User", "Sandosh Damodharan");
		return extent;
	}

}
