package webDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class ManageMethod {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		// maximize the window
		driver.manage().window().maximize();
		
		//minimize the window
		driver.manage().window().minimize();
		
		// fullscreen of the window
		driver.manage().window().fullscreen();
		
		// to stable to window
		Thread.sleep(2000);
		driver.get("https://www.flipkart.com/");
		//driver.quit();
		
		// to use get size of the webpage
		//Dimension SizeOfTheWebPage = driver.manage().window().getSize();
	   //System.out.println(SizeOfTheWebPage.getWidth());
	   //System.out.println(SizeOfTheWebPage.getHeight());
		// here we are creating object for dimenstion
       // driver.manage().window().setSize(new Dimension(1000,500));
		
		// to getposition
		//Point pos = driver.manage().window().getPosition();
		//System.out.println(pos);
		//System.out.println(pos.getX());
		//System.out.println(pos.getY());
		
		// setposition
		driver.manage().window().setPosition(new Point(10,50));
	}

}
