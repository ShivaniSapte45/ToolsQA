package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.Basics.BaseClass;
import com.qa.Basics.Scrolling;

public class RadioButton extends BaseClass{
	
	@FindBy(xpath = "//span[text() = 'Radio Button']")
	WebElement RadioButton1;
	
	@FindBy(id = "yesRadio")
	WebElement yes;
	
	@FindBy(xpath = "//div[@class = 'custom-control custom-radio custom-control-inline']//label[text() = 'Yes']")
	WebElement text;
	
	@FindBy(xpath = "//label[@for='noRadio']")
	WebElement no;
	
	public RadioButton()
	{
		PageFactory.initElements(driver, this);
	}
	
	public void goToRadioButton()
	{
		Scrolling.ScrollDown();
		RadioButton1.click();
	}
	
	public String checkURL()
	{
		String URLTest = driver.getCurrentUrl();
		return URLTest;
	}
	
	public boolean yesTest()
	{
		boolean yesSelected = yes.isSelected();
		return yesSelected;
	}
	
	public String yesSelect()
	{
		yes.click();
		String textAfterSelectingYes = text.getText();
		return textAfterSelectingYes;
	}
	
	public boolean noTest()
	{
		boolean notAllowed = no.isEnabled();
		return notAllowed;
	}

}
