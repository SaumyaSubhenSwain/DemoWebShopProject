package cars;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;



public class ToLaunchRangeRover {
	@Test
	public void RangeRover() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.landrover.in/range-rover");
		Reporter.log("RangeRover Got executed", true);
		driver.quit();
	}

}
