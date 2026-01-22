package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentctrlCV {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://www.instagram.com/");
		Thread.sleep(1000);
		WebElement username = driver.findElement(By.name("username"));
		username.sendKeys("Gayatribopche", Keys.CONTROL + "a");
		username.sendKeys(Keys.CONTROL + "c");
		driver.findElement(By.name("password")).sendKeys(Keys.CONTROL + "v");

	}

}
