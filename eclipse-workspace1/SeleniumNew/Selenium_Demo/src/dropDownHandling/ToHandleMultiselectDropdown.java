package dropDownHandling;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToHandleMultiselectDropdown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.get("https://www.skillrary.com/");
		// storing webElement
		WebElement MultiBox = driver.findElement(By.id("Cars"));
		// using select class
		Select Multiselect = new Select(MultiBox);
		// using ismultiple class
		System.out.println(Multiselect.isMultiple());// true
		Multiselect.selectByIndex(0);
		Multiselect.selectByValue("199");
		Multiselect.selectByVisibleText("INR200-INR299(3)");

		// FOR DESELECT
		Multiselect.deselectByIndex(0);
		Multiselect.deselectByValue("199");
		Multiselect.deselectByVisibleText("INR200-INR299(3)");
		Multiselect.deselectAll();

	}

}
