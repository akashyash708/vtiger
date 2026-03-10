package com.crm.AdvSelenium.GenericLibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import ObjectRepository.HomePage;
import ObjectRepository.LoginPage;

public class BaseClass {
	
	public static WebDriver driver;
	FileUtility f=new FileUtility();
    SeleniumUtility s=new SeleniumUtility();


@BeforeSuite
    public void ConnectToDataBase(){
	Reporter.log("DataBase Connected successfully",true);
}

@BeforeTest
    public void launchBrowser() throws IOException {
	driver=new ChromeDriver();
    s.maximizeBrowser(driver);
	s.implicitwait(driver);
	String URL = f.readDataFromProperty("url");
	s.navigateToApplication(driver, URL);
	Reporter.log("Broswer launched and navigated to Vtiger",true);
}

@BeforeMethod
    public void LoginToVtiger() throws IOException {
	String UN = f.readDataFromProperty("username");
	LoginPage lp=new LoginPage(driver);
	lp.getUntbx().sendKeys(UN);
	String PWD = f.readDataFromProperty("password");
	lp.getPwtbx().sendKeys(PWD);
	lp.getLgbtn().click();
	Reporter.log("Logged in successfully",true);
	
}

//postconditions
@AfterMethod
    public void LogoutfromVtiger() {
	HomePage hp=new HomePage(driver);
	WebElement element=hp. getProfileelement();
	s.mouseHover(driver,element);
	hp.getSignout().click();
	Reporter.log("Logged Out Successfully",true);
}

@AfterTest
    public void CloseBrowser() {
	s.closeBrowser(driver); 
	Reporter.log("Browser closed Successfully",true);
	
}

@AfterSuite
    public void DisconnectWithDataBase() {
	Reporter.log("DataBase Disconnected successfully",true);
	
}

}
