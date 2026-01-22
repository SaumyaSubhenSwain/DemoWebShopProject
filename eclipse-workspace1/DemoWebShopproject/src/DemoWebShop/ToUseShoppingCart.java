package DemoWebShop;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class ToUseShoppingCart {

	public static void main(String[] args) throws InterruptedException, IOException {
		// Step 1 To lauch empty browser
		WebDriver driver = new ChromeDriver();
		// Step 2 to maximize the window
		driver.manage().window().maximize();
		// Step 3 to use implicite wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		// step 4 to get URL
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		// driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		// Thread.sleep(2000);
		// driver.findElement(By.linkText("Cart")).click();
		// Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Books")).click();
		// Actions action = new Actions(driver);
		// action.moveToElement(books).perform();
		Thread.sleep(2000);
		// driver.findElement(By.xpath("//h1[text()='Books']"));
		// WebElement booksingleselectdropdown =
		// driver.findElement(By.id("products-orderby"));
		// create select class for using sigle select dropdown
		// Thread.sleep(2000);
		// Select posSelect = new Select(booksingleselectdropdown);
		// posSelect.selectByValue("Price: Low to High");
		// Thread.sleep(2000);
		driver.findElement(By.linkText("Computing and Internet")).click();
		driver.findElement(By.id("add-to-cart-button-13")).click();
		driver.findElement(By.xpath("//label[text()='Qty:']")).click();
		TakesScreenshot ts = (TakesScreenshot) driver;

		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorShots/demowebshop.jpeg");
		FileHandler.copy(temp, src);
		// WebElement captureprice =
		// driver.findElement(By.xpath("//span[@itemprop='price']"));
		// System.out.println(captureprice);
		driver.findElement(By.id("add-to-cart-button-13")).sendKeys("click");

	}

}
