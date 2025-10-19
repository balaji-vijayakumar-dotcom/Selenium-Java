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
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Demo {
	public static void captureScreenshot() throws AWTException, IOException{
		
		Robot robot = new Robot();
		Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
		Rectangle rec = new Rectangle(d);
		BufferedImage source = robot.createScreenCapture(rec);
		File destination = new File("./screenshot/image"+ System.currentTimeMillis()+ ".png");
		ImageIO.write(source, "png", destination);
			
		
		}
	
public static void main(String[] args) throws InterruptedException, AWTException, IOException {
	
	
//	ChromeOptions options = new ChromeOptions();
//	options.addArguments("--disable-notifications");
	// Launch the browser
	ChromeDriver driver = new ChromeDriver();
	// Maximize the window
	driver.manage().window().maximize();
	// Add wait
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	// Load the url
	driver.get("https://www.tatacliq.com/");
	driver.findElement(By.id("wzrk-cancel")).click();
	WebElement brand = driver.findElement(By.xpath("//div[text()='Brands']"));
	// MouseHover on Brands
	Actions builder = new Actions(driver);
	builder.moveToElement(brand).perform();
	// click Watches & Accessories
	WebElement watch = driver.findElement(By.xpath("//div[text()='Watches & Accessories']"));

	builder.moveToElement(watch).perform();
	// under Featured brands choose the first option
	WebElement bran = driver.findElement(By.xpath("(//div[@class='DesktopHeader__brandsDetails'])[1]"));
	builder.click(bran).perform();
	// Select sort by-New Arrivals
	WebElement sort = driver.findElement(By.xpath("//select[@class='SelectBoxDesktop__hideSelect']"));
	Select drop = new Select(sort);
	drop.selectByVisibleText("New Arrivals");
	// choose men check box
	driver.findElement(By.xpath("(//div[@class='CheckBox__base'])[1]")).click();
	// driver.findElement(By.xpath("//a[text()='×']")).click();
	// print all price of watches
	Thread.sleep(3000);
	List<WebElement> price = driver.findElements(By.xpath("//div[@class='ProductDescription__priceHolder']/h3"));
	for (int i = 0; i < price.size(); i++) {

	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	//wait.until(ExpectedConditions.visibilityOfAllElements(price));
	String text = price.get(i).getText();
	System.out.println(text);

	}

	// Collections.replaceAll(st, "[^a-zA-Z0-9\\\\s]", "");
	Thread.sleep(2000);
	WebElement findElement = driver.findElement(By.xpath("//div[text()='Department']"));
	// click the second loaded result
	WebElement clk = driver.findElement(By.xpath("(//div[@class='ProductDescription__content'])[2]"));
	driver.executeScript("arguments[0].click();", clk);

	// driver.findElement(By.xpath("//a[@class='wzrkClose']")).click();

	// print the watch price
	String text2 = driver.findElement(By.xpath("(//div[@class='ProductDescription__priceHolder']/h3)[2]"))
	.getText();
	String replaceText1 = text2.replaceAll("\\D", "");

	System.out.println("watch price:" + replaceText1); // Handle the window
	Set<String> windowHandles = driver.getWindowHandles();
	List<String> lstWindow = new ArrayList<String>(windowHandles);
	driver.switchTo().window(lstWindow.get(1));

	System.out.println(driver.getTitle());
	// print the price of the watch
	String text = driver.findElement(By.xpath("//div[@class='ProductDetailsMainCard__price']/h3")).getText();
	String repaceText2 = text.replaceAll("\\D", "");
	System.out.println(text);
	// check two price are similar
	if (replaceText1.contains(repaceText2)) {
	System.out.println("Both price are equal");
	} else {
	System.out.println("Not equal");
	}
	// click go to Bag
	Thread.sleep(3000);
	driver.findElement(By.xpath("//span[text()='ADD TO BAG']")).click();
	// check the bag count
	captureScreenshot();
	String text3 = driver.findElement(By.xpath("//span[@class='DesktopHeader__cartCount']")).getText();
	System.out.println("The cart count:" + text3);
	// click the cart bag
	driver.findElement(By.xpath("//div[@class='DesktopHeader__myBagShow']")).click();
	
}

}
