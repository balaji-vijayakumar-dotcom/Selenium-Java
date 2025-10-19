package week2.Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingSelectMethod {

	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://en-gb.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.findElement(By.xpath("(//a[@role='button'])[2]")).click();
		driver.findElement(By.name("firstname")).sendKeys("Laxminarayana");
		driver.findElement(By.name("lastname")).sendKeys("Vijayakumar");
		driver.findElement(By.name("reg_email__")).sendKeys("laxmanvece@gmail.com");
		driver.findElement(By.name("reg_passwd__")).sendKeys("balaji3krish");
		
		WebElement birthday = driver.findElement(By.id("day"));
		Select day = new Select(birthday);
		day.selectByValue("21");
		birthday.click();
		
		WebElement birthmonth = driver.findElement(By.id("month"));
		Select month = new Select(birthmonth);
		month.selectByVisibleText("Sep");
		birthmonth.click();
		
		WebElement birthyear = driver.findElement(By.id("year"));
		Select year = new Select(birthyear);
		year.selectByValue("1996");
		birthyear.click();
		
		driver.findElement(By.xpath("(//label[@class='_58mt'])[2]")).click();

	}

}
