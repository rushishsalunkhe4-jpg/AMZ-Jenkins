package smokeSuite.AutomationE2E;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultPage {  //home page program past here
      private	WebDriver driver; 
	   @FindBy(xpath ="//a[@class='a-link-normal s-no-outline']")
	  private  List<WebElement> product;   
	   
	  
	   
	   public void clickOn1stproduct(WebDriver driver) throws InterruptedException
	   {
		   product.get(0).click();
		   Thread.sleep(2000);
		Set<String>pcid=   driver.getWindowHandles();
	    Iterator <String>itr = pcid.iterator();
	    String parentIdString = itr.next();
	    String ChildIdString = itr.next();
	    driver.switchTo().window(ChildIdString);
	                       
	
	   }
	 
	   public SearchResultPage(WebDriver driver)  
	   {
		   
		   this.driver = driver;
		   PageFactory.initElements(driver,this);  
		  
	   }
	
}
