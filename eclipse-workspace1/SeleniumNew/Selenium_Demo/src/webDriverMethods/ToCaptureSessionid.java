package webDriverMethods;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureSessionid {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.cornerhouseicecreams.com/");
		String Title = driver.getTitle();
		System.out.println(Title);
		Thread.sleep(2000);
		String WindowId = driver.getWindowHandle();
		System.out.println(WindowId);

	}

}
