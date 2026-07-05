package smokeSuite.AutomationE2E;

import java.sql.Driver;


import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseTest;
import utility.ListenerLogic;
import utility.RetryLogic;
@Listeners(ListenerLogic.class)
public class TC1_LoginToAmazon extends BaseTest 
{
   @Test(retryAnalyzer = RetryLogic.class)
   public void validCredentails() throws InterruptedException     //Note:-for amazon login two page need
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
	  //assertion write in test case
	  
	  Assert.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in","sorry title could not be same");
	  Reporter.log("Test Case is Pass");
   }
}
