package marathon.day2;

import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class TestingTata {

	public static void captureScreenshot() throws AWTException, IOException {

		Robot robot = new Robot();
		Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
		Rectangle rec = new Rectangle(d);
		BufferedImage source = robot.createScreenCapture(rec);
		File destination = new File("./screenshot/image" + System.currentTimeMillis() + ".png");
		ImageIO.write(source, "png", destination);

	}

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();

		driver.get("https://www.tatacliq.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();

		driver.findElement(By.id("wzrk-cancel")).click();

		WebElement brand = driver.findElement(By.xpath("(//div[@class='DesktopHeader__categoryAndBrand'])[2]"));
		Actions act = new Actions(driver);
		act.moveToElement(brand).perform();

		WebElement watches = driver.findElement(By.xpath("//div[text()='Watches & Accessories']"));
		Actions act1 = new Actions(driver);
		act1.moveToElement(watches).perform();

		WebElement firstfunction = driver.findElement(By.xpath("//div[text()='Casio']"));
		Actions act2 = new Actions(driver);
		act2.moveToElement(firstfunction).click().perform();

		WebElement sort = driver.findElement(By.xpath("//select[@class='SelectBoxDesktop__hideSelect']"));
		Select drop = new Select(sort);
		drop.selectByVisibleText("New Arrivals");

		WebElement menclick = driver.findElement(By.xpath("(//div[text()='Men'])[1]"));
		menclick.click();

		Thread.sleep(3000);
		List<WebElement> price = driver.findElements(By.xpath("//div[@class='ProductDescription__priceHolder']/h3"));
		for (int i = 0; i < price.size(); i++) {

			String text = price.get(i).getText();
			System.out.println(text);

		}
		
		Thread.sleep(2000);
		WebElement findElement = driver.findElement(By.xpath("//div[text()='Department']"));
		WebElement clk = driver.findElement(By.xpath("(//div[@class='ProductDescription__content'])[2]"));
		driver.executeScript("arguments[0].click();", clk);

	}

}
