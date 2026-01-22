package locator;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class idlocator {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/");
		Thread.sleep(1000);
		driver.findElement(By.id("email")).sendKeys("Gayatri@123");
		Thread.sleep(1000);
		driver.findElement(By.id("pass")).sendKeys("Gayatri@1999");

	}

}
