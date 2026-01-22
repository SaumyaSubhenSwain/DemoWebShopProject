package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class login_Data {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(10000);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Gayatri@19");

		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Gayat@12");
		driver.findElement(By.xpath("//div[text()='Log in']")).click();

	}

}