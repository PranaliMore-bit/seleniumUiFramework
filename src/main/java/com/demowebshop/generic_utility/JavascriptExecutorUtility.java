package com.demowebshop.generic_utility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavascriptExecutorUtility 
{
	public JavascriptExecutor js;
	public JavascriptExecutorUtility(WebDriver driver)
	{
		this.js=(JavascriptExecutor)driver;
	}
	
	//scrolling
	public void scrollFromOriginusingCoordinates(int x,int y)
	{
		js.executeScript("window.scrollTo("+x+","+y+")");
	}
	
	public void scrollFromCurrentPositionusingCoordinates(int x,int y)
	{
		js.executeScript("window.scrollTo("+x+","+y+")");
	}
	public void scrolltotheElement(boolean upOrDown, WebElement target)
	{
		js.executeScript("aurguments[0].scrollIntoView("+upOrDown+")",target);
	}
	
	//clicking
	public void clickOnlocatedElement(WebElement target)
	{
		js.executeScript("aurguments[0].click()",target);
	}
	
	//typing
	public void enterTextInTheElement(String text,WebElement target)
	{
		js.executeScript("aurguments[0].value="+text+"",target);
	}
}
