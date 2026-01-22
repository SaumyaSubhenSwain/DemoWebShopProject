package DemoWebShop;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToUseGiftCards {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.partialLinkText("Gift Cards")).click();
		
		WebElement GiftCardsDropDown = driver.findElement(By.id("products-orderby"));
		Select posSelect = new Select(GiftCardsDropDown);
		posSelect.selectByVisibleText("Price: High to Low");
		
		WebElement pageDropDown = driver.findElement(By.id("products-pagesize"));
		Select pageSelect= new Select(pageDropDown);
		pageSelect.selectByVisibleText("12");

	}

}
