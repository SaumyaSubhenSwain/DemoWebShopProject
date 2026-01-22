package WebElements_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToGetAttribute {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.actitime.com/");
		Thread.sleep(1000);
		String value = driver.findElement(By.linkText("Try Free")).getAttribute("class");
        System.out.println(value);
        String value1 = driver.findElement(By.linkText("Try Free")).getAttribute("href");
        System.out.println(value1);
	}

}
