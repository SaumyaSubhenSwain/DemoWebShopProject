package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToPerformRightClick {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.google.com/");
		// driver.get("https://www.facebook.com/signup");
		// WebElement pass = driver.findElement(By.id("password_step_input"));

		Actions action = new Actions(driver);
		// action.contextClick(pass).perform();
		action.contextClick().perform();
		driver.quit();

	}

}
