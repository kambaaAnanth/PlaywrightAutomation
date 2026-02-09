package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.GetByRoleOptions;
import com.microsoft.playwright.options.AriaRole;

public class SignupPage {

	private Page page;

	private Locator gotoExampleButton;
	private Locator firstName;
	private Locator lastName;
	private Locator email;
	private Locator password;
	private Locator createAccountbtn;

	public SignupPage(Page page) {

		this.page = page;

		this.gotoExampleButton = page.getByRole(AriaRole.BUTTON, new GetByRoleOptions().setName("Go to example sign up"));
		this.firstName = page.getByLabel("First Name");
		this.lastName = page.getByLabel("Last Name");
		this.email = page.getByLabel("Email");
		this.password = page.getByLabel("Password");
		this.createAccountbtn=page.getByText("Create account");
	}

	public void clickGotoexampleSignupbtn() {

		gotoExampleButton.click();
	}
	
	public void enterFirstName(String fname) {
		
		firstName.fill(fname);
	}

    public void enterLastName(String lname) {
		
		lastName.fill(lname);
	}
    
    public void enterEmail(String emailAddress) {
		
		email.fill(emailAddress);
	}
    
   public void enterPassword(String pword) {
		
		password.fill(pword);
	}
   
   public void clickCreateAccountbtn() {
	   
	   createAccountbtn.click();
   }
    
    
}
