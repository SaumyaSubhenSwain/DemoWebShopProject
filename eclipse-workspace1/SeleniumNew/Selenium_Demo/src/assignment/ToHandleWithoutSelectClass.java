package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleWithoutSelectClass {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/signup");
		driver.findElement(By.xpath("//option[text()='2']")).click();
		driver.findElement(By.xpath("//option[text()='Jul']")).click();
		driver.findElement(By.xpath("//option[text()='1999']")).click();

	}

}
