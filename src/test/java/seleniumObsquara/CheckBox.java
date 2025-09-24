package seleniumObsquara;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CheckBox extends Base{
	
	public void verifySingleCheckBoxDemo() {
		driver.navigate().to("https://selenium.qabible.in/check-box-demo.php");
		WebElement singleCheckBox=driver.findElement(By.xpath("//input[@id='gridCheck']"));
		singleCheckBox.click();
		Boolean isSingleCheckBoxSelected=singleCheckBox.isSelected();
	}

	public static void main(String[] args) {
		CheckBox checkbox=new CheckBox();
		checkbox.initilizeBrowser();
		checkbox.verifySingleCheckBoxDemo();
		checkbox.browserQuit();
		

	}

}
