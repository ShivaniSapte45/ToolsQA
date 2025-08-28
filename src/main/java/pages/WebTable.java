package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.Basics.BaseClass;
import com.qa.Basics.Scrolling;

public class WebTable extends BaseClass{
	
		
	@FindBy(xpath = "//span[text() = 'Web Tables']")
	WebElement webTable;
	@FindBy(xpath = "//div[text() = 'Web Tables']")
	WebElement heading;
	@FindBy(id = "searchBox")
	WebElement search;
	@FindBy(id = "basic-addon2")
	WebElement searchClick;
	@FindBy(xpath = "//div[@class = 'rt-tr -odd']")
	WebElement checkText;
	@FindBy(id = "addNewRecordButton")
	WebElement addRecord;
	@FindBy(id = "firstName")
	WebElement firstName;
	@FindBy(id = "lastName")
	WebElement lastName;
	//@FindBy()
	@FindBy(id = "submit")
	WebElement submit;
	
	public WebTable()
	{
		PageFactory.initElements(driver, this);
	}
	
	public void goToWebTable()
	{
		Scrolling.ScrollDown();
		webTable.click();
	}
	
	public String verifyHeading()
	{
		String headingNamee = heading.getText();
		return headingNamee;
	}
	
	public void search(String searchText)
	{
		search.sendKeys(searchText);
		searchClick.click();
	}

	public boolean searchTextTest()
	{
		String textTest = checkText.getText();
		System.out.println(textTest);
		if(textTest.contains("Vega"))
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
	public void addData(String fname, String lname) throws Exception
	{
		addRecord.click();
		Thread.sleep(2000);
		firstName.sendKeys(fname);
		lastName.sendKeys(lname);
		submit.click();
		Thread.sleep(2000);
	}
}
