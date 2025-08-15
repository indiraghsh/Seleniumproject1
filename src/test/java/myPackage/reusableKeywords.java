package myPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.lang.*;
import org.openqa.selenium.WebDriver.Timeouts;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.concurrent.TimeUnit;
//import java.util.function.Function;

public class reusableKeywords extends objects {

	public static WebDriver driver;

public static WebDriver openBrowser() throws Exception{
		
		if(browser == "Chrome") {
			
			System.setProperty("WebDriver.chrome.driver", ChromedriverPath);
			
			driver = new ChromeDriver();
			
			} else  {
			
            System.setProperty("WebDriver.gecko.driveplummetedr", firefoxDriverPath);
			
			driver = new FirefoxDriver();
			  
			} 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.get(url);
		
		driver.manage().window().maximize();
		
		Thread.sleep(10000);
return driver;
	}



//click method with 1 argument
public void click(String locator) throws Exception
{
	
	driver.findElement(By.xpath(locator)).click();
}
//Quit Driver
		public void quitDriver()
		{
			 driver.quit();
			 
		}
		
		//Close Driver
		public void closeBrowser() {
			   
			   driver.close();
		   }
		//for text input in the text box
		public void inputtext(String locator, String text) throws Exception
		{
			click(locator);
			driver.findElement(By.xpath(locator)).clear();
			driver.findElement(By.xpath(locator)).sendKeys(text);
			
		}
		
		//Verify if the element is visible
				//public void elementvisible(String locator, int time) throws Exception
				//{
					//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(time));
					//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
					
					//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
									
				//}
		// Verify if the element is present
				public boolean elementpresent(String locator) {
					
					try {
						
						driver.findElement(By.xpath(locator));
						return true;
						
					} catch(Exception e) {
						
						return false;
					}
				}

				
				public void selectByValue(String locator, String value) throws Exception{
					  Select dropdown = new Select(driver.findElement(By.xpath(locator)));
					  dropdown.selectByValue(value);
				  }
				

}
