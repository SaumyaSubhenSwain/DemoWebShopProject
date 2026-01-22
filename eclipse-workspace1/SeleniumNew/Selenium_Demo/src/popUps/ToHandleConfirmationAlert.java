 package popUps;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToHandleConfirmationAlert {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://licindia.in/");
		driver.findElement(By.partialLinkText("Login")).click();

		// To handle ConfirmationpopUps
		Alert Confirmationpopups = driver.switchTo().alert();
		System.out.println(Confirmationpopups.getText());
		Confirmationpopups.accept();
		// Confirmationpopups.dismiss();

	}
}