package testCase;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.qa.Basics.BaseClass;

import pages.CheckBox;
import pages.TextBox;

public class TextBoxTest extends BaseClass {
	TextBox tb;

	TextBoxTest()
	{
		super();
	}
	
	@BeforeClass
	public void setup() throws Exception
	{
		initialization();
		Thread.sleep(2000);
		
	}
	@Test(priority = 1)
	public void textBoxTestCase() throws Exception
	{
		tb = new TextBox();
		tb.clickOnTextBox();
		tb.enterDetails("Harry","harry@yopmail.com", "Address 1", "Address 2");
		Thread.sleep(2000);
	}
	
	@Test(priority = 2)
	public void headerVerfication()
	{
		Assert.assertEquals("Text Box",tb.verifyHeader());
		
	}
	
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}

	
}
