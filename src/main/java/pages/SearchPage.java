package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchPage extends BasePage {

    @FindBy(xpath = "//input[@name='search' and @placeholder='Search For Products']")
    private WebElement searchBox;
    @FindBy(xpath = "//button[@type='submit' and text()='Search']")
    private WebElement searchButton;
    @FindBy(xpath = "//span[@class='price-new' and text()='$602.00']")
    private WebElement priceNew;

    public SearchPage(WebDriver driver) {
        super(driver);

    }

    public void enterSearchTerm(String searchTerm) {
        searchBox.sendKeys(searchTerm);
    }

    public void clickSearchButton() {
        searchButton.click();
    }
    public boolean isProductVisible(String productName) {
        return priceNew.isDisplayed();
    }
}
