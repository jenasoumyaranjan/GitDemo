package SeleniumFrameworkDesign.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.selenium.example.SeleniumFrameworkDesign.pageobject.LandingPage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	public WebDriver  driver;
	public LandingPage  landingpage;
	
	public WebDriver initializeDriver() throws IOException
	{
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main/java//SeleniumFrameworkDesign//resources//GlobalData.properties");
		prop.load(fis);
		String browserName =System.getProperty("browser")!=null ? System.getProperty("browser") :prop.getProperty("browser");
		
		
		if(browserName.equalsIgnoreCase("chrome"))
		{
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		

		}
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			System.setProperty("Webdriver.gecko.driver", "firefox.exe");
			driver = new FirefoxDriver();
	
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			System.setProperty("Webdriver.edge.driver", "edge.exe");
			driver = new EdgeDriver();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
		
	}
	public List<HashMap<String, String>> getjsonDataToMap(String filepath) throws IOException
	{
		//read json to string
		String JsonContent =  FileUtils.readFileToString(new File(filepath),
				StandardCharsets.UTF_8);
		//String to HashMap
		ObjectMapper Mapper = new ObjectMapper();
		List<HashMap<String,String>>data = Mapper.readValue(JsonContent, new TypeReference<List<HashMap<String,String>>>()
		{
		});
		return data;
		
				
	}
	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver; 
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File("/home/soumyaranjan/Pictures/Projectsnaps/"+testCaseName+".png");
		FileUtils.copyFile(source, file);
		return "/home/soumyaranjan/Pictures/Projectsnaps/"+testCaseName+".png";
		
	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException
	{
		driver = initializeDriver();
		 landingpage = new LandingPage(driver);
		landingpage.Goto();
		return landingpage;
		
	}
	
	
	@AfterMethod(alwaysRun = true)
	public void tearDown()
	{
		driver.close();
	}
	

}
