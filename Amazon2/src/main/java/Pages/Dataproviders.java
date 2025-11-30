package Pages;

import org.testng.annotations.DataProvider;
import org.testng.internal.IObject;

public class Dataproviders {

    @DataProvider(name = "akash")
    Object[][] logindata (){
		Object[][] data= {

            {"shoes","8279556060","akashkumar234@"},
            {"watch","8279556060","akashkumar234@"},
            {"books","8279556060","akashkumar234@"},
        };
        
        return data;
    }

   /* @DataProvider(name = "ajit")
    public Object[][] sign() {
        return new Object[][] {
            {"8279556060"},
            {"8279556060"},
            {"8279556060"},
        };
    }
    
    @DataProvider(name = "ajit")
    public Object[][] pass() {
        return new Object[][] {
            {"akashkumar234@"},
            {"akashkumar234@"},
            {"akashkumar234@"},
        };
    }*/



}