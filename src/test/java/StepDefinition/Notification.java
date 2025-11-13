package StepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.Notification_pom;

public class Notification extends Notification_pom{

	@Then("check the page is navigated to Notifications")
	public void check_the_page_is_navigated_to_notifications() throws InterruptedException {
		notifications();
	}
	@When("Click the Notification btn on Menu bar")
	public void click_the_notification_btn_on_menu_bar() {
		Headers();
	}

	
	@When("get the title for Notification module")
	public void get_the_title_for_notification_module() {
		NotificationTitle();
	}
	@Then("get the url for Notification module")
	public void get_the_url_for_notification_module() throws InterruptedException {
		NotificationURL();
		
	}






}
