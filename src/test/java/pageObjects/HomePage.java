package pageObjects;
 
import org.apache.commons.lang3.RandomStringUtils;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
 
public class HomePage extends BasePage{
 
	public HomePage(WebDriver driver) 

	{

		super(driver);

	}


	@FindBy(xpath="//a[@title='My Account']")

	WebElement lnkMyAccount;

	@FindBy(xpath="//a[text()='Register']")

	WebElement lnkRegister;

	@FindBy(xpath="//a[text()='Login']")

	WebElement lnkLogin;


	// Action Methods

	public void clickMyAccount()

	{

		lnkMyAccount.click();

	}

	public void clickMyRegister()

	{

		lnkRegister.click();

	}

	public void clickLogin()

	{

		lnkLogin.click();

	}

	public String randomString()

	{

		String generatedString= RandomStringUtils.randomAlphabetic(5);

		return generatedString;

	}


	public String randomNumber()

	{

		String generatedNumber=RandomStringUtils.randomNumeric(10);

		return generatedNumber;

	}

	public String randomAlphaNumeric()

	{

		String generatedString=RandomStringUtils.randomAlphabetic(5);

		String generatedNumber=RandomStringUtils.randomNumeric(10);

		return (generatedString+"@"+generatedNumber);

	}
 
}

 
