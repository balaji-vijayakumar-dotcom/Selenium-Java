package marathon.day3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CreateACC {
	public WebDriver driver;
	
	@Parameters({"url" , "username" , "password"})
	@BeforeMethod
	public void launchUrl(String url , String username , String password) {
		
		//WebDriverManager.chromedriver().setup();
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--disable-notifications ");
	    driver = new ChromeDriver(option);
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id("Login")).click();
	}
	@Parameters({"name" , "amount"})
	@Test
	public void testMethod(String name , String amount) throws InterruptedException {
		
		
		driver.findElement(By.xpath("//span[text() ='App Launcher']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@part ='button']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[text() ='Sales']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[text() ='Opportunities']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[text() = 'New']")).click();
		WebElement nametext = driver.findElement(By.xpath("(//input[@class = 'slds-input'])[7]"));
		nametext.sendKeys(name);
		String text = nametext.getText();
		System.out.println(text);
		driver.findElement(By.xpath("(//input[@class = 'slds-input'])[5]")).sendKeys(amount);
		driver.findElement(By.xpath("(//input[@class = 'slds-input'])[6]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//td[@data-value = '2024-05-02']")).click();
		driver.findElement(By.xpath("//button[@fdprocessedid = 'orkdhh']")).click();
		driver.findElement(By.xpath("(//span[text() = 'Needs Analysis'])[6]")).click();
		driver.findElement(By.xpath("//button[@name = 'SaveEdit']")).click();
		
		

	}
	@AfterMethod
	public void quiteUrl() {
		
		driver.quit();
		
	}

}
