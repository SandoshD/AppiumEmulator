package sd;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportCustomListener implements ITestListener {
	
	ExtentTest extentTest;
		

	

		
	    @Override
	    public void onTestStart(ITestResult result) {
	        extentTest = ExtentReportManager.getExtentReporter().createTest(result.getMethod().getMethodName());
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	    	extentTest.pass("Test Passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	    	extentTest.fail(result.getThrowable());
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	    	extentTest.skip("Test Skipped");
	    }
	    
	    @Override
	    public void onFinish(ITestContext context) {
	    	ExtentReportManager.getExtentReporter().flush();
	      }

	

}
