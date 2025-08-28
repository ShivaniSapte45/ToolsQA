package testCase;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.qa.Basics.BaseClass;
import pages.CheckBox;

public class CheckBoxTest extends BaseClass{

	CheckBox cb;
	public CheckBoxTest()
	{
		super();
	}
	
	@BeforeClass
	public void Setup() throws Exception
	{
		initialization();
		Thread.sleep(5000);
	}
	
	@Test(priority = 1)
	public void test1()
	{
		cb=new CheckBox();
		cb.clickOnCheckBox();
		Assert.assertEquals(cb.clickOnCheckBox(), "Check Box");
	}
	
	@Test(priority = 2)
	public void test2() throws InterruptedException
	{
		Assert.assertEquals(false,cb.defaultCheckBox(), "condition not matched.");
		Thread.sleep(2000);
		
		cb.selectCheckBox();
	}
	@Test(priority = 3)
	public void expandTest()
	{
		cb.expand();
		Assert.assertEquals(false, cb.desktopDeselectionTest(),"Desktop option is selected");
		//after deselecting desktop option icon of home get change from tick to - below we are verifying it. 
		String classText = "rct-icon rct-icon-half-check";
		Assert.assertEquals(cb.homeCBoxTest(), classText, "Attribute value is not matching");
	}
	@Test(priority = 4)
	public void resultCompareTest()
	{
		cb.resultTestAfterDeselectDesktop();
	}
	@Test(priority = 5)
	public void resultDisplayVerify() throws Exception
	{
		cb.clickOnExpandAll();
		Assert.assertEquals(true, cb.checkRestAfterExpandin());
	}
	
	@AfterClass
	public void teardown()
	{
		driver.close();
	}
}
