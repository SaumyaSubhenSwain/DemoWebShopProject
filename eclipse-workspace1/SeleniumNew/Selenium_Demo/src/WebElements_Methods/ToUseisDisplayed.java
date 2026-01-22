package WebElements_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseisDisplayed {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.instagram.com/");
		Thread.sleep(1000);
		WebElement loginbutton = driver.findElement(By.xpath("//button[.='Log in']"));
		System.out.println("Before Entering the value");
		System.out.println(loginbutton.isDisplayed());
		System.out.println(loginbutton.isEnabled());
		System.out.println("============");
		System.out.println("After Entering the value");
		driver.findElement(By.name("username")).sendKeys("GayatriB");
		Thread.sleep(1000);
		driver.findElement(By.name("password")).sendKeys("8768954");
		System.out.println(loginbutton.isDisplayed());
		System.out.println(loginbutton.isEnabled());
		
		/*
		 * WebElement select = driver.findElement(By.xpath("//option[text()='INR 50 - INR 99 ( 1 ) ']"));
		System.out.println(select.isSelected());
		System.out.println("After clicking");
		select.click();
		System.out.println(select.isSelected());
		 */

	}

}
