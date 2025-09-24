package seleniumObsquara;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class WebElementCommands extends Base {

	public void verifySingleInputField() {

		String input = "abc";

		WebElement enterMessageTextField = driver.findElement(By.xpath("//input[@id='single-input-field']"));
		enterMessageTextField.sendKeys(input);
		WebElement showMessageButton = driver.findElement(By.id("button-on"));
		showMessageButton.click();
		WebElement yourMessage = driver.findElement(By.xpath("//div[@id='message-one']"));
		String yourMessageText = yourMessage.getText();
	}

	public static void main(String[] args) {
		WebElementCommands webelementcommands = new WebElementCommands();
		webelementcommands.initilizeBrowser();
		webelementcommands.verifySingleInputField();
		webelementcommands.browserQuit();

	}

}
