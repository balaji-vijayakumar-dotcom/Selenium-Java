package week2.Assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingClickbox {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://leafground.com/checkbox.xhtml");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebElement basiccheckbox = driver.findElement(By.id("j_idt87:j_idt89"));
		basiccheckbox.click();
		
		WebElement notificationclickbox = driver.findElement(By.id("j_idt87:j_idt91"));
		notificationclickbox.click();
		boolean displayed = notificationclickbox.isDisplayed();
		System.out.println(displayed);
		WebElement notifymsg = driver.findElement(By.xpath("//div[@class='ui-growl-message']"));
		String text = notifymsg.getText();
		System.out.println(text);
		
		WebElement selectjava = driver.findElement(By.xpath("(//div[@class='ui-chkbox ui-widget'])[1]"));
		selectjava.click();
		WebElement selectpython = driver.findElement(By.xpath("(//div[@class='ui-chkbox ui-widget'])[2]"));
		selectpython.click();
		
		WebElement tristateclickbox = driver.findElement(By.id("j_idt87:ajaxTriState"));
		Thread.sleep(3000);
		tristateclickbox.click();
		boolean displayed2 = tristateclickbox.isDisplayed();
		System.out.println(displayed2);
		Thread.sleep(3000);
		tristateclickbox.click();
		boolean displayed3 = tristateclickbox.isDisplayed();
		System.out.println(displayed3);
		Thread.sleep(3000);
		tristateclickbox.click();
		boolean displayed4 = tristateclickbox.isDisplayed();
		System.out.println(displayed4);
		Thread.sleep(3000);
		
		WebElement taggle = driver.findElement(By.id("j_idt87:j_idt100"));
		taggle.click();
		boolean displayed5 = taggle.isDisplayed();
		System.out.println(displayed5);
		
		WebElement desable = driver.findElement(By.id("j_idt87:j_idt102"));
		desable.isEnabled();
		
		driver.findElement(By.xpath("//ul[@data-label='Cities']")).click();
		WebElement entercity = driver.findElement(By.xpath("(//input[@type='text'])[3]"));
		entercity.sendKeys("paris");
		driver.findElement(By.xpath("(//div[@class='ui-chkbox ui-widget'])[10]")).click();

	}

}
