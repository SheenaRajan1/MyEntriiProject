package seleniumObsquara;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDownExample extends Base {
	
	
	

		       public void multiSelectDropDown() {
		        WebElement multipleDropDown = driver.findElement(By.xpath("//select[@id='multi-select-field']"));

		       
		        Select multiple = new Select(multipleDropDown);

		        List<WebElement> options = multiple.getOptions();
		        int size = options.size();
		        System.out.println("Total options available: " + size);

		        
		        boolean isMultiSelectPossible = multiple.isMultiple();
		        System.out.println("Is multiple selection possible? " + isMultiSelectPossible);

		        // Select multiple values
		        multiple.selectByValue("Red");
		        multiple.selectByValue("Yellow");

		        // Optional: print selected options
		        List<WebElement> selectedOptions = multiple.getAllSelectedOptions();
		        for (WebElement opt : selectedOptions) {
		            System.out.println("Selected: " + opt.getText());
		        }

		        // Close the browser
		        driver.quit();
		    }
		

		
	}
	
	


