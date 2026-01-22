package AdvancedSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

//when we are using invocationCount then we can use threadPoolsize

public class ToUseThreadPoolSize {
	@Test(priority = 1)
	public void cricbuzz() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.cricbuzz.com/");
		Reporter.log("Crickbuzz got executed", true);
		driver.quit();
	}

	@Test(priority = 2)
	public void baskinRobbins() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://baskinrobbinsindia.com/");
		Reporter.log("baskinRobbins got executed", true);
		driver.quit();
	}

	@Test(invocationCount = 6, threadPoolSize = 3)
	public void amazon() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Reporter.log("amazon got executed", true);
		driver.quit();

	}
}
