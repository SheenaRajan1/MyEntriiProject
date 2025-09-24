package seleniumObsquara;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Locators extends Base {
	public void webElementCommands() {
		WebElement showMessageButton = driver.findElement(By.id("button-on"));
		WebElement linkText = driver.findElement(By.linkText("Radio Buttons Demo"));
		WebElement partialLinkText = driver.findElement(By.partialLinkText("Radio Buttons"));
		WebElement name = driver.findElement(By.name("keywords"));
		WebElement tagname = driver.findElement(By.tagName("meta"));
		// WebElement
		// cssSelector=driver.findElement(By.cssSelector("button#button-one"));
		WebElement cssSelector1 = driver.findElement(By.cssSelector("div.header-top "));
		WebElement attribute = driver.findElement(By.cssSelector("button[data-target='#collapsibleNavbar']"));
		WebElement simpleXpath = driver.findElement(By.xpath("//button[@class='navbar-toggler']"));
		WebElement containsMethod = driver.findElement(By.xpath("//button[contains(@id,'button-o')]"));
		WebElement startsWith = driver.findElement(By.xpath("//input[starts-with(@id,'single')]"));
		WebElement textOfMathod = driver.findElement(By.xpath("//button[text()='Show Message']"));
		WebElement CombinationOfAttribute = driver.findElement(By.xpath("//button[@id='button-one' and text()='Show Message']"));
		WebElement findParent=driver.findElement(By.xpath("//div[contains(text(),'Single Input Field')]//.."));
		WebElement childToParent=driver.findElement(By.xpath("//button [@id='button-one']//parent::form"));
	    WebElement parentToChild=driver.findElement(By.xpath("//div[@id='collapsibleNavbar']//child::ul"));
	    WebElement following= driver.findElement(By.xpath("//button[@id='button-one']//following::div[@id='message-one']"));
	    WebElement preceding= driver.findElement(By.xpath("//button[@id='button-one']//preceding::div[@class='header-top'] "));
	    WebElement ancestor=driver.findElement(By.xpath("//button[@id='button-one']//ancestor::div[@class='container page']"));
	    WebElement descendant= driver.findElement(By.xpath("//div[@id='collapsibleNavbar']//descendant::a[@class='nav-link']"));
	
	}
	

	public static void main(String[] args) {
		Locators webelementcommands = new Locators();
		webelementcommands.initilizeBrowser();
		webelementcommands.webElementCommands();

	}

}
