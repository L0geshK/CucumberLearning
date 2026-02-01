package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class AmazonOrderSteps {

    // ---------- Background Steps ----------

    @Given("User login with existing user login")
    public void user_login_with_existing_user_login() {
        System.out.println("User logged in with existing credentials");
    }

    @Given("user ina Amazon login page")
    public void user_ina_amazon_login_page() {
        System.out.println("User is on Amazon login page");
    }

    @When("user enter the username")
    public void user_enter_the_username() {
        System.out.println("Username entered");
    }

    @When("user enter the password")
    public void user_enter_the_password() {
        System.out.println("Password entered");
    }

    @When("user enter click the submit button")
    public void user_enter_click_the_submit_button() {
        System.out.println("Submit button clicked");
    }

    @Then("user navigate to Oder page")
    public void user_navigate_to_oder_page() {
        System.out.println("User navigated to Order page");
    }

    // ---------- Scenario: Previous Order ----------

    @When("user click on previous order link")
    public void user_click_on_previous_order_link() {
        System.out.println("Clicked on previous order link");
    }

    @Then("user click on pervious order page")
    public void user_click_on_pervious_order_page() {
        System.out.println("Previous order page displayed");
    }

    // ---------- Scenario: Open Order ----------

    @When("user click on open oder link")
    public void user_click_on_open_oder_link() {
        System.out.println("Clicked on open order link");
    }

    @Then("user click on open oder page")
    public void user_click_on_open_oder_page() {
        System.out.println("Open order page displayed");
    }

    // ---------- Scenario: Cancel Order ----------

    @When("user click on cancel order link")
    public void user_click_on_cancel_order_link() {
        System.out.println("Clicked on cancel order link");
    }

    @Then("user click on cancel order page")
    public void user_click_on_cancel_order_page() {
        System.out.println("Cancel order page displayed");
    }
}
