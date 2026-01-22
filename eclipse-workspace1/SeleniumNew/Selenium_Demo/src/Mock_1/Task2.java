package Mock_1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class Task2 {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.flipkart.com/");
		WebElement electronics = driver.findElement(By.xpath("//span[text()='Electronics']"));
		
		//Create Actions class 
		Actions action= new Actions(driver);
		action.moveToElement(electronics).perform();
		driver.findElement(By.linkText("Gaming")).click();
		driver.findElement(By.linkText("EVOFOX Elite X Wireless  Gamepad")).click();
		
		//To Use takesScreenshot
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp= ts.getScreenshotAs(OutputType.FILE);
        File src= new File("./errorShots/Flipkart.jpeg");
        FileHandler.copy(temp, src);
//        driver.findElement(null);

	}

}
