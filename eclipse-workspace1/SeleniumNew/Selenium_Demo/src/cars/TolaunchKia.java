package cars;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TolaunchKia {
	@Test
	public void Kia() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.kia.com/in/");
		Reporter.log("Kia Got executed", true);
		driver.quit();
	}

}
