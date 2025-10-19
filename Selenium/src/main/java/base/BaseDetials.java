package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseDetials {
	
	public static WebDriver launchBrowser(String browserName) {
		WebDriver driver = null;
		
		switch (browserName) {
		
		case "chrome":
			ChromeOptions options = new ChromeOptions();
//			options.addArguments("-headless");
//			options.addArguments("--start-maximized");
			options.addArguments("--incognito");
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			break;
			
		case "edge":
			ChromeOptions options1 = new ChromeOptions();
//			options.addArguments("-headless");
//			options.addArguments("--start-maximized");
			options1.addArguments("--incognito");
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			driver.manage().window().maximize();
			break;
			
		case "firefox":
			ChromeOptions options2 = new ChromeOptions();
//			options.addArguments("-headless");
//			options.addArguments("--start-maximized");
			options2.addArguments("--incognito");
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
			break;
			
			default:
				
				break;
		}
		return driver;
		
	}

}
