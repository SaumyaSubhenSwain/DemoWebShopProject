package WebElements_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseSumbit {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.instagram.com/");
		Thread.sleep(1000);
		driver.findElement(By.name("username")).sendKeys("Swetha");
		Thread.sleep(1000);
		driver.findElement(By.name("password")).sendKeys("Swetha@123");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@type='submit']")).submit();
		Thread.sleep(1000);
		driver.quit();

	}

}
