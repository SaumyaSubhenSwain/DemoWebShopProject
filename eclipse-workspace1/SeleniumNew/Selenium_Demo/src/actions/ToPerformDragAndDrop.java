package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToPerformDragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		WebElement PhotoManager = driver.findElement(By.xpath("//iframe[@class='demo-frame lazyloaded']"));
		driver.switchTo().frame(PhotoManager);
		WebElement img1 = driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']"));
		WebElement img2 = driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
		WebElement img3 = driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
		WebElement img4 = driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
		WebElement trashBox = driver.findElement(By.id("trash"));
		Thread.sleep(1000);
		WebElement gallery = driver.findElement(By.id("gallery"));
		Thread.sleep(2000);

		// create object for action class
		Actions action = new Actions(driver);
		action.dragAndDrop(img1, trashBox).perform();
		action.dragAndDrop(img2, trashBox).perform();
		action.dragAndDrop(img3, trashBox).perform();
		action.dragAndDrop(img4, trashBox).perform();

		// drag and drop trashbox to gallery
		action.dragAndDrop(img1, gallery).perform();
		action.dragAndDrop(img2, gallery).perform();
		action.dragAndDrop(img3, gallery).perform();
		action.dragAndDrop(img4, gallery).perform();
		Thread.sleep(2000);
	}
}