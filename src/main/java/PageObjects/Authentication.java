package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import CommonComponents.Common;

public class Authentication extends Common{
	
	WebDriver driver;
	
	//Locators
	By entraID = By.xpath("//a[@id='idp1']");
	By email = By.id("i0116");
	By next = By.cssSelector("#idSIButton9");
	By pwd = By.name("passwd");

	
	
	public Authentication(WebDriver driver)
	{
		super(driver);
		this.driver =driver;
	}
	
	
	public void loginToAzure() throws InterruptedException
	{
		driver.findElement(entraID).click();
		driver.findElement(email).sendKeys("mahesh.b.adigopula@qdf.gov.qa");
		driver.findElement(next).click();
		driver.findElement(pwd).sendKeys("Sunta@3713@");
		waitForLoadingToDisappear();
		driver.findElement(next).click();
		Thread.sleep(10000);

		driver.findElement(next).click();
		
	}

}
