package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class_Assignment_Locators {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		Thread.sleep(1000);
		// using cssSelector
		driver.findElement(By.cssSelector("input[id='search']")).sendKeys("Thunderlike");
		Thread.sleep(1000);
		// using id
		driver.findElement(By.id("search-icon-legacy")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("title-wrapper")).click();

	}

}
