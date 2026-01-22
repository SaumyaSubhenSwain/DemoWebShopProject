package assignment;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToReadDataFromProperties {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		// DemoWebShopDetails
		FileInputStream fis = new FileInputStream("./TestData/DemowebShopDetails.properties");
		// step 2 to create object for workbook
		// step2 create obj of respective filetype[properties/excel]

		Properties prop = new Properties();

		// call methods
		prop.load(fis);

		String firstname = prop.getProperty("Firstname");
		String lastname = prop.getProperty("Lastname");
		String email = prop.getProperty("email");
		String password = prop.getProperty("Password");
		String confirmPassword = prop.getProperty("Confirmpassword");
		String URL = prop.getProperty("URL");

		// automation script

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get(URL);
		driver.findElement(By.id("gender-female")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("FirstName")).sendKeys(firstname);
		Thread.sleep(2000);
		driver.findElement(By.id("LastName")).sendKeys(lastname);
		Thread.sleep(2000);
		driver.findElement(By.id("Email")).sendKeys(email);
		Thread.sleep(2000);
		driver.findElement(By.id("Password")).sendKeys(password);
		Thread.sleep(2000);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(confirmPassword);
		Thread.sleep(2000);
		driver.findElement(By.id("register-button")).click();
		Thread.sleep(2000);
		// driver.quit();

	}

}
