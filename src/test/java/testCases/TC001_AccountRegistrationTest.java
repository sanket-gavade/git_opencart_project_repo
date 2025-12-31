package testCases;
 
import org.testng.Assert;
import org.testng.annotations.Test;
 
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;
 
public class TC001_AccountRegistrationTest extends BaseClass{
	@Test(groups={"Regression","Master"})
	public void verify_Account_Registration()
	{
		logger.info("***** Starting TC001_AccountRegistrationTest *****");
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("***** Clicked on My Account Link *****");
		hp.clickMyRegister();
		logger.info("***** Clicked on My Register Link *****");
		logger.info("***** Providing Customer Details *****");
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTelephone(randomNumber());

		String password=randomAlphaNumeric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		regpage.setPrivacy();
		regpage.clickContinueButton();
		logger.info("***** Validating Expected Message *****");
		String confmsg=regpage.getConfirmMsg();
		Assert.assertEquals(confmsg,"Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			logger.error("Test Failed...");
			logger.debug("Debug logs...");
			Assert.fail();
		}
		logger.info("***** Finsihed TC001_AccountRegistrationTest *****");
	}
}
