package Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base3.Baseclass;

public class Homepage  extends Baseclass {
	
	

	public WebDriver driver;
	public Select select; 
	public Actions action;
	public WebDriverWait wait;
	public  Homepage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements( driver,this);	
	   }

	
	
	 @FindBy(xpath = "//div[@id='nav-logo']")
	    public WebElement logo;
	  
	  @FindBy(linkText = "MX Player")
	    public WebElement mxPlayer;

	    @FindBy(xpath = "//span[text()='Movies']")
	    public WebElement mxplayerText;
	    
	    @FindBy(linkText = "Bestsellers")
	    public WebElement bestsellers;

	    @FindBy(xpath = "//a[text()='Most Gifted']")
	    public WebElement bestsellerText;

	    @FindBy(linkText = "Mobiles")
	    public WebElement mobiles;

	    @FindBy(xpath = "//span[text()='Mobile Accessories'] ")
	    public WebElement mobilesText;
	    
	    @FindBy(linkText = "Electronics")
	    public WebElement electronics;

	    @FindBy(xpath = "//span[text()='Accessories']")
	    public WebElement electronicsText;


	    
	    @FindBy(linkText = "Amazon Pay")
	    public WebElement amazonPay;

	    @FindBy(xpath = "//span[text()='Flights']")
	    public WebElement amazonPayText;
	    
	    
	    @FindBy(xpath = "//input[@id='twotabsearchtextbox']")
	    public WebElement searchbox;
	    
	    
	    


	    @FindBy(xpath = "//div[contains(@id,'icp-nav-flyout')]//child::span[@class='nav-line-2']")
	    public WebElement LanguageSelect;

	    @FindBy(xpath = "(//span[text()='HI'])[1]")
	    public WebElement HindiLanguageSelect;


	    
	    
	    @FindBy (css="input#add-to-cart-button")
	    public WebElement AddToCart;
	    
	  
	    
	    
	    @FindBy (xpath="//h2[contains(@class,'a-size-base-plus')]")
	    List<WebElement> itemSearch;
	    
	   


	    
	 @FindBy (css="[data-feature-id='proceed-to-checkout-action']")
	 public WebElement ProcessToBuy;
	 
	 

	    @FindBy(xpath="//span[@id='nav-link-accountList-nav-line-1']") 
		private WebElement login ;  
		@FindBy(xpath="//input[@id='ap_email_login']") 
		private WebElement email; 
		@FindBy(xpath="//span[@id='continue']") 
		private WebElement continu; 
		@FindBy(xpath="//input[@id='ap_password']") 
		private WebElement password; 
		@FindBy(xpath="//input[@id='signInSubmit']")  
		private WebElement submit;


	   public String VerifyLogo() {
	        return logo.getText();
	    }
	    
	    

	    public String verifymxPlayer() {
	        mxPlayer.click();
	        String mtext = mxplayerText.getText().trim();
	        driver.navigate().back();
	        return mtext;
	    }
	    

	    public String verifyBestsellers() {
	        bestsellers.click();
	        String btext = bestsellerText.getText().trim();
	        driver.navigate().back();
	        return btext;
	    }
	    
	    public String verifymobiles() {
	        mobiles.click();
	        String mtext = mobilesText.getText().trim();
	        driver.navigate().back();
	        return mtext;
	    }
	    
	    public String verifyelectronics() {
        electronics.click();
        String etext = electronicsText.getText().trim();
        driver.navigate().back();
        return etext;
    }
	    
	    
	    public String Verifyamazonpay() {
	        amazonPay.click();
	        String amtext= amazonPayText.getText().trim();
	        driver.navigate().back();
	        return amtext;
	    }
	    
	    
	    public String verifyHindiLanguageOption() {
	          driver.navigate().refresh();
	          action = new Actions(driver);
	          action.moveToElement(LanguageSelect).perform();
	          HindiLanguageSelect.click();
	          return HindiLanguageSelect.getText().trim();
	      }


	      public void verifysearch(String item) {
	    	  searchbox.sendKeys(item);
	    	  searchbox.sendKeys(Keys.ENTER);
	    	 
	    	  
	     }
	     	      
		  public void verifyCart() {
			  
			  List<WebElement>list= new ArrayList<WebElement>(itemSearch);
		    	list.get(0).click();    	
		    	
		   
		  }
		  public void cartclick()	{
			  AddToCart .click();
 
		  }
		  
		  public void search()	{
    		 ProcessToBuy.click();		    		 
		    		 
		    	 }
			  
	      public void verifySignIn(String emails) {
	      
	      
	  
	        email.sendKeys(emails);
	        continu.click();
	       
	       
	        action = new Actions(driver);
	     //  driver.navigate().refresh();
	     //   return submit.getText().trim();
	           
	      }
	      public void verifypass(String passs) {
		      
 
	      password.click();
	        password.sendKeys(passs);
	        submit.click();
	      
	      }  
	      
}










	  
	 




