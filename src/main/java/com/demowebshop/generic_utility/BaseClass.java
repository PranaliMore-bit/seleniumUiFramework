package com.demowebshop.generic_utility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.demowebshop.object_repository.HomePage;

public class BaseClass {
	public FileUtility fu;
	public WebDriverUtility wdu;
	public static WebDriver driver;
	public String browser;
	public String url;
	public String email;
	public String password;
	public HomePage hp;
	public ScreenshotUtility su;
	@BeforeSuite
	public void configBeforeSuite()
	{
		System.out.println("Initiating Suite execution and Connecting to Database");
	}
	@BeforeTest
	public void configBeforeTest()
	{
		System.out.println("Intializing Before Test execution and Setting Environment Variable");
	}
	@BeforeClass
	public void configBeforeClass() throws IOException
	{
		System.out.println("Initiating Before Class Execution");
		fu=new FileUtility();
		 browser=fu.fetchdataFromPropertyFile("Browser");
		 url = fu.fetchdataFromPropertyFile("URL");
		 email = fu.fetchdataFromPropertyFile("ValidEmail");
		 password = fu.fetchdataFromPropertyFile("ValidPassword");
	}
	@BeforeMethod
	public void configBeforeMethod()
	{
		System.out.println("Initiating Before Method Execution");
		
		if(browser.contains("chrome")) {
			 driver=new ChromeDriver();
		}
		else if(browser.contains("edge")) {
			 driver=new EdgeDriver();
		}
		else if(browser.contains("firefox")) {
			 driver=new FirefoxDriver();
		}
		wdu=new WebDriverUtility();
		hp=new HomePage(driver);
		wdu.maximizeBrowser(driver);
		wdu.addGlobalWaitToPage(driver, 10);
		wdu.openWebPage(driver, url);
	}
	@AfterMethod
	public void configAfterMethod()
	{
		//wdu.quitFromTheBrowser(driver);
	}
	@AfterClass
	public void configAfterClass()
	{
		System.out.println("Terminating the class execution");
	}
	@AfterTest
	public void configAfterTest()
	{
		System.out.println("Terminating the Test execution");
	}
	@AfterSuite
	public void configAfterSuite()
	
	{
		System.out.println("Terminating the Suite execution and desconecting from database");
	}
}
