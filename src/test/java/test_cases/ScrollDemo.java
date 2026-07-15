package test_cases;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/copy-paste.html";
		driver.get(url);
		driver.manage().window().maximize();
		
		//To perform scroll on application using JavascriptExecutor
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scroll By(0,700)","");
		
		driver.quit();
		
		
	}

}
