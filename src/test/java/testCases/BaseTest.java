package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;//Log4j
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public static WebDriver driver;
	public Logger logger;
	public Properties p;

	@Parameters({"os","browser"})
	@BeforeClass(groups= {"Sanity","Regression"})
	public void setup(String os, String brow) throws IOException {
		FileReader file = new FileReader(".//src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
	    logger=	LogManager.getLogger(this.getClass());
		WebDriverManager.chromedriver().setup();
		
		switch(brow.toLowerCase()) {
		case "chrome" : driver = new ChromeDriver();
		break;
		
		case "edge" : driver = new EdgeDriver();
		break;
		
		case "firefox" : driver = new FirefoxDriver();
		break;
		
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(p.getProperty("URL"));
		driver.manage().window().maximize();
	}
	@AfterClass(groups= {"Sanity","Regression"})
	public void tearDown() {
	        driver.quit();
	    
	}

	public String randomString() {
		String generatedAlphabets = RandomStringUtils.randomAlphabetic(6);
		return generatedAlphabets;	
	}
	public String randomNumber() {
		String generatedNumber = RandomStringUtils.randomNumeric(5);
		return generatedNumber;	
	}
	public String randomAlphaNumeric() {
		String generatedAlphabets = RandomStringUtils.randomAlphabetic(3);	
		String generatedNumber = RandomStringUtils.randomNumeric(4);
		return(generatedAlphabets + generatedNumber);
	}
	public String captureScreen(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File source = takesScreenshot.getScreenshotAs(OutputType.FILE);
        String destination = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";

        try {
            FileUtils.copyFile(source, new File(destination));
        } catch (Exception e) {
            e.getMessage();
        }
        return destination;
    }
}
	
