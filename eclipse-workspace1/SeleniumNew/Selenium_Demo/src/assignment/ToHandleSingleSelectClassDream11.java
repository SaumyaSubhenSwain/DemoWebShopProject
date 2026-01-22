package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleSingleSelectClassDream11 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.dream11.com/");

		// Using Index
		// driver.switchTo().frame(0);

		// Using Id or Name
		// driver.switchTo().frame("send-sms-iframe");

		// Using WebElement
		WebElement Dream11 = driver.findElement(By.xpath("//iframe[@title='Iframe Example']"));
		driver.switchTo().frame(Dream11);

		driver.findElement(By.id("regEmail")).sendKeys("4567876562");
		// To Switch Back
		// driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		driver.findElement(By.linkText("About Us")).click();

	}

}
