package com.qa.Basics;

import org.openqa.selenium.JavascriptExecutor;

public class Scrolling extends BaseClass{

	public static void ScrollDown()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,350)", "");
	}
}
