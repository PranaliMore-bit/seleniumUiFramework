package com.demowebshop.generic_utility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility 
{
	//to switch the driver control to the child window
	public void switchToChildWindow(WebDriver driver, String childWindowurl)
	{
		Set<String> allIds = driver.getWindowHandles();
		for(String windowId : allIds)
		{
			driver.switchTo().window(windowId);
			if(driver.getCurrentUrl().contains(childWindowurl))
			{
				break;
			}
		}
	}
	
	public void switchToChildWindow(String pageTitle, WebDriver driver)
	{
		Set<String> allIds = driver.getWindowHandles();
		for(String windowId : allIds)
		{
			driver.switchTo().window(windowId);
			if(driver.getCurrentUrl().contains(pageTitle))
			{
				break;
			}
		}
	}
	
	//to launch and switch the control to new window
	public void launchNewWindow(WebDriver driver)
	{
		driver.switchTo().newWindow(WindowType.WINDOW);
	}
	
	//to launch and switch the control to new tab
	public void launchNewtab(WebDriver driver)
	{
		driver.switchTo().newWindow(WindowType.TAB);
	}
	
	//manage the window
	public void maximizeBrowser(WebDriver driver)
	{
		driver.manage().window().maximize();
	}
	
	//full scren
	public void launchBrowserInFullScreen(WebDriver driver)
	{
		driver.manage().window().fullscreen();
	}
	
	//getSize
	public Dimension fetchBrowserDimension(WebDriver driver)
	{
		Dimension dim = driver.manage().window().getSize();
		return dim;
	}
	//setSize
	public void setBrowserSize(WebDriver driver, int width, int height)
	{
        Dimension size = new Dimension(width, height);
        driver.manage().window().setSize(size);
    }
	
	//getPosition
	public Point fetchBrowserCoordinates(WebDriver driver)
	{
		return driver.manage().window().getPosition();
	}
	
	//setPosition
	public void setBrowserCoordinates(WebDriver driver, int x, int y)
	{
		driver.manage().window().setPosition(new Point(x,y));
	}
	
	//implicitWait
	public void addGlobalWaitToPage(WebDriver driver,long seconds)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	}
	
	//ExplicitWait
	public void waitForElementToBeVisible(WebDriver driver,long seconds,WebElement element)
	{
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(seconds));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	//alert
	public void acceptJavaScriptPopup(WebDriver driver)
	{
		driver.switchTo().alert().accept();
	}
	//alert
	public void dismissJavaScriptPopup(WebDriver driver)
	{
		driver.switchTo().alert().dismiss();
	}
	
	public void addTextAndacceptJavaScriptPopup(WebDriver driver,String inputText)
	{
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(inputText);
		alert.accept();	
	}
	public void addTextAndDismissJavaScriptPopup(WebDriver driver,String inputText)
	{
		Alert alert = driver.switchTo().alert();
		alert.sendKeys(inputText);
		alert.dismiss();
	}
	
	//getText
	public String fetchJavaScriptPopupMessage(WebDriver driver)
	{
		return driver.switchTo().alert().getText();
	}
	//frames
	public void switchTheControlToFrame(WebDriver driver, int frameIndex)
	{
		driver.switchTo().frame(frameIndex);
	}
	public void switchTheControlToFramebyAtrributeName(WebDriver driver, String nameOrId)
	{
		driver.switchTo().frame(nameOrId);
	}
	public void switchTheControlToFramebyLocatedWebElement(WebDriver driver, WebElement element)
	{
		driver.switchTo().frame(element);
	}
	public void switchTheControlByToParentFrame(WebDriver driver)
	{
		driver.switchTo().parentFrame();
	}
	public void switchTheControlByToMainpage(WebDriver driver)
	{
		driver.switchTo().defaultContent();
	}
	//navigation
	public void navigateToWebPage(WebDriver driver,String url)
	{
		driver.navigate().to(url);
	}
	public void navigateToForwardWebPage(WebDriver driver,String url)
	{
		driver.navigate().forward();
	}
	public void navigateToBackwardWebPage(WebDriver driver,String url)
	{
		driver.navigate().back();
	}
	public void refreshTheWebPage(WebDriver driver,String url)
	{
		driver.navigate().refresh();
	}
	//get
	public void openWebPage(WebDriver driver,String url)
	{
		driver.get(url);
	}
	//gettitle
	public String fetchTitleOfCurrentPage(WebDriver driver)
	{
		return driver.getTitle();
	}
	//getCrrentUrl
	public String fetchUrlOfCurrentPage(WebDriver driver)
	{
		return driver.getCurrentUrl();
	}
	//close
	public void closeTheCurrentBrowserWindow(WebDriver driver)
	{
		driver.close();
	}
	//quite
	public void quitFromTheBrowser(WebDriver driver)
	{
		driver.quit();
	}
}

























