package smokeSuite.AutomationE2E;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {  //home page program past here
      private	WebDriver driver; 
      WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));  //implicit wait
	   @FindBy(name ="email")
	  private  WebElement username;   
	   
	   @FindBy(id ="continue")
	   private WebElement continueButton;  
	   
	   
	   @FindBy(name ="password")
	  private  WebElement password;   
	   
	   @FindBy(id ="signInSubmit")
	   private WebElement signin;  
	  
	
	   @FindBy(xpath  ="//div[@id='claim-collection-container']/h1")
	   private WebElement textLoginPage;  
	   
	   public void enterUsername()
	   {
		   wait.until(ExpectedConditions.visibilityOf(username));		  
		   username.sendKeys("9021478002");
	   }
	   public void clickOnContinueButton()
	   {
		   wait.until(ExpectedConditions.elementToBeClickable(continueButton));
		   continueButton.click();
	   }
	   public void enterPassword() throws InterruptedException
	   {
		   wait.until(ExpectedConditions.visibilityOf(password));
		   password.sendKeys("Rushi@1997");;
	   }
	   public void clickOnSignin()
	   {
		   wait.until(ExpectedConditions.elementToBeClickable(signin));
		   signin.click();
	   }
	   
	 //div[@id='claim-collection-container']/h1
	   public LoginPage(WebDriver driver)  
	   {
		   
		   this.driver = driver;
		   PageFactory.initElements(driver,this);  
		   //driver → Current WebDriver instance (ChromeDriver, FirefoxDriver, etc.).
		   //this → Refers to the current page class (LoginPage).
	   }
	   //doing next line for assertion
	   public String VerifyTheTextInLoginpage()
	   {
		String actualBeviour =  textLoginPage.getText();
		return actualBeviour;
	   }
}
