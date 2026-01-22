package assignment;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CaptureZomatoLogo {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com/india");
		Thread.sleep(3000);
	    File file = driver.findElement(By.xpath("//img[@loading='lazy']")).getScreenshotAs(OutputType.FILE);
        File src=new File("./errorShots/Zomato.png");
        FileHandler.copy(file, src);

	}

}