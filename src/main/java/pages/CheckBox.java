package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.Basics.BaseClass;
import com.qa.Basics.Scrolling;

public class CheckBox extends BaseClass{
	
	@FindBy(xpath = "//span[text() = 'Check Box']")
	WebElement checkBox1;
	
	@FindBy(xpath = "//div[@class='main-header']")
	WebElement checkBoxTitle;
	
	@FindBy(xpath = "//span[text() = 'Home']")
	WebElement homeClick;
	
	@FindBy(id = "result")
	WebElement result;
	
	@FindBy(xpath = "//button[@title= 'Toggle']")
	WebElement toggle;
	
	@FindBy(xpath = "//span[text() = 'Desktop']")
	WebElement desktop;
	
	@FindBy(xpath = "//span[@class = 'rct-checkbox']//*[@stroke = 'currentColor']")
	WebElement homeBoxTest;
	
	@FindBy(xpath = "//button[@title = 'Expand all']")
	WebElement expandAll;
	
	@FindBy(xpath = "//span[text() = 'Radio Button']")
	WebElement radioButton;
	
	public CheckBox()
	{
		PageFactory.initElements(driver, this);
	}
	
	public String clickOnCheckBox()
	{
		checkBox1.click();
		String title = checkBoxTitle.getText();
		return title;
	}
	
	public boolean defaultCheckBox()
	{
		boolean selected = homeClick.isSelected();
		return selected;
	}
	
	public void selectCheckBox()
	{
		homeClick.click();
		System.out.println(result.getText());

	}
	
	public void expand()
	{
		//expand home option
		toggle.click();
		//deselect desktop option.
		desktop.click();
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public boolean desktopDeselectionTest()
	{
		//after deslecting desktop verify its deselected or not.
		boolean desktopDeSelect = desktop.isSelected();
		return desktopDeSelect;
	}
	
	public String homeCBoxTest()
	{
		//after delecting desktop option in home check-box showing - instead of tick. 
		String homeBoxIconTest = homeBoxTest.getAttribute("class");
		return homeBoxIconTest;
	}
	
	public void resultTestAfterDeselectDesktop()
	{
		//after deselcting desktop option at bottom in result desktop option should be invisible.
		Scrolling.ScrollDown();
		String resultAfterDeselectDesktop = result.getText();
		if (resultAfterDeselectDesktop.contains("desktop"))
		{
			System.out.println("Failed - After deselecting desktop option in result still its showing desktop.");
		}else {
			System.out.println("Pass - After deselecting desktop option in result its not showing desktop.");
		}
	}
	
	public void clickOnExpandAll() throws Exception
	{
		expandAll.isEnabled();
		expandAll.click();
		homeClick.click();
		Thread.sleep(2000);
		homeClick.click();
		Thread.sleep(2000);	
		Scrolling.ScrollDown();
	}
	public boolean checkRestAfterExpandin()
	{
		boolean resultDisplayTest = result.isDisplayed();
		return resultDisplayTest;
	}
	
	

}
