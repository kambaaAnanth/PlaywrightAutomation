package SignupPageTest;



import org.testng.annotations.Test;

import com.microsoft.playwright.Page;

import base.BaseTest;
import pages.SignupPage;

public class VerifySignupSuccess extends BaseTest {
	
	
	
	
	SignupPage signup;
	

	@Test
	public void verifySignupSuccessAfterEnterAllField() {
		
		signup=new SignupPage(page);
		
		signup.clickGotoexampleSignupbtn();
		
	}

}
