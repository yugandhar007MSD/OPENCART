package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class AccountRegistrationTest extends BaseTest {
	@Test
	public void registration() throws InterruptedException {
		HomePage hp = new HomePage(driver);
		logger.info("Test Start");
		hp.clickMyAccount();
		hp.clickRegister();
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);

		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString() + "@gmail.com"); // randomly generated the email
		regpage.setTelephone(randomNumber());

		String password = randomAlphaNumeric();

		regpage.setPassword(password);
		regpage.setConfirmPassword(password);

		regpage.setPrivacyPolicy();
		regpage.clickContinue();

		String confmsg = regpage.getConfirmationMsg();

		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		logger.info("Test End");
		
	}
}
