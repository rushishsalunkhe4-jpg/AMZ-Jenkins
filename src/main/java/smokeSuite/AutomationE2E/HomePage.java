package smokeSuite.AutomationE2E;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class HomePage 
{
	private	WebDriver driver; //driver la red ale so tyala declare karaycha top la "2"
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));  //implicit wait
    @FindBy(xpath ="//span[@class='nav-line-2 '] ")
    private  WebElement accountAndList;   //accountAndListElement-referance variable  ,,,,,WebElement=single element
   
    @FindBy(xpath ="//a[@data-nav-ref='nav_signin']")
    private WebElement signin;   //sigin cha xpath lihila so signin variable mhanun lihile
   
   //doghan sathi separete method tayar karaychya 
   //webelement cha access specifier private asayala pahije  == udya sangto bole
   //creating separate method for each component
   //add onemore home page because signout is in the home page
   
   
   @FindBy(xpath ="//span[text()='Sign Out']")
   private  WebElement signout;
   
   @FindBy(id ="twotabsearchtextbox")
   private  WebElement search;
   
   public void searchingproduct() throws InterruptedException 
   {
	   wait.until(ExpectedConditions.visibilityOf(search)); 
	   search.sendKeys("shoe"+Keys.ENTER);
   } 
   
   public void signout(WebDriver driver) throws InterruptedException
   {
	   wait.until(ExpectedConditions.visibilityOf(accountAndList));  //implicit wait concept use
	   //create an object on globale level
	   //use a utilize metheod all over
	   Actions a1=new Actions(driver);  //driver la red ale so tyala declare karaycha top la "1"
	   a1.moveToElement(accountAndList).perform();
	   wait.until(ExpectedConditions.elementToBeClickable(signout));  //implicit wait concept use
	   signout.click();
   }
   
   public void hoverOverOnAccountList(WebDriver driver)
   {
	   wait.until(ExpectedConditions.visibilityOf(accountAndList));
	   Actions a1=new Actions(driver);  //driver la red ale so tyala declare karaycha top la "1"
	   a1.moveToElement(accountAndList).perform();
   }
   public void clickingOnSignin() throws InterruptedException 
   {
	   wait.until(ExpectedConditions.elementToBeClickable(signin)); 
	   signin.click();
   }
   public HomePage(WebDriver driver)  //initialize global variable in this
   {
	   PageFactory.initElements(driver,this);  //this keyword use to call globale variable
   }
}
