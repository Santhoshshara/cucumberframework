package com.Step_Definition;

import java.io.IOException;
import com.Base_Class.Base_Class;
import com.Pom_Class.Pom_Class;

import Helper_Package.File_reader;
import io.cucumber.java.en.*;

public class Step_Definition extends Base_Class {

	Pom_Class pom = new Pom_Class(driver);

	@Given("User launches the application")
	public void user_launches_the_application() throws IOException {

		String base_url = File_reader.getInstance().getInstanceAR().Base_url();
		driver.get(base_url);
	}

	@When("User navigates to the Login page")
	public void user_navigates_to_the_login_page() {
		click(pom.getclickloginLink());
	}

	@When("User enters valid email address {string} in the Email field")
	public void user_enters_valid_email_address_in_the_email_field(String string) {
		sendKey(pom.getemailBox(), string);
	}

	@When("User enters valid password {string} in the Password field")
	public void user_enters_valid_password_in_the_password_field(String string) {
		sendKey(pom.getpasswordBox(), string);
	}

	@When("User clicks on the Login button")
	public void user_clicks_on_the_login_button() {
		click(pom.getclickLoginButton());
	}

	@Then("User should be logged in successfully and redirected to the Home page")
	public void user_should_be_logged_in_successfully_and_redirected_to_the_home_page() {
		isDisplayed(pom.getenterHomePage());
	}

	@Given("the user is on the search page")
	public void the_user_is_on_the_search_page() {
		isDisplayed(pom.getHomePageText());
	}

	@When("the user enters {string} in the search box")
	public void the_user_enters_in_the_search_box(String string) {
		sendKey(pom.getsearchBox(), string);
	}

	@When("the user clicks the search button")
	public void the_user_clicks_the_search_button() {
		click(pom.getsearchButton());
	}

	@Then("relevant search results for {string} should be displayed")
	public void relevant_search_results_for_should_be_displayed(String string) {
		isDisplayed(pom.getsearchResult());
	}

}
