package DemoWebShop;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToGetRegister {

	private static final Duration WorkbookFactory = null;

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		// Step 1 To lauch empty browser
		// WebDriver driver = new ChromeDriver();
		// Step 2 to maximize the window
		// driver.manage().window().maximize();
		// Step 3 to use implicite wait
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		// step 4 to get URL
		// driver.get("https://demowebshop.tricentis.com/");
		// to get registration on that site
		// driver.findElement(By.linkText("Register")).click();
		// Step 5 Enter details on register page
		/*
		 * driver.findElement(By.id("gender-female")).sendKeys("");
		 * driver.findElement(By.id("FirstName")).sendKeys("");
		 * driver.findElement(By.id("LastName")).sendKeys("");
		 * driver.findElement(By.id("Email")).sendKeys("");
		 * driver.findElement(By.id("Password")).sendKeys("");
		 * driver.findElement(By.id("ConfirmPassword")).sendKeys("");
		 * driver.findElement(By.name("register-button")).click();
		 */

		// step 1 to create object for FileInputStream
		FileInputStream fis = new FileInputStream("./TestData/DemoWebDetails.xlsx");
		// step 2 to create object for workbook
		 Workbook workbook = org.apache.poi.ss.usermodel.WorkbookFactory.create(fis);

		// call methods
		String url = workbook.getSheet("sheet1").getRow(0).getCell(0).toString();

		String Firstname = workbook.getSheet("Sheet1").getRow(1).getCell(0).toString();
		String Lastname = workbook.getSheet("Sheet1").getRow(2).getCell(0).toString();
		String Email = workbook.getSheet("Sheet1").getRow(3).getCell(0).toString();
		String Password = workbook.getSheet("Sheet1").getRow(4).getCell(0).toString();
		String ConfirmPassword = workbook.getSheet("sheet1").getRow(5).getCell(0).toString();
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

	}

}
