package stepDefinitions;

import hooks.CucumberHooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.LoginPage;

import java.time.Duration;

public class LoginTest {
    public LoginPage loginPage;


    public LoginTest(){
        this.loginPage = new LoginPage(CucumberHooks.driver);
    }



    @Given("the user is on the Login page")
    public void the_user_is_on_the_login_page() {

        Assert.assertTrue(CucumberHooks.driver.getCurrentUrl().endsWith("login"));
    }

    @When("the user enters a valid email and password")
    public void the_user_enters_a_valid_email_and_password() {


        loginPage.enterEmail("feloda3748@etramay.com");
        loginPage.enterPassword("rahul#321K");
    }
    @When("clicks the Login button")
    public void clicks_the_login_button() {
        loginPage.clickLogin();
    }

    @Then("the user should be redirected to the {string} dashboard")
    public void the_user_should_be_redirected_to_the_dashboard(String string) {
        System.out.println(string);
    }
    @When("the user enters a valid email and an invalid password")
    public void the_user_enters_a_valid_email_and_an_invalid_password() {
        loginPage.enterEmail("feloda3778@etramay.com");
        loginPage.enterPassword("rahul#321");
    }

    @Then("an error message {string} should be displayed")
    public void an_error_message_should_be_displayed(String string) {
        loginPage.iswarningVisible();
    }
}





