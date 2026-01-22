package assignment;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class UseEnumAmazonTakesScreenshots {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Mobile", Keys.ENTER);
		TakesScreenshot ts = (TakesScreenshot) driver;// typecasting

		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorShots/Amazon.jpeg");
		FileHandler.copy(temp, src);

	}

}
