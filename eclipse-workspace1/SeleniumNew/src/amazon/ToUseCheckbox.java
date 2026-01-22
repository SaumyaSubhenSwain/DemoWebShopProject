package amazon;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

// TO USE DEPENDENT AND INDEPENDENT XPATH
public class ToUseCheckbox {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Mobiles")).click();
		Thread.sleep(2000);
		WebElement TV = driver.findElement(By.partialLinkText("TV & Home Entertainment"));
		Thread.sleep(2000);
		driver.findElement(By.linkText("Sony")).click();
		Thread.sleep(2000);

		Actions action = new Actions(driver);
		action.moveToElement(TV).perform();
		driver.findElement(By.xpath("//i[@class='a-icon a-icon-checkbox']/..//span[text()='Made for Amazon']")).click();
		driver.quit();
		Thread.sleep(2000);
	}

}
