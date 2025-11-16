package stepDefinitions;

import hooks.CucumberHooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.SearchPage;
import utils.ConfigReader;
import utils.DriverManager;

public class SearchSteps {


    public SearchPage searchPage;

    public SearchSteps(){
        this.searchPage = new SearchPage(CucumberHooks.driver);

    }

    @When("the user enters {string} in the search box")
    public void the_user_enters_in_the_search_box(String term) {
        searchPage.enterSearchTerm("MacBook Pro");
    }

    @When("clicks the Search button")
    public void clicks_the_search_button() {
        searchPage.clickSearchButton();
    }

    @Then("the product {string} should be visible in the search results")
    public void the_product_should_be_visible_in_the_search_results(String productName) {
        Assert.assertTrue(searchPage.isProductVisible(productName),
                "❌ Product '" + productName + "' not found in search results.");
        DriverManager.quitDriver();
    }
}