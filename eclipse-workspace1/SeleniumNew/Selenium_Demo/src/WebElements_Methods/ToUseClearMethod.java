package WebElements_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUseClearMethod {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demo.vtiger.com/vtigercrm/index.php");
		Thread.sleep(1000);
		WebElement username = driver.findElement(By.id("username"));
		Thread.sleep(1000);
		username.sendKeys("Gayatri@19");
		Thread.sleep(1000);
		username.clear();
		WebElement password = driver.findElement(By.id("password"));
		Thread.sleep(1000);
		password.sendKeys("Gayatri56");
		Thread.sleep(1000);
		password.clear();
		password.sendKeys("Gayatri95");

	}

}
