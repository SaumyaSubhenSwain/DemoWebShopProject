package mock;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class Test2 {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.cssSelector("span[role='button']")).click();
		WebElement electronic = driver.findElement(By.xpath("//span[text()='Electronics']"));

		// Create Actions class to perform MouseHover
		Actions action = new Actions(driver);
		action.moveToElement(electronic).perform();
		driver.findElement(By.linkText("Gaming")).click();
		driver.findElement(By.linkText("Bestor Ultra-Low Friction Gaming Mouse Mat, Anti-Slip B...")).click();

		String parId = driver.getWindowHandle();
		Set<String> idS = driver.getWindowHandles();

		for (String winId : idS) {
			if (!winId.equals(parId)) {
				driver.switchTo().window(winId);
				break;
			}

		}

		// TakesScreenshot
		TakesScreenshot ts = (TakesScreenshot) driver;

		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorShots/flipkart.jpeg");
		FileHandler.copy(temp, src);
		WebElement captureprice = driver.findElement(By.xpath("//div[@class='_30jeq3 _16Jk6d']"));
		System.out.println(captureprice);
	}

}
