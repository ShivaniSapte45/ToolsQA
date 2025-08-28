package testCase;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.Basics.BaseClass;

import pages.RadioButton;

public class RadioButtonTest extends BaseClass{
	
	RadioButton rb;
	public RadioButtonTest()
	{
		super();
	}
	
	@BeforeClass
	public void Setup()
	{
		initialization();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	@Test(priority = 1)
	public void clickOnRadiobuttonTest1()
	{
		rb = new RadioButton();
		rb.goToRadioButton();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		Assert.assertEquals(rb.checkURL(), "https://demoqa.com/radio-button", "URL is not matching check again");
	}
	
	//@Test(priority = 2)
	public void checkYesButtonTest1() throws Exception
	{
		Assert.assertEquals(false, rb.yesTest());
		
		//compare text after selecting yes option
		rb.yesTest();
		Thread.sleep(2000);
		Assert.assertEquals(rb.yesSelect(), "Yes", "It should display yes text.");
	}
	
	@Test(priority = 3)
	public void noDisableTest()
	{
		Assert.assertEquals(rb.noTest(), true, "No options is enabled.");
	}
	

	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
}
