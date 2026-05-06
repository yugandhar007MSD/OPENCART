package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class LoginTest extends BaseTest {

    @Test(groups="Sanity")
    public void verify_login() {
        logger.info("**** Starting LoginTest ****");

        try {
            // HomePage
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            logger.info("Clicked on My Account link");
            hp.clickLogin();
            logger.info("Clicked on Login link");

            // LoginPage
            LoginPage lp = new LoginPage(driver);
            logger.info("Entering valid email and password from config file");
            lp.setEmail(p.getProperty("email")); // Fetching from config.properties
            lp.setPassword(p.getProperty("password"));
            lp.clickLogin();
            logger.info("Clicked Login button");

            // MyAccountPage
            MyAccountPage macc = new MyAccountPage(driver);
            boolean targetPage = macc.isMyAccountPageExists();

            logger.info("Validating My Account page existence");
            Assert.assertTrue(targetPage, "Login failed: My Account page not displayed");
            
        } catch (Exception e) {
            logger.error("Test failed due to an exception: " + e.getMessage());
            Assert.fail();
        }

        logger.info("**** Finished LoginTest ****");
    }
}