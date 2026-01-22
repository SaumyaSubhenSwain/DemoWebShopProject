package DemoWebShop;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToUseComputersDropDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.partialLinkText("Computers")).click();
		// Create dropdown for Desktops
		driver.findElement(By.partialLinkText("Desktops")).click();

		WebElement posDropDown = driver.findElement(By.id("products-orderby"));
		Select posSelect = new Select(posDropDown);
		posSelect.selectByVisibleText("Price: Low to High");

		WebElement pageDropDown = driver.findElement(By.id("products-pagesize"));
		Select pageSelect = new Select(pageDropDown);
		pageSelect.selectByVisibleText("8");

		// create dropdown for notebooks
		driver.findElement(By.partialLinkText("Computers")).click();
		// Create dropdown for Desktops
		driver.findElement(By.partialLinkText("Notebooks")).click();

		WebElement NotebookDropDown = driver.findElement(By.id("products-orderby"));
		Select NotebookSelect = new Select(NotebookDropDown);
		NotebookSelect.selectByVisibleText("Price: High to Low");
		Thread.sleep(2000);

		WebElement NotebookpageDropDown = driver.findElement(By.id("products-pagesize"));
		Select NotebookpageSelect = new Select(NotebookpageDropDown);
		NotebookpageSelect.selectByVisibleText("12");
		Thread.sleep(2000);

		// create dropdown for Accessories
		driver.findElement(By.partialLinkText("Computers")).click();
		Thread.sleep(2000);
		// Create dropdown for Desktops
		driver.findElement(By.partialLinkText("Desktops")).click();
		Thread.sleep(2000);

		WebElement AccessoriesDropDown = driver.findElement(By.id("products-orderby"));
		Thread.sleep(2000);
		Select AccessoriesSelect = new Select(AccessoriesDropDown);
		AccessoriesSelect.selectByVisibleText("Price: Low to High");
		Thread.sleep(2000);

		WebElement AccessoriesSelectDropDown = driver.findElement(By.id("products-pagesize"));
		Thread.sleep(2000);
		Select AccessoriesSelectSelect = new Select(AccessoriesSelectDropDown);
		Thread.sleep(2000);
		AccessoriesSelectSelect.selectByVisibleText("8");
		Thread.sleep(2000);
		driver.quit();

	}

}