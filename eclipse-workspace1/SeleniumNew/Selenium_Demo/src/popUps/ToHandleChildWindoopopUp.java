package popUps;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleChildWindoopopUp {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.get("https://www.naukri.com/registration/createAccount?");
		String parID = driver.getWindowHandle();
		driver.findElement(By.xpath("//span[text()='Google']")).click();

		Set<String> ids = driver.getWindowHandles();
		for (String winid : ids) {
			if (!winid.equals(parID)) {
				driver.switchTo().window(winid);
				break;
			}
		}
		Thread.sleep(2000);
		driver.findElement(By.id("identifierId")).sendKeys("gayatri");

	}

}
