package Tests;

import org.testng.annotations.Test;

import PageObjects.Authentication;
import PageObjects.LandingPage;
import TestComponents.BaseTest;

public class SubmitApplicationTest extends BaseTest {
	
	@Test
	public void submitApplication() throws InterruptedException
	{
		
		LandingPage landingPage = new LandingPage(driver);
		Authentication auth = new Authentication(driver);
		auth.loginToAzure();

	}
}

