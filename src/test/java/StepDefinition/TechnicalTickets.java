package StepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.TechnicalTickets_pom;

public class TechnicalTickets extends TechnicalTickets_pom {

	@Then("click the TC button on Left Panel")
	public void click_the_tc_button_on_left_panel() {
		btnTC();
	}
	@When("capture the current TC Page Headers")
	public void capture_the_current_tc_page_headers() {
		header();
	}
	@Then("Capture the Current title and URL for the TC page")
	public void capture_the_current_title_and_url_for_the_tc_page() {
		detailedTicketView();
	}




}
