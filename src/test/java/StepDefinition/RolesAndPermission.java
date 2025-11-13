package StepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.RolesAndPermission_pom;

public class RolesAndPermission extends RolesAndPermission_pom{

	@Then("click the RP button on the left panel")
	public void click_the_rp_button_on_the_left_panel() {
		btnRP();
	}
	@When("get the title of the page")
	public void get_the_title_of_the_page() {
		RPTitle();
		allroles();
		
	}
	@When("click the add new role button and check the Navigation")
	public void click_the_add_new_role_button_and_check_the_navigation() {
		btnAddNewRole();
		roleNameField();
		checkboxATP();
		
		
	}
	@Then("get the current page Title and URL for the RP module")
	public void get_the_current_page_title_and_url_for_the_rp_module() {
		submitNewRole();
		successOkBtn();
	}




}
