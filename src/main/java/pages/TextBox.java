package pages;


import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.qa.Basics.BaseClass;
import com.qa.Basics.ForLoop;
import com.qa.Basics.Scrolling;

public class TextBox extends BaseClass {
	
	@FindBy(xpath = "//span[text()='Text Box']")
	WebElement textBox;
	
	@FindBy(xpath = "//input[@id = 'userName']")
	WebElement username;
	
	@FindBy(xpath = "//input[@id = 'userEmail']")
	WebElement mailID;
	
	@FindBy(xpath = "//textarea[@id = 'currentAddress']")
	WebElement currentAddress;
	
	@FindBy(xpath = "//textarea[@id = 'permanentAddress']")
	WebElement permanentAddress;
	
	@FindBy(id = "submit")
	WebElement submit;
	
	@FindBy(xpath = "//*[@id='name']")
	WebElement nameText;
	
	@FindBy(xpath = "//*[@id='email']")
	WebElement email;
	
	@FindBy(xpath = "//p[@id='currentAddress']")
	WebElement cAdd;
	
	@FindBy(xpath = "//p[@id='permanentAddress']")
	WebElement pAdd;
	
	@FindBy(xpath = "//div[@class = 'main-header']")
	WebElement header;
	
	public TextBox()
	{
		PageFactory.initElements(driver, this);
	}
	
	ForLoop fl = new ForLoop();
	
	public void clickOnTextBox()
	{
		textBox.click();
	}
	
	public void enterDetails(String name, String mailId, String cAddress, String pAddress)
	{
		username.sendKeys(name);
		mailID.sendKeys(mailId);
		currentAddress.sendKeys(cAddress);
		permanentAddress.sendKeys(pAddress);
		
		Scrolling.ScrollDown();
		submit.click();

		Scrolling.ScrollDown();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String FirstName = nameText.getText();
	    HashMap<String, String> mtest = new HashMap<>();
	    mtest.put("nam", FirstName);
	    String[] fname = mtest.get("nam").split(":");
	    String finame = fname[1];
	    System.out.println(fname[1]);
	    // not working 
	    if(finame.contains(FirstName))
	    {
	    	System.out.println("matching first name");
	    }
	    
		fl.splitNameTest(FirstName, name);
		
		String emailID = email.getText();
		fl.splitNameTest(emailID, mailId);
		
		String CurrentAdd = cAdd.getText();
		fl.splitNameTest(CurrentAdd, cAddress);
		
		String PermanentAdd = pAdd.getText();
		fl.splitNameTest(PermanentAdd, pAddress);
	}
	
	public String verifyHeader()
	{
		String headerName = header.getText();
		return headerName;
	}

}
