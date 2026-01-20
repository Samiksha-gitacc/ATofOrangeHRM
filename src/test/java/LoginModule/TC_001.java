package LoginModule;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;
import com.crm.OrangeHRMPom.HomePagePom;


public class TC_001 extends HomePageBase {
	 @Test
	    public void verifyLogin() {
	        HomePagePom home = new HomePagePom(driver);
	        Assert.assertTrue(home.isProfileIconDisplayed(), "Login Failed");
	    }
}






