package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginSteps {

    @Given("user launches the Chromebrowser")
    public void user_launches_the_chrome_browser() {
        System.out.println("Chrome browser launched");
       
    }

    @When("user enters login details")
    public void user_enters_login_details() {
        System.out.println("User enters login details");
    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        System.out.println("User logged in successfully");
    }
}
