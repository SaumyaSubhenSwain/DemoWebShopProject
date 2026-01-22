package DemoWebShop;

import java.awt.Window;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToUseAddToWishlist {

	public static void main(String[] args) throws InterruptedException {
		// Step 1 To lauch empty browser
		WebDriver driver = new ChromeDriver();
		// Step 2 to maximize the window
		driver.manage().window().maximize();
		// Step 3 to use implicite wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		// step 4 to get URL
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.id("small-searchterms")).sendKeys("camera", Keys.ENTER);
		Thread.sleep(2000);
		driver.findElement(By.linkText("Digital SLR Camera 12.2 Mpixel")).click();
		Thread.sleep(2000);
		// Create object for javascriptExecutor
		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (;;) {
			try {
				driver.findElement(By.id("add-to-wishlist-button-19")).click();
				break;
			} catch (Exception e) {
				js.executeScript("Window.scrollBy(0.150)");
			}
		}
		Thread.sleep(2000);
		driver.findElement(By.linkText("Wishlist")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Email a friend']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("FriendEmail")).sendKeys("gayatri.bopche@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("YourEmailAddress")).sendKeys("bopche.toshima18@gmail.com");
		driver.findElement(By.id("PersonalMessage"))
				.sendKeys("This site is very good for purchasing the products atleast try once");
		driver.findElement(By.name("send-email")).click();
		String errormsg = driver
				.findElement(By.xpath("//li[text()='Only registered customers can use email a friend feature']"))
				.getText();
		System.out.println(errormsg);
	}

}