package SignupPageTest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SignupPage;

@Listeners(utilities.TestListsners.class)
public class VerifySignupSuccess extends BaseTest {

	SignupPage signup;

	@Test
	public void verifySignupSuccessAfterEnterAllField() {

		signup = new SignupPage(page);

		signup.clickGotoexampleSignupbtn();

	}

}
