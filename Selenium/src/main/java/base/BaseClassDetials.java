package base;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClassDetials {
	
	public static WebDriver driver;
	Properties p;

	@BeforeTest
	public void setup() throws IOException {

		if (driver == null) {
			File f = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\configfolder\\config.properties");
			FileReader fr = new FileReader(f);
			p = new Properties();
			p.load(fr);
		}
		if (p.getProperty("browser").equalsIgnoreCase("chrome")) {

			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();

		} else if (p.getProperty("browser").equalsIgnoreCase("edge")) {

			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();

		} else if (p.getProperty("browser").equalsIgnoreCase("firefox")) {

			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			
		}else {
			
			System.out.println("Provide Valid Browser");
		}
		driver.get(p.getProperty("testUrl"));
		driver.manage().window().maximize();

	}

	@AfterTest
	public void tearDowm() {

		driver.quit();

	}

}
