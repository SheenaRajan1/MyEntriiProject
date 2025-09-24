package seleniumObsquara;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class DropDownExmaples2 extends Base {
	
	
	public void examples() {
		driver.navigate().to("https://www.selenium.dev/");
	        WebElement dropdownToggle = driver.findElement(By.xpath("//a[@class='nav-link dropdown-toggle']"));
	        dropdownToggle.click();
	       

	        // Step 2: Capture all dropdown options
	        List<WebElement> options = driver.findElements(By.xpath("//ul[@class='dropdown-menu']//a"));

	        // Step 3: Iterate & click desired option
	        for (WebElement opt : options) {
	            String text = opt.getText();
	            if (text.equalsIgnoreCase("日本語")) { // Example: select Japanese
	                opt.click();
	                break;
	            }
	        }

	        // driver.quit();
	    }
	}



