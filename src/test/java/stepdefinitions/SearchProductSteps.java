package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class SearchProductSteps {

    @Given("i need find the book")
    public void i_need_find_the_book() {
        System.out.println("User wants to find a book");
    }

    @When("i search book for {string} book")
    public void i_search_book_for_book(String bookName) {
        System.out.println("User searches for book: " + bookName);
    }

    @Then("book name should be displayed")
    public void book_name_should_be_displayed() {
        System.out.println("Book name is displayed successfully");
    }
}
