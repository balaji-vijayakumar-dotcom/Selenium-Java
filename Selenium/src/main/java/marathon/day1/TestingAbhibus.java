package marathon.day1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestingAbhibus {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.abhibus.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		Thread.sleep(3000);
		WebElement fromtextbox = driver.findElement(By.xpath("//input[@placeholder='From Station']"));
		fromtextbox.sendKeys("chennai");
		WebElement clickchennai = driver.findElement(By.xpath("//li[@data-id='6 Chennai (Tamil Nadu)']"));
		clickchennai.click();
		
		WebElement totextbox = driver.findElement(By.xpath("//input[@placeholder='To Station']"));
		totextbox.sendKeys("bangalure");
		WebElement clickbangalore = driver.findElement(By.xpath("//li[@data-id='7 Bangalore (Karnataka)']"));
		clickbangalore.click();
		
		driver.findElement(By.xpath("(//button[@class='btn active text tertiary md active button'])[2]")).click();
		
		WebElement firstbus = driver.findElement(By.xpath("(//h5[@class='title'])[1]"));
		String text = firstbus.getText();
		System.out.println("First Bus Name : "+text);
		
		driver.findElement(By.xpath("(//a[@class='btn  outlined tertiary sm inactive button'])[4]")).click();
		
		WebElement seatcount = driver.findElement(By.xpath("(//div[@class='text-grey'])[1]"));
		String text2 = seatcount.getText();
		System.out.println("Seat : "+text2);
		
		driver.findElement(By.xpath("(//button[@class='btn bus-info-btn filled primary sm inactive button'])[1]")).click();
		
		WebElement selectseat = 
				driver.findElement(By.xpath("(//button[@class='seat sleeper']/*[name()='svg']//*[local-name()='rect' and @height='29' and @fill='white'])[7]"));
		selectseat.click();
		
		WebElement boadingclickbox = driver.findElement(By.xpath("(//input[@class='primary  '])[2]"));
		boadingclickbox.click();
		WebElement dropingclickbox = driver.findElement(By.xpath("(//input[@class='primary  '])[2]"));
		dropingclickbox.click();
		
		WebElement seatnumber = driver.findElement(By.xpath("(//div[@class='row selectedSeatDetails']/child::span)[1]"));
		String seatno = seatnumber.getText();
		WebElement ticketprice = driver.findElement(By.xpath("(//div[@class='row selectedSeatDetails']/child::span)[2]"));
		String price = ticketprice.getText();
		System.out.println(seatno+" "+price);
		
		String title = driver.getTitle();
		System.out.println(title);
		
		//Thread.sleep(4000);
		//driver.close();
	}

}
