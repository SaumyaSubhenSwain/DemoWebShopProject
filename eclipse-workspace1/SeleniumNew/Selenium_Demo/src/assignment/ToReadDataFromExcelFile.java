package assignment;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToReadDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		FileInputStream fis = new FileInputStream("./TestData/DemoWebDetails.xlsx");
		// step 2 to create object for workbook
		Workbook workbook = WorkbookFactory.create(fis);

		// call methods
		String Firstname = workbook.getSheet("Sheet1").getRow(1).getCell(0).toString();
		String Lastname = workbook.getSheet("Sheet1").getRow(2).getCell(0).toString();
		String Email = workbook.getSheet("Sheet1").getRow(3).getCell(0).toString();
		String Password = workbook.getSheet("Sheet1").getRow(4).getCell(0).toString();
		String ConfirmPassword = workbook.getSheet("sheet1").getRow(5).getCell(0).toString();
		String url = workbook.getSheet("sheet1").getRow(6).getCell(0).toString();
		// String click = workbook.getSheet("Sheet1").getRow(7).getCell(0).toString();
		// automation script

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get(url);
		driver.findElement(By.id("gender-female")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("FirstName")).sendKeys(Firstname);
		Thread.sleep(2000);
		driver.findElement(By.id("LastName")).sendKeys(Lastname);
		Thread.sleep(2000);
		driver.findElement(By.id("Email")).sendKeys(Email);
		Thread.sleep(2000);
		driver.findElement(By.id("Password")).sendKeys(Password);
		Thread.sleep(2000);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(ConfirmPassword);
		Thread.sleep(2000);
		driver.findElement(By.id("register-button")).click();
		Thread.sleep(2000);
		// driver.quit();

	}

}