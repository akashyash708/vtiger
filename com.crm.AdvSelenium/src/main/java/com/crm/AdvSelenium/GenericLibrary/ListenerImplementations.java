package com.crm.AdvSelenium.GenericLibrary;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplementations extends BaseClass implements ITestListener {
    public ExtentTest test;
    public ExtentReports report;
    
	@Override
	public void onTestStart(ITestResult result) {
		String Methodname = result.getName();
		test=report.createTest(Methodname);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getName();
		test.log(Status.PASS, name+ "passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String name = result.getName();
		test.log(Status.PASS, name+ "passed");
		JavaUtility j=new JavaUtility();
		String timestamp = j.getDateAndTime("dd-MM-yyyy hh-mm-ss");
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./Screenshots/"+name+timestamp+".png");
		try {
			Files.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		ExtentSparkReporter reporter=new ExtentSparkReporter("./ExtentReports/report.html");
		reporter.config().setDocumentTitle("Automation Report");
		reporter.config().setReportName("Vtiger Execution Report");
		reporter.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(reporter);
		report.setSystemInfo("url", "http://localhost:8888");
		report.setSystemInfo("Os", "Windows");
		report.setSystemInfo("browser", "chrome");
		report.setSystemInfo("TestEngineer", "Lakshmi");
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}

	
}
