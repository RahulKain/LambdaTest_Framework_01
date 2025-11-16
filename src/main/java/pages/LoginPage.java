package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    // Locators
    @FindBy(xpath = "//img[contains(@src, '/static/images/home/logo.png')]")
    private WebElement automationPracticeImage;

    @FindBy(xpath = "//input[@data-qa='login-email']")
    private WebElement inputEmail;

    @FindBy(xpath = "//input[@data-qa='login-password']")
    private WebElement inputPassword;

    @FindBy(xpath = "//button[normalize-space()='Login']")
    private WebElement inputLogin;

    @FindBy(xpath = "//h1[span[text()='Automation'] or contains(text(), 'Exercise')]")
    private WebElement automationExercise;

    @FindBy(xpath="//p[@style='color: red;' or text()='Your email or password is incorrect!']")
    private WebElement warning;



    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    // Actions
    public void setAutomationPracticeImage() {
      automationPracticeImage.isDisplayed();
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(inputEmail));
        inputEmail.sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(inputPassword));
        inputPassword.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.visibilityOf(inputLogin));
        inputLogin.click();
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }



    public boolean isDashboardVisible() {
        return automationExercise.isDisplayed();
    }
//
//    public String getDashboardHeading() {
//        return myAccount.getText();
//    }
    public boolean iswarningVisible() {
        return warning.isDisplayed();
    }
}