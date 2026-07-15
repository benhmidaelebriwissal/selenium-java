package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDemo {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/frame-button.html";
		driver.get(url);
		driver.manage().window().maximize();

		//Switch to the frame
		driver.switchTo().frame("button-frame");

		WebElement btnFrame = driver.findElement(By.id("frame-button"));
		btnFrame.click();

		//Accept Alert 
		driver.switchTo().alert().accept();

		//Switch to the default frame
		driver.switchTo().defaultContent();

		driver.quit();

	}

}
