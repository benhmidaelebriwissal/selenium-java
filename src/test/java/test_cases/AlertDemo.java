package test_cases;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/alert-button.html";
		driver.get(url);
		driver.manage().window().maximize();

		WebElement btnAlert = driver.findElement(By.id("alert-btn"));
		btnAlert.click();
		
		//Accept Alert
		Alert alert = driver.switchTo().alert();
		String alertText = alert.getText();
		System.out.println(alertText);
		alert.accept();
		
		driver.quit();

	}

}
