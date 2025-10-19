package marathon.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TestingAmazon {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebElement searchbox = driver.findElement(By.id("twotabsearchtextbox"));
		searchbox.sendKeys("Bags for b");
		driver.findElement(By.xpath("//div[@aria-label='bags for boys']")).click();
		
		WebElement totalresult = driver.findElement(By.xpath("(//div[@class='a-section a-spacing-small a-spacing-top-small']/span)[1]"));
		String text = totalresult.getText();
		WebElement searchproduct = driver.findElement(By.xpath("(//div[@class='a-section a-spacing-small a-spacing-top-small']/span)[3]"));
		String text1 = searchproduct.getText();
		System.out.println(text+" "+text1);
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//i[@class='a-icon a-icon-checkbox'])[3]")).click();
		
		WebElement selectnewarr = driver.findElement(By.xpath("//span[@class='a-dropdown-prompt']"));
		selectnewarr.click();
		Thread.sleep(1000);
		WebElement selectnew = driver.findElement(By.xpath("//li[@aria-labelledby='s-result-sort-select_4']"));
		selectnew.click();
		
		
		WebElement prodecttitle = driver.findElement(By.xpath("(//div[@data-cy='title-recipe'])[1]"));
		String text3 = prodecttitle.getText();
		System.out.println(text3);
		WebElement pricedetial = driver.findElement(By.xpath("(//div[@data-cy='price-recipe'])[1]"));
		String text2 = pricedetial.getText();
		System.out.println(text2);
		
		String title = driver.getTitle();
		System.out.println(title);
		//driver.close();
	}

}
