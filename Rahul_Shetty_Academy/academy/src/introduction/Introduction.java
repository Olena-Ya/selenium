package introduction;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;



public class Introduction {

	public static void main(String[] args) {
	//	System.setProperty("webdriver.chrome.driver", "C:/Users/YakovliO/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver  = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/");
		System.out.println(driver.getTitle());	
		driver.getCurrentUrl();
		//System.out.println Shortcut: Type sysout → press Ctrl + Space → Eclipse auto-completes it to:
		System.out.println(driver.getCurrentUrl());
		//closes current window
		driver.close();
		//closes driver, so all associated with automation windows
		driver.quit();
		
		/*
		//Firefox launch
		//gecko driver
		System.setProperty("webdriver.gecko.driver", "C:/Users/YakovliO/Downloads/xxx-win64/xxx/gecko.exe");
		WebDriver driver1  = new FirefoxDriver();
		 */
		
		
		/*
		//Edge launch
		//gecko driver
		System.setProperty("webdriver.edge.driver", "C:/Users/YakovliO/Downloads/xxx-win64/xxx/edge.exe");
		WebDriver driver2  = new EdgeDriver();
		 */
		
		
	}
}
