package StepDefinition;

import java.io.FileNotFoundException; 
import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.Login_Page;


public class Login extends Login_Page{
//Login_Page page = new Login_Page();
	
	@Given("navigate to the valid url")
	public void navigate_to_the_valid_url() throws FileNotFoundException, IOException {
	setup("url");
	}
	@When("enter valid email and password")
	public void enter_valid_email_and_password() {
	login_cred("nandhakumar@evvotechnology.com", "Evvo@1234");
	}
	@When("click the login button")
	public void click_the_login_button() {
	clickBtn();
	}
	@Then("check the page is navigated to dashboard")
	public void check_the_page_is_navigated_to_dashboard() {
//		String navDashboard = NavDashboard();
//		System.out.println(navDashboard);
		WidgetCount();
	}

	@Then("get the detailed ATP")
	public void get_the_detailed_atp() throws InterruptedException {
		detaiedATP();
	}






}
