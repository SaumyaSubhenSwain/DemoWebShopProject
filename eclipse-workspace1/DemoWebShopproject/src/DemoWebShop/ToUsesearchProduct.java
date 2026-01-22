package DemoWebShop;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ToUsesearchProduct {

	public static void main(String[] args) throws InterruptedException, IOException {

		WebDriver driver = new ChromeDriver();
		// Step 2 to maximize the window
		driver.manage().window().maximize();
		// Step 3 to use implicite wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		// step 4 to get URL
		driver.get("https://demowebshop.tricentis.com/");
		// Search the product
		driver.findElement(By.id("small-searchterms")).sendKeys("phone cover", Keys.ENTER);
		Thread.sleep(2000);
		// TakesScreenshot
		TakesScreenshot ts = (TakesScreenshot) driver;

		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorShots/phone cover.jpeg");
		Thread.sleep(2000);
		FileHandler.copy(temp, src);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("add-to-wishlist-button-80")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Wishlist")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("addtocart")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("addtocartbutton")).click();
		Thread.sleep(2000);
		
	}

}
