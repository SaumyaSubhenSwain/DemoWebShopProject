package mock;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Test {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.vtiger.com/");
		WebElement resourcepage = driver.findElement(By.partialLinkText("Resources"));

		// Create Actions class to use mouseHover
		Actions action = new Actions(driver);
		action.moveToElement(resourcepage).perform();
		driver.findElement(By.partialLinkText("Contact Us")).click();

		String getdetails = driver
				.findElement(By.xpath("//p[contains(text(),'Bengaluru, India')]/following-sibling::p")).getText();
		System.out.println(getdetails);

		driver.quit();

	}

}