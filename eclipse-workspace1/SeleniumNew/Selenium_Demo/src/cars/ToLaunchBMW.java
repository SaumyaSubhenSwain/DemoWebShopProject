package cars;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLaunchBMW {
	@Test
	public void BMW() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.bmw-bavariamotors.in/");
		Reporter.log("BMW Got executed", true);
		driver.quit();
	}

}
