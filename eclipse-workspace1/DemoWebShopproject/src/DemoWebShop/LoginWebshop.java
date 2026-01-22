package DemoWebShop;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginWebshop {

	public static void main(String[] args) throws InterruptedException, EncryptedDocumentException, IOException {
		// Step 1 To lauch empty browser
		WebDriver driver = new ChromeDriver();
		// Step 2 to maximize the window
		driver.manage().window().maximize();
		// Step 3 to use implicite wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		// step 4 to get URL
		driver.get("https://demowebshop.tricentis.com/");
		// login
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("Email")).sendKeys("bopche.toshima18@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("Password")).sendKeys("toshima@195");
		Thread.sleep(2000);
		driver.findElement(By.id("RememberMe")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//li[text()='No customer account found']")).getText();
		Thread.sleep(2000);
	}

}
