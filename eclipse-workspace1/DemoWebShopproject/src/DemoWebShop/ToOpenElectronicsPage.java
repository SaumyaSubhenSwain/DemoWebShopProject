package DemoWebShop;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToOpenElectronicsPage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.partialLinkText("Electronics")).click();
		Thread.sleep(3000);
		// Create dropdown for Electronics
		driver.findElement(By.partialLinkText("Camera, photo")).click();
		Thread.sleep(3000);

		WebElement ElectronicsDropDown = driver.findElement(By.id("products-orderby"));
		Thread.sleep(3000);
		Select ElectronicsDropDownSelect = new Select(ElectronicsDropDown);
		ElectronicsDropDownSelect.selectByVisibleText("Name: A to Z");
		Thread.sleep(3000);

		WebElement pageDropDown = driver.findElement(By.id("products-pagesize"));
		Select pageSelect = new Select(pageDropDown);
		pageSelect.selectByVisibleText("4");

		driver.findElement(By.partialLinkText("Cell phones")).click();

		WebElement CellPhoneDropDown = driver.findElement(By.id("products-orderby"));
		Select CellPhoneDropDownSelect = new Select(CellPhoneDropDown);
		CellPhoneDropDownSelect.selectByVisibleText("Price: Low to High");
		Thread.sleep(3000);

		WebElement CellPhonePage = driver.findElement(By.id("products-pagesize"));
		Thread.sleep(3000);
		Select CellPhonepageSelect = new Select(CellPhonePage);
		CellPhonepageSelect.selectByVisibleText("8");
		Thread.sleep(3000);
		//Apparel & Shoes
        

	}

}
