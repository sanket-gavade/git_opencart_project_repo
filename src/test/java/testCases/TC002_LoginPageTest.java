package testCases;
 
import org.testng.Assert;
 
import pageObjects.HomePage;

import pageObjects.LoginPage;

import pageObjects.MyAccountPage;

import testBase.BaseClass;

import org.testng.annotations.*;
 
public class TC002_LoginPageTest extends BaseClass {

	@Test(groups={"Sanity","Master"})

	public void verfiy_Login()

	{

		logger.info("***** Staring TC002_LoginTest ******");

		try

		{

		// Home Page

		HomePage hp=new HomePage(driver);

		hp.clickMyAccount();

		hp.clickLogin();
       // Thread.sleep(3000);
		// Login Page

		LoginPage lp=new LoginPage(driver);

		lp.setEmail(props.getProperty("email"));

		lp.setPassword(props.getProperty("password"));
		//Thread.sleep(3000);

		lp.clickLogin();

		// My Account Page

		MyAccountPage macc=new MyAccountPage(driver);

		boolean targetPage=macc.isMyAccountPageExist();

		Assert.assertTrue(targetPage);

		}

		catch(Exception e)

		{

			Assert.fail();

		}

		logger.info("***** Staring TC002_LoginTest ******");

	}

 
}

 
