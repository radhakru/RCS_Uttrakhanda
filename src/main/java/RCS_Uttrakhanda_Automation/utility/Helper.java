package RCS_Uttrakhanda_Automation.utility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Helper {
	public static WebDriver webdriver;
	
	
	private Helper() {
		webdriver=new ChromeDriver();
	}
	
	public static WebDriver getDriver() {
		new Helper();
		return webdriver;
	}

}
