package marathon.day2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Testindweb {
	public static void main(String[] args) {
		
		 ChromeOptions option = new ChromeOptions();
	        option.addArguments("--disable-notifications");

	        ChromeDriver driver = new ChromeDriver(option);
	        driver.get("https://dev200784.service-now.com/");
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	        driver.findElement(By.id("user_name")).sendKeys("admin");
	        driver.findElement(By.id("user_password")).sendKeys("k6C8-ajUWqY%");
	        driver.findElement(By.id("sysverb_login")).click();
	        
//	        Shadow
//	        
//	        dom.setImplicitWait(30);
//	        dom.findElementByXPath("//div[text()='All']").click();
	}

}
