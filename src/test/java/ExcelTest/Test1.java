package ExcelTest;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class Test1 {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\Basic\\Driver\\chromedriver.exe");
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.sbisecurities.in/calculators/fd-calculator");
		
		JavascriptExecutor js =  (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,100)");
		
		
		String filePath = "E:\\New folder\\Eclipse WS\\ToolsQA\\ExcelFiles\\Testdata.xlsx";
		
		ExcelUtility eu = new ExcelUtility(filePath,"Sheet1");
		
		int rowCount = eu.getRowCount();
		
		for(int i=1; i<rowCount; i++)
		{
			String fi = eu.getCellData(i,0);
			String time = eu.getCellData(i,1);
			String rate = eu.getCellData(i,2);
			String frequency = eu.getCellData(i,3);
			String amount = eu.getCellData(i,4);
			
			driver.findElement(By.xpath("//input[@name = 'fd_investment']")).sendKeys(fi);
			driver.findElement(By.xpath("//input[@name= 'years']")).sendKeys(time);
			driver.findElement(By.xpath("//input[@id= 'input_interest']")).sendKeys(rate);
			
			Select fre = new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			fre.selectByVisibleText(frequency);
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
			
			String Tamount = driver.findElement(By.xpath("//div[@id='lumpsum_return']//span")).getText();

			String digits = Tamount.replaceAll("[^\\d]", "");       // Removes non-digits
			
			
			if(Double.parseDouble(amount)== Double.parseDouble(digits))
			{
				System.out.println("Passed");
				eu.setCellData(i, 6, "Pass");
				eu.fillGreenColor(i, 6);
			}
			else
			{
				System.out.println("Failed");
				eu.setCellData(i, 6, "Fail");
				eu.fillRedColor(i, 6);
			}
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[@class='btn sidebar-btn w-100 current-page']")).click();
		}//end of for loop.

		//driver.quit();

	}

}
