package testCase;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.Basics.BaseClass;
import pages.WebTable;

public class WebTableTest extends BaseClass{
	
	WebTable wt;
	WebTableTest()
	{
		super();
	}
	
	@BeforeClass
	public void setUp() throws InterruptedException
	{
		initialization();
		Thread.sleep(3000);
	}
	
	@Test(priority = 1)
	public void webTableTest1() throws Exception
	{
		wt = new WebTable();
		wt.goToWebTable();
		Assert.assertEquals(wt.verifyHeading(), "Web Tables", "Heading is not matching check again");
		wt.search("vega");
		Thread.sleep(3000);
		
	}
	@Test(priority = 2, dependsOnMethods = "webTableTest1()")
	public void textTest() throws Exception
	{
		
		Assert.assertEquals(wt.searchTextTest(),true);
		Thread.sleep(2000);
	}
	@Test(priority = 3)
	public void addRecordTest() throws Exception
	{
		//wt.addData("Emp 1");
	}
	
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}

}
