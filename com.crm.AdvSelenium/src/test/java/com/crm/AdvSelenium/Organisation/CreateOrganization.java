package com.crm.AdvSelenium.Organisation;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.crm.AdvSelenium.GenericLibrary.BaseClass;
import com.crm.AdvSelenium.GenericLibrary.FileUtility;
import com.crm.AdvSelenium.GenericLibrary.JavaUtility;
import com.crm.AdvSelenium.GenericLibrary.ListenerImplementations;
import com.crm.AdvSelenium.GenericLibrary.SeleniumUtility;

import ObjectRepository.HomePage;
import ObjectRepository.OrganizationPage;
@Listeners(ListenerImplementations.class)
public class CreateOrganization extends BaseClass {

	@Test
	public void createOrganization() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage hp=new HomePage(driver);
		hp.getOrganizationslink().click();
		OrganizationPage op=new OrganizationPage(driver);
		op.getPlusicon().click();;
		FileUtility f=new FileUtility();
		String expected = "Creating New Organization";
		WebElement actual = driver.findElement(By.xpath("//span[text()='Creating New Organization']"));
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(actual,expected );
		Reporter.log("Create organization validated successfully",true);
		String name = f.readDataFromExcel("OrganizationsData", 1, 1);
		op.getOrgname().sendKeys(name);
		String email = f.readDataFromExcel("OrganizationsData", 1, 2);
		op.getEmailtextbox().sendKeys(email);
		WebElement element = op.getIndstrydrop();
		SeleniumUtility s=new SeleniumUtility();
		s.selectOptionFromDropdown(element, "Engineering");
		String billaddress = f.readDataFromExcel("OrganizationsData", 1, 3);
		op.getBilladdress().sendKeys(billaddress);
		String shippinaddress = f.readDataFromExcel("OrganizationsData", 1, 4);
		op.getShippingaddress().sendKeys(shippinaddress);
		String billcity = f.readDataFromExcel("OrganizationsData", 1, 5);
		op.getBillcity().sendKeys(billcity);
		String shipcity = f.readDataFromExcel("OrganizationsData", 1, 8);
		op.getShippingcity().sendKeys(shipcity);
		String billstate = f.readDataFromExcel("OrganizationsData", 1, 7);
		op.getBillingstate().sendKeys(billstate);
		String shipstate = f.readDataFromExcel("OrganizationsData", 1, 9);
		op.getShippingcity().sendKeys(shipstate);
		String billcountry = f.readDataFromExcel("OrganizationsData", 1, 6);
		op.getBillingcounty().sendKeys(billcountry);
		String shipcountry = f.readDataFromExcel("OrganizationsData", 1, 10);
		op.getShippingcountry().sendKeys(shipcountry);
		Thread.sleep(5000);
		op.getSavebutton().click();
		soft.assertAll();
	}
}
