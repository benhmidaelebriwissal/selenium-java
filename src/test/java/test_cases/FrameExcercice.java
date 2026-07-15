package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameExcercice {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		String url = "https://www.rediff.com/";
		driver.get(url);
		driver.manage().window().maximize();
		
		//Switch to the frame
		driver.switchTo().frame("moneyiframe");

		WebElement nse = driver.findElement(By.id("nseindex"));
		String valueNSE = nse.getText();
		System.out.println(valueNSE);
		driver.quit();

	}

}
