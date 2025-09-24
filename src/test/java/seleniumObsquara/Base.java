package seleniumObsquara;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {
	WebDriver driver;

	public void initilizeBrowser() {
		driver = new ChromeDriver();
		driver.get("https://selenium.qabible.in/simple-form-demo.php");
		driver.manage().window().maximize();
		

	} 
	public void browserQuit() {
		//driver.close();
		driver.quit();  
		
	}

	public static void main(String args[]) {
		Base base = new Base();
		base.initilizeBrowser();
		base.browserQuit();

	}

}
