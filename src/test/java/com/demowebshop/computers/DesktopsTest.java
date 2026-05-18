package com.demowebshop.computers;

import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic_utility.BaseClass;
import com.demowebshop.object_repository.BuildYourOwnComputerPage;
import com.demowebshop.object_repository.ComputersPage;
import com.demowebshop.object_repository.DesktopsPage;
import com.demowebshop.object_repository.HomePage;
import com.demowebshop.object_repository.ShoppingCartPage;

@Listeners(com.demowebshop.generic_utility.ListenersImplementations.class)
public class DesktopsTest extends BaseClass {
	@Test(groups = {"Regression","Smoke","System"})
	public void addProductToCart() throws IOException
	{
		//Launching browser
		
		//clic computers
		hp.clickOnComputersLink();
		
		//click on desktop
		
		ComputersPage cp=new ComputersPage(driver);
		cp.clickOnDesktopsLink();
		
		DesktopsPage desp=new DesktopsPage(driver);
		desp.performAddToCartForBuildYourOwnComputer();
		
		//Click on 400gb HDD
		 //Add to cart in page
		BuildYourOwnComputerPage bcp=new BuildYourOwnComputerPage(driver);
		bcp.clickOn400GBRadioButton();
		bcp.clickAddToCartButton();
		//bcp.chooseHddAndAddToCart();
		
		 //Click shopping cart
		 hp.clickOnShoppingCartLink();
		 
		 //Verify
		 ShoppingCartPage sp=new ShoppingCartPage(driver);
		 Assert.assertEquals(sp.fetchProductName(), "Build your own computer");
		 Reporter.log("test case status=pass",true);
	}
}		 
					

		
		
	
