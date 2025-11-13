package StepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.ATP_pom;

public class ATP extends ATP_pom{

	@Then("click the ATP button from the left panel")
	public void click_the_atp_button_from_the_left_panel() {
		btnATP();
	}
	@When("get the Header from the ATP module")
	public void get_the_header_from_the_atp_module() {
		ATPheaders();
		allHeader();
	}
	@Then("get the current title and header on the ATP module")
	public void get_the_current_title_and_header_on_the_atp_module() {
		atpHistory1();
		
	}




}
