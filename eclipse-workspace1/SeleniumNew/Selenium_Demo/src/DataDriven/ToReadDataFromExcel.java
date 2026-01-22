package DataDriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.hwpf.model.FileInformationBlock;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToReadDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		// step 1 to create object for FileInputStream

		FileInputStream fis = new FileInputStream("./TestData/testData.xlsx");
		// step 2 to create object for workbook
		Workbook workbook = WorkbookFactory.create(fis);

		// call methods
		String url = workbook.getSheet("Sheet1").getRow(0).getCell(0).toString();
		String username = workbook.getSheet("Sheet1").getRow(1).getCell(0).toString();
		String password = workbook.getSheet("Sheet1").getRow(2).getCell(0).toString();

		// automation script

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(url);
		driver.findElement(By.id("email")).sendKeys(username);
		Thread.sleep(2000);
		driver.findElement(By.id("pass")).sendKeys(password);
		Thread.sleep(2000);
		driver.quit();

	}

}