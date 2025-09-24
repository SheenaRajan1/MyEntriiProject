package seleniumObsquara;

public class BrowserCommands extends Base{
	
	public void browserCommands() {
		String title=driver.getTitle();
		String url=driver.getCurrentUrl();
		String pageSource=driver.getPageSource();
		
		
	}
	public void navigationCommands() {
		driver.navigate().to("https://www.github.com/");
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
	}

	public static void main(String[] args) {
		BrowserCommands browsercommands=new BrowserCommands();
		browsercommands.initilizeBrowser();
		browsercommands.navigationCommands();
		browsercommands.browserQuit();

	}

}
