package com.demowebshop.generic_utility;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsHelper 
{
	public class ActionHelper
	{
		public Actions act;
		
		public ActionHelper(WebDriver driver)
		{
			this.act=new Actions(driver);
		}
		
		public void leftMouseClick(WebElement element)
		{
			act.click(element).perform();
		}
		
		//dpoble click
		public void mouseLeftDoubleClick(WebElement element)
		{
			act.doubleClick(element).perform();
		}
		
		//right click
		public void rightMouseClick(WebElement element)
		{
			act.contextClick(element).perform();
		}
		
		//Scrolling
		public void scrollToLocatedElement(WebElement element)
		{
			act.scrollToElement(element).perform();
		}
		
		//scroll by amount
		public void scrollToCoordinates(int x, int y)
		{
			act.scrollByAmount(x,y).perform();
		}
		
		//mouse hover
		public void mouseHoverrOnElement(WebElement element)
		{
			act.moveToElement(element).perform();
		}
		
		//mouse hover
				public void mouseHoveOnCoordinates(int x, int y)
				{
					act.moveByOffset(x,y).perform();
				}
		
		//mouse hover		
				public void mouseHoveOnElementWithPrecision(WebElement element,int x, int y)
				{
					act.moveToElement(element,x,y).perform();
				}
		//navigation arrow down
		public void pressnavigationArrowDown(int numOfTimesToPress)
		{
			for(int i=0; i<numOfTimesToPress; i++)
			{
				act.keyDown(Keys.ARROW_DOWN).keyUp(Keys.ENTER).perform();
			}
		}
		
		//drag and drop
		public void dragElementAndDropOnElement(WebElement source, WebElement target)
		{
			act.dragAndDrop(source, target).perform();
		}
		
		//drag and drop
				public void dragElementAndDropOnCoordinates(WebElement source,int x, int y)
				{
					act.dragAndDropBy(source, x,y).perform();
				}
	}
}
