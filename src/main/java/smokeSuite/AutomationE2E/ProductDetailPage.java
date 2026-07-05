package smokeSuite.AutomationE2E;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailPage {  //home page program past here
      private	WebDriver driver; 
	   @FindBy(id ="wishListMainButton")
	  private WebElement wishlist;   
	   
	
	   @FindBy(xpath ="//input[@aria-label='Continue shopping']")
		  private WebElement continueShopping;   
	  
	  
	   @FindBy(id ="add-to-cart-button")
		  private WebElement ClickOnAddToCart;
	   
	   public void clickOnWhishlist() throws InterruptedException
	   {
		   Thread.sleep(2000);
		   wishlist.click();
	   }
	   public void clickOncontinueShopping() throws InterruptedException
	   {
		   Thread.sleep(2000);
		   continueShopping.click();
	   }
	   public void clickOnAddToCart() throws InterruptedException
	   {
		   Thread.sleep(2000);
		   ClickOnAddToCart.click();
	   }
	 
	   public ProductDetailPage(WebDriver driver)  
	   {
		   
		   this.driver = driver;
		   PageFactory.initElements(driver,this);  
		  
	   }
	
}
