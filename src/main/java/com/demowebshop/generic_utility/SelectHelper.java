package com.demowebshop.generic_utility;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectHelper 
{
	public Select sel;
	public SelectHelper(WebElement dropDownElement)
	{
		this.sel=new Select(dropDownElement);
	}
	
	//Selection methods
	public void selectOptionsFromDropDown(int indexNo)
	{
		sel.selectByIndex(0);
	}
	//Selection methods
		public void selectOptionsFromDropDown(String valueAttribute)
		{
			sel.selectByValue(valueAttribute);
		}
	
	//Selection methods
		public void selectOptionsFromDropDownByText(String visibleText)
		{
			sel.selectByVisibleText(visibleText);
		}
	//Selection methods
		public void selectOptionsFromDropDownByPartialText(String visibleText)
		{
			sel.deSelectByContainsVisibleText(visibleText);
		}
		
		//deSelection methods
		public void deselectOptionsFromDropDown(int indexNo)
		{
			sel.deselectByIndex(0);
		}
		//deSelection methods
			public void deselectOptionsFromDropDown(String valueAttribute)
			{
				sel.deselectByValue(valueAttribute);
			}
		
		//deSelection methods
			public void deselectOptionsFromDropDownByText(String visibleText)
			{
				sel.deselectByVisibleText(visibleText);
			}
		//deSelection methods
			public void deselectOptionsFromDropDownByPartialText(String visibleText)
			{
				sel.deSelectByContainsVisibleText(visibleText);
			}
		//deselect all
			public void deselectAlloptions()
			{
				sel.deselectAll();
			}
		//all  options
			public void fetchAllOptionsInDropDown()
			{
				List<WebElement> options = sel.getAllSelectedOptions();
				for(WebElement webElement:options)
				{
					System.out.println(webElement.getText());
				}
			}
		//all selected options
			public void fetchAllSelectedOptionsInDropDown()
			{
				List<WebElement> options = sel.getAllSelectedOptions();
				for(WebElement webElement:options)
				{
					System.out.println(webElement.getText());
				}
			}
		//multiple
			public boolean checkForMultiSelectDropDown()
			{
				return sel.isMultiple();
			}
}
