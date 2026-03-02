package listener;


import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.BaseClass;

public class ListenerImplementaion implements ITestListener, ISuiteListener{

	
	ExtentReports report=new ExtentReports();// declare it globally  so that it can be used in another class like onFinish(ISuite suite)
	//ExtentReports report;//ore we can declare like that*
	ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
	
		Date d=new Date();
		String newdate=d.toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/NinzaReport_"+ newdate +".html");
		spark.config().setDocumentTitle("NinzaCRM");
		spark.config().setReportName("CRM");
		spark.config().setTheme(Theme.DARK);
		//ExtentReports report=new ExtentReports() //instead of declaring here we declared it globally to used by another class
		// *report=new ExtentReports();//or we can declare like that
		report.attachReporter(spark);
		report.setSystemInfo("browser", "chrome");
		report.setSystemInfo("os", "windows11");
	} 

	@Override
	public void onFinish(ISuite suite) {
		report.flush();// for backup
	}

	@Override
	public void onTestStart(ITestResult result) {

		Reporter.log("execution started",true);
		test=report.createTest(result.getMethod().getMethodName());
		test.log(com.aventstack.extentreports.Status.INFO, "Execution started");
		
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("execution completed successfully",true);
		test.log(com.aventstack.extentreports.Status.PASS, "excecution successfull");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testcasename= result.getMethod().getMethodName();
		test.log(com.aventstack.extentreports.Status.FAIL, "Excecution failed");
		Date d=new Date();
		//to remove the extra space and make date as string we used to string() and replace method
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
		String src = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(src,testcasename+newdate);
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(com.aventstack.extentreports.Status.SKIP, "execution skipped");
		Reporter.log("execution got skipped",true);
	}

}
