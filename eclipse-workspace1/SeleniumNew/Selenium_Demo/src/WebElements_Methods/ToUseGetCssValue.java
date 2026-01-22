package WebElements_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseGetCssValue {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.actitime.com/");
		Thread.sleep(2000);
		WebElement TryFree = driver.findElement(By.linkText("Try Free"));
		System.out.println(TryFree.getCssValue("font-size"));
		System.out.println(TryFree.getCssValue("border-radius"));
		System.out.println(TryFree.getCssValue("background-color"));
		System.out.println(TryFree.getCssValue("font-family"));
	}

}
