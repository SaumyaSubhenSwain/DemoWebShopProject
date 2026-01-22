package DemoWebShop;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToUseSubscribe {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Sign up for our newsletter:']")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("newsletter-email")).sendKeys("bopche.toshima18@gmail.com");
		Thread.sleep(2000);
		WebElement subscribe = driver.findElement(By.id("newsletter-subscribe-button"));
		Thread.sleep(2000);
		// Create action class to mouseHover on subscription page
		Actions action = new Actions(driver);
		action.moveToElement(subscribe).click().perform();
		Thread.sleep(2000);
		String getTextAfterSubscription = driver.findElement(By.xpath(
				"//div[text()='Thank you for signing up! A verification email has been sent. We appreciate your interest.']"))
				.getText();
		System.out.println(getTextAfterSubscription);

	}

}
