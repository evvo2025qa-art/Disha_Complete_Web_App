package StepDefinition;



import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.Datajob_pom;

public class Data_job extends Datajob_pom{


	@Then("click the DataJob button and Navigate to the DataJob Module")
	public void click_the_data_job_button_and_navigate_to_the_data_job_module() {
		btnclick();
	}
	@When("get the details of the page with Current URL and current page Title")
	public void get_the_details_of_the_page_with_current_url_and_current_page_title() {
		djHeaders();
		
	}
	@Then("capture all the data job details")
	public void capture_all_the_data_job_details() {
		datajob();
	}




}
