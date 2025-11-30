package Testcase;

import java.util.Iterator;
import java.util.Set;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Base3.Baseclass;
import Page.Dataprovider;
import Pages.Dataproviders;
import Pages.Homepage;

public class Testcases extends Baseclass {
	
	private SoftAssert sa;
	
	
	
	
	
	
   @Test(priority = 0)
    public void ValidateLogoPresent() {
        sa = new SoftAssert();
       Homepage home = new Homepage(driver);
        String logoText = home.VerifyLogo();
        sa.assertEquals(logoText, ".in","Logo text mismatch");
        sa.assertAll();
    }
    

    @Test(priority = 01)
    public void VerifyMxPlayerLinkText() {
        sa = new SoftAssert();
       Homepage home = new Homepage(driver);
        String mxPlayerText = home.verifymxPlayer();
        sa.assertEquals(mxPlayerText, "Movies");
        sa.assertAll();
    }
    
    @Test(priority = 02)
    public void VerifyBestSellerLinkText() {
        sa = new SoftAssert();
      Homepage  home = new Homepage(driver);
        String bestSellerText = home.verifyBestsellers();
        sa.assertEquals(bestSellerText, "Most Gifted");
        sa.assertAll();
    }
    

    @Test(priority =03)
    public void _VerifyMobileLinkText() {
        sa = new SoftAssert();
      Homepage  home = new Homepage(driver);
        String mobileText = home.verifymobiles();
        sa.assertEquals(mobileText, "Mobile Accessories");
        sa.assertAll();
    }
    
        @Test(priority = 04)
	    public void VerifyElectronicLinkText() {
	        sa = new SoftAssert();
	     Homepage   home = new Homepage(driver);
	        String electronicsText = home.verifyelectronics();
	        sa.assertEquals(electronicsText, "Accessories");
	        sa.assertAll();
	    }

    
      @Test(priority=05)
    public void VerifyAmazonPayLinkText() {
        sa = new SoftAssert();
     Homepage   home = new Homepage(driver);
        String amazonPayText = home.Verifyamazonpay();
        sa.assertEquals(amazonPayText, "Flights");
        sa.assertAll();
    }
    
    
   @Test(priority = 06)
   public void TC_005_VerifyHindiLanguageDropdown() {
       sa = new SoftAssert();
       Homepage home= new Homepage(driver);
       String language = home.verifyHindiLanguageOption();
       sa.assertEquals(language, "HI");
       sa.assertAll();
       
       
   }
       @Test(priority = 07, dataProvider = "akash", dataProviderClass = Dataproviders.class)

  //  @Test(priority=05)
    public void verifySearchBoxFiledAndSerchIcon(String item,String emails,String passs) {
    //    sa = new SoftAssert();
      Homepage home = new Homepage(driver);
              home.verifysearch(item);
            
                      home.verifyCart();
        Set<String> handles = driver.getWindowHandles();
         Iterator<String> it = handles.iterator();

         String parent = it.next();
         String child = it.next();
         driver.switchTo().window(child);
         
         home.cartclick();
         home.search();
         home.verifySignIn(emails);
         home.verifypass(passs);

         
     }

    
    
/* @Test(priority =07)
   
    public void VerifyCartOption() {
       // sa = new SoftAssert();
   Homepage home = new Homepage(driver);
        home.verifyCart();
       Set<String> handles = driver.getWindowHandles();
        Iterator<String> it = handles.iterator();

        String parent = it.next();
        String child = it.next();
        driver.switchTo().window(child);
        
        home.cartclick();
        home.search();
        
       // home.verifySignIn(emails);
        
    }
//  @Test(priority = 8, dataProvider = "ajit", dataProviderClass = Dataproviders.class)

    
//	   @Test(priority = 8)
    
  	    public void VerifySignInOption(String emails) {
	      //  sa = new SoftAssert();
	    Homepage    home = new Homepage(driver);
	      home.verifySignIn(emails);
	      
	       // sa.assertEquals(SignText, "submit");
	       // sa.assertAll(); 
	      
	    }
  
  //@Test(priority = 9, dataProvider = "anil", dataProviderClass = Dataproviders.class)

  
//  @Test(priority = 8)

	    public void Verifypassword(String passs) {
     //  sa = new SoftAssert();
   Homepage    home = new Homepage(driver);
     home.verifypass(passs);
     
  }*/

    
}
