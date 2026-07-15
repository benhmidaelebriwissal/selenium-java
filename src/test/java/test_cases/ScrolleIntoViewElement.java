package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrolleIntoViewElement {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://www.browserstack.com/guide/selenium-scroll-tutorial";
		driver.get(url);
		driver.manage().window().maximize();
		
		WebElement linkText = driver.findElement(By.linkText("How to run Selenium tests using Firefox Driver"));
		
		//Scrolling down in the page until find element
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", linkText);
		
		driver.quit();
		

	}

}
