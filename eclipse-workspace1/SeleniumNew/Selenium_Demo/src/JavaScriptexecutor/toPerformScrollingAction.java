package JavaScriptexecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class toPerformScrollingAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));

		// to use scrollby
		 driver.get("https://www.google.com/");
		 driver.findElement(By.name("q")).sendKeys("flowers", Keys.ENTER);
		 driver.findElement(By.linkText("Images")).click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		for (;;) {
		 try {
		driver.findElement(By.xpath("//div[text()='51 White Flowers: Identification With Names and Pictures']")).click();
		 break;
		 } catch (Exception e) {
		js.executeScript("window.scrollBy(0,500)");
		 }
		 }

		/* To use SCROLLINTOVIEW()
		driver.get("https://www.countries-ofthe-world.com/flags-of-the-world.html");
		WebElement indianflag = driver.findElement(By.xpath("//td[text()='India']"));
		js.executeScript("arguments[0].scrollIntoView(false);", indianflag);*/

	}

}
