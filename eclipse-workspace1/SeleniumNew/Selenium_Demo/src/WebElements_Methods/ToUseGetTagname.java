package WebElements_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseGetTagname {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.actitime.com/");
		Thread.sleep(2000);
		String tagname = driver.findElement(By.linkText("Try Free")).getTagName();
		System.out.println(tagname);

	}

}
