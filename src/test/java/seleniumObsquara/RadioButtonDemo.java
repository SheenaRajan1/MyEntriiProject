package seleniumObsquara;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class RadioButtonDemo extends Base {
	
	public void verifyRadioButtonDemo() {
		driver.navigate().to("https://selenium.qabible.in/radio-button-demo.php");
		WebElement maleRadioButton=driver.findElement(By.xpath("//input[@id='inlineRadio1']"));
		maleRadioButton.click();
		Boolean isMaleRadioButtonSelected=maleRadioButton.isSelected();
		
	}
	public void groupRadioButtonDemo() {
		//Select FemalePateintsGender
		WebElement femalePateintsGender=driver.findElement(By.xpath("//input[@id='inlineRadio21']"));
		femalePateintsGender.click();
		Boolean isFemalePateintsGenderSelected=femalePateintsGender.isSelected();
		
		//Select pateintsAgeGroup
		WebElement pateintsAgeGroup=driver.findElement(By.xpath("//input[@id='inlineRadio23']"));
		pateintsAgeGroup.click();
		Boolean isPateintsAgeGroupSelected=pateintsAgeGroup.isSelected();
		
		//Click GetsResultsButton
		WebElement getResultsButton=driver.findElement(By.xpath("//button[@id='button-two']"));
		getResultsButton.click();
		
		//Verify Text
		WebElement verifyGenderText=driver.findElement(By.xpath("//div[@id='message-two']"));
		String[] GenderText=verifyGenderText.getText().split(":");
        System.out.println(GenderText[1]); 
        if(isFemalePateintsGenderSelected==true && GenderText[1]==("Female")) {
        	System.out.println("Pass"); 
        }
        else {
        	System.out.println("Fail");
        }
        
        }

	public static void main(String[] args) {
		RadioButtonDemo radiobuttondemo=new RadioButtonDemo();
		radiobuttondemo.initilizeBrowser();
		radiobuttondemo.verifyRadioButtonDemo();
		radiobuttondemo.groupRadioButtonDemo();
		radiobuttondemo.browserQuit();

	}

}
