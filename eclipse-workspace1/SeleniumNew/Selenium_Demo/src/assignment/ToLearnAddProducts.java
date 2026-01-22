package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnAddProducts {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.woodenstreet.com/");
		// Thread.sleep(3000);
		for (;;) {
			try {
				driver.findElement(By.id("loginclose1")).click();
				break;
			} catch (Exception e) {
				Thread.sleep(2000);
			}
		}
		// Adding 1 product
		driver.findElement(By.linkText("Sofas")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Sofa Sets")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//p[@class='name'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("button-cart-buy-now")).click();
		Thread.sleep(2000);

		// adding 2nd product
		driver.findElement(By.linkText("Living")).click();
		Thread.sleep(2000);
		// driver.findElement(By.linkText("Wall Shelves")).click();
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("Wall Shelves")).click();

		// driver.findElement(By.linkText("Outdoor")).click();

		// driver.findElement(By.linkText("Lamps & Lighting")).click();
	}

}
