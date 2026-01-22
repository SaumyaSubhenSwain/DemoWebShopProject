package assignment;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class Set_Size {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://baskinrobbinsindia.com/");

		Thread.sleep(3000);
		Navigation nav = driver.navigate();
		// driver.manage().window().getSize();
		// driver.manage().window().setSize(new Dimension(800,800));
		String TitleOfWebPage = driver.getTitle();
		System.out.println(TitleOfWebPage);

	}

}
