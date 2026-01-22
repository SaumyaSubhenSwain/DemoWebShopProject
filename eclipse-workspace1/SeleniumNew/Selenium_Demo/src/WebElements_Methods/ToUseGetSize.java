package WebElements_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseGetSize {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.instagram.com/");
		Thread.sleep(1000);
		Dimension size = driver.findElement(By.xpath("//button[@type='submit']")).getSize();
		System.out.println(size);
		System.out.println(size.getWidth());
		System.out.println(size.getHeight());
	}

}
