package com.qa.Basics;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseClass {

	public static WebDriver driver;
	public static Properties prop;
	
	public BaseClass()
	{
		prop = new Properties();
		try {
			FileInputStream frs = new FileInputStream("E:\\New folder\\Eclipse WS\\ToolsQA\\src\\main\\java\\com\\qa\\config\\config.properties");
			prop.load(frs);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	
	public void initialization()
	{
		String BrowserName = prop.getProperty("browser");
		if(BrowserName.equalsIgnoreCase("chrome"))
		{
			System.setProperty("webdriver.chrome.driver", "E:\\New folder\\Eclipse WS\\LumaWeb\\driver\\chromedriver.exe");
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--remote-allow-origins=*");
			driver= new ChromeDriver(options);
		}
		else {
			System.out.println("Enter valid browser name");
		}
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(2,TimeUnit.SECONDS);
		driver.get(prop.getProperty("url"));
	}
	
}
