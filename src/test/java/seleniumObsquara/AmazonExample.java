package seleniumObsquara;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class AmazonExample extends Base {
	
	public void amazonWebElements() {
		driver.get("https://www.amazon.in/");
		WebElement searchEngine=driver.findElement(By.id("nav_avod_desktop_topnav"));
		WebElement Sell=driver.findElement(By.id("nav_cs_sell_T3"));
		WebElement cart=driver.findElement(By.className("nav-cart-icon nav-sprite"));
		WebElement amazonIn=driver.findElement(By.id("nav-logo-sprites"));
		 
	}

	public static void main(String[] args) {
		
		AmazonExample amazonexample=new AmazonExample();
		amazonexample.initilizeBrowser();
		amazonexample.amazonWebElements();
		
		amazonexample.browserQuit();

	}

}
