import org.openqa.selenium.chrome.ChromeDriver;

public class toUseXpathDependentAndIndependent {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(1000);
		//span[text()='Android 13.0']/../..//input[@type='checkbox']

	}

}
