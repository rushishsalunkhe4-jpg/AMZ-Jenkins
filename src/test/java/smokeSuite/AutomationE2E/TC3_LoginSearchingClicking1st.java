package smokeSuite.AutomationE2E;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ListenerLogic;
import utility.RetryLogic;
@Listeners(ListenerLogic.class)
public class TC3_LoginSearchingClicking1st extends BaseTest 
{
	@Test(retryAnalyzer = RetryLogic.class)
	   public void loginClicking1st() throws InterruptedException
	   {
		 Reporter.log("Browser is Launched Succesfully");
		  HomePage homePage=new HomePage(driver); //creating object of home page,before login which method call                                             //,why create object beacuse this is non static method
		  homePage.hoverOverOnAccountList(driver); //call method hoverOverOnAccountList
		  homePage.clickingOnSignin();
		  
		  
		  LoginPage loginPage= new LoginPage(driver);
		  loginPage.enterUsername();
		  loginPage.clickOnContinueButton();
		  loginPage.enterPassword();
		  loginPage.clickOnSignin();
		  Reporter.log("Login is done Succesfully");
		  
		  Assert.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in","sorry title could not be same");
		  
		  homePage.searchingproduct();
		  Reporter.log("searching the product");
		  
		  SearchResultPage searchResultPage=new SearchResultPage(driver);
		  searchResultPage.clickOn1stproduct(driver);
		  Reporter.log("clicking on the 1st product");
		  
		  Assert.assertEquals(driver.getWindowHandles().size()>1, true);
		  Reporter.log("Test case is pass");
	   }
}
