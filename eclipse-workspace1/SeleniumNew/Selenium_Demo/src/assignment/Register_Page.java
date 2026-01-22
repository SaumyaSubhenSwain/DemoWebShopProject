package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Register_Page {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.name("FirstName")).sendKeys("toshima");
		driver.findElement(By.name("LastName")).sendKeys("Bopche");
		driver.findElement(By.id("Email")).sendKeys("bopche.toshima18@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("toshima@195");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("toshima@195");
		driver.findElement(By.id("register-button")).click();
		

	}

}
