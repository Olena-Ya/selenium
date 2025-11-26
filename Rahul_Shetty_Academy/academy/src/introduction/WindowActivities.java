package introduction;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowActivities {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.setProperty  driver.exe  is optional since 4.6.0. All is executed by SeleniumManager
		System.setProperty("webdriver.chrome.driver", "C:/Users/YakovliO/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver  = new ChromeDriver();
		
		driver.manage().window().maximize();
		//by default selenium waits until the page is fully loaded (.get)
		driver.get("http://google.com");
		//if you are already in browser automation mode, you don't need driver.get, just navigate to. Selenium does not wail until all elements on the page are3 loaded
		driver.navigate().to("https://rahulshettyacademy.com");
		//navigates back 
		driver.navigate().back();
		//navigates again to the page that was opened before
		driver.navigate().forward();
	}

}
