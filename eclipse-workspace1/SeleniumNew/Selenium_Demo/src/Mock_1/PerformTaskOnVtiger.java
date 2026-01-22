package Mock_1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformTaskOnVtiger {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.vtiger.com/");
		WebElement resource = driver.findElement(By.id("navbarPages"));

		// Create Actions class to use Mousehover()
		Actions action = new Actions(driver);
		action.moveToElement(resource).perform();

		// Get the text inside the Contact us page
		driver.findElement(By.partialLinkText("Contact Us")).click();
		WebElement getpahgedetails = driver.findElement(By.partialLinkText("Bengaluru, India"));
		System.out.println(getpahgedetails);
		driver.quit();

	}

}
