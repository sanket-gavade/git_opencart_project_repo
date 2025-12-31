package testBase;
 
import java.io.File;

import java.io.FileInputStream;

import java.io.IOException;

import java.text.SimpleDateFormat;

import java.time.Duration;

import java.util.Date;

import java.util.Properties;
 
import org.apache.commons.lang3.RandomStringUtils;

import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;

import org.openqa.selenium.TakesScreenshot;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.edge.EdgeDriver;

import org.openqa.selenium.firefox.FirefoxDriver;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
 
public class BaseClass {

    public static WebDriver driver;

    public Logger logger;

    public Properties props;
 
    @BeforeMethod(groups={"Sanity","Regression","Master"})

    @Parameters({"os","browser"})

	public void setup(String os, String br) throws IOException

	{

    	logger=LogManager.getLogger(this.getClass());


    	FileInputStream fis=new FileInputStream("C:\\Users\\Lenovo\\eclipse-workspace\\JenkinsOpenCart\\src\\test\\resources\\config.properties");

    	props=new Properties();

    	props.load(fis);

    	if(br.equalsIgnoreCase("chrome"))

    	{

    		driver=new ChromeDriver();

    	}

    	else if(br.equalsIgnoreCase("firefox"))

    	{

    		driver=new FirefoxDriver();

    	}

    	else if(br.equalsIgnoreCase("edge"))

    	{

    		driver=new EdgeDriver();

    	}

    	else

    	{

    		System.out.println("Invalid Browser");

    	}

		driver.manage().deleteAllCookies();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(props.getProperty("appURL"));    // Reading properties files

		driver.manage().window().maximize();

	}

	@AfterMethod(groups={"Sanity","Regression","Master"})

	public void tearDown()

	{

		driver.quit();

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

		String generatedString=RandomStringUtils.randomAlphabetic(4);

		String generatedNumber=RandomStringUtils.randomNumeric(4);

		return (generatedString+"@"+generatedNumber);

	}
 
	public String captureScreen(String tname) throws IOException 

	{

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

		TakesScreenshot takesScreenshot =(TakesScreenshot) driver;

		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+ tname + "_" + timeStamp + ".png";

		File targetFile = new File(targetFilePath);

		sourceFile.renameTo(targetFile);

		return targetFilePath;

	}
}

 
