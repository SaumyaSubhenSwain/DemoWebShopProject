package cars;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLaunchNexon {
	@Test
	public void Nexon() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://cars.tatamotors.com/");
		Reporter.log("Nexon Got executed", true);
		driver.quit();
	}

}
