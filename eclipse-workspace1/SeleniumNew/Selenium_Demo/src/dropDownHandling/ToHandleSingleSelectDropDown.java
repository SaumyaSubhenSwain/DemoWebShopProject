package dropDownHandling;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToHandleSingleSelectDropDown {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com/signup");

		// Storing it in ref Variable
		WebElement dayDropdown = driver.findElement(By.id("day"));
		WebElement monthDropdown = driver.findElement(By.id("month"));
		WebElement yearDropdown = driver.findElement(By.id("year"));

		// To Use Select Class
		Select daySelect = new Select(dayDropdown);
		Select monthSelect = new Select(monthDropdown);
		Select yearSelect = new Select(yearDropdown);

		daySelect.selectByIndex(18);
		monthSelect.selectByValue("6");
		yearSelect.selectByVisibleText("1995");

		// List<WebElement> allmonths = monthSelect.getOptions();
		// System.out.println(allmonths.size());
		// for(WebElement month : allmonths) {
		// System.out.println(month.getText());
		// monthSelect.selectByVisibleText(month.getText());

	}

}
