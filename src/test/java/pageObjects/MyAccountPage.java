package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

    // Constructor
    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    @FindBy(xpath = "//h2[text()='My Account']") // My Account Header
    WebElement msgHeading;

    @FindBy(xpath = "//div[@class='list-group']//a[text()='Logout']") // Logout link in the sidebar
    WebElement lnkLogout;

    // Action Methods
    
    /**
     * This method checks if the "My Account" header is displayed.
     * It uses a try-catch block to return false if the element isn't found, 
     * which prevents the test from crashing during negative testing.
     */
    public boolean isMyAccountPageExists() {
        try {
            return (msgHeading.isDisplayed());
        } catch (Exception e) {
            return (false);
        }
    }

    public void clickLogout() {
        lnkLogout.click();
    }
}