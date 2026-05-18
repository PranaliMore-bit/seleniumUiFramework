package com.demowebshop.register;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic_utility.BaseClass;
import com.demowebshop.generic_utility.DataProviderClass;
import com.demowebshop.generic_utility.ExcelUtility;
import com.demowebshop.generic_utility.FileUtility;
import com.demowebshop.generic_utility.JavaUtility;
import com.demowebshop.generic_utility.WebDriverUtility;
import com.demowebshop.object_repository.HomePage;
import com.demowebshop.object_repository.LoginPage;
import com.demowebshop.object_repository.RegisterPage;
import com.demowebshop.object_repository.RegisterResultPage;

@Listeners(com.demowebshop.generic_utility.ListenersImplementations.class)
public class RegisterNewUser extends BaseClass {

	@Test (groups = {"Regression","Smoke"})
	public void registerNewuser() throws IOException 
	{
		//as we created a base class
		
		//reading data from excel file
		ExcelUtility eu=new ExcelUtility();
		String fn = eu.fetchDataFromSingleCellInExcelFile("RegisterNewUser",5,0);
		String ln = eu.fetchDataFromSingleCellInExcelFile("RegisterNewUser",5,1);
		String emailpart1 = eu.fetchDataFromSingleCellInExcelFile("RegisterNewUser",5,2);
		String emailpart2 = eu.fetchDataFromSingleCellInExcelFile("RegisterNewUser",5,3);
		String pwd = eu.fetchDataFromSingleCellInExcelFile("RegisterNewUser",5,4);
		
		//launched browser usen base class
		
		RegisterPage rp=new RegisterPage(driver);
		RegisterResultPage rrp=new RegisterResultPage(driver);
		hp.clickOnRegisterLink();
		rp.registerAsNewUser(fn, ln, emailpart1, emailpart2, pwd);
		
		//varifying account creation
		Assert.assertEquals(rrp.fetchTextofSuccessMessage(), "Your registration completed");
		Reporter.log("test case status=pass",true);
	}
	
	@Test(dataProvider="registerData",dataProviderClass=DataProviderClass.class)
	public void registerMultipleNewUser(String fn,String ln,String emailpart1,String emailpart2,String pwd)
	{
		RegisterPage rp=new RegisterPage(driver);
		RegisterResultPage rrp=new RegisterResultPage(driver);
		hp.clickOnRegisterLink();
		rp.registerAsNewUser(fn, ln, emailpart1, emailpart2, pwd);
		
		//varifying account creation
		Assert.assertEquals(rrp.fetchTextofSuccessMessage(), "Your registration completed");
		Reporter.log("test case status=pass",true);
	}
}
