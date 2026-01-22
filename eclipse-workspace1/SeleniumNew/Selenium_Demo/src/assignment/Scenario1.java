package assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Scenario1 {

	public static void main(String[] args) throws IOException, InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/?");
		driver.findElement(By.linkText("Mobiles")).click();
		WebElement laptop = driver.findElement(By.partialLinkText("Laptops & Accessories"));
		// Create Actions class for laptop
		Actions action = new Actions(driver);
		action.moveToElement(laptop).perform();

		driver.findElement(By.linkText("Dell")).click();
		// Create select class for dropdown
		WebElement selectsortbyDropdown = driver.findElement(By.id("s-result-sort-select"));

		Select sortBy = new Select(selectsortbyDropdown);
		sortBy.selectByVisibleText("Price: High to Low");

		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorShots/Amazone.jpeg");
		FileHandler.copy(temp, src);
		Thread.sleep(2000);
		driver.quit();

	}

}