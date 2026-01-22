package webDriverMethods;

import org.openqa.selenium.chrome.ChromeDriver;

public class getWindowHandle {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().fullscreen();
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		String windowId = driver.getWindowHandle();
		System.out.println(windowId);// F6864A964E85D2F7AEE6B3DFFD2DBE70 it will give new id
		                             // D60EA86ED76165126CA8B3A865B86B88
		
		

	}

}
