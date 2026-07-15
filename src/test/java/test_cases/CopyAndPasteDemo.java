package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyAndPasteDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/copy-paste.html";
		driver.get(url);
		driver.manage().window().maximize();
		
		WebElement copyField = driver.findElement(By.id("copy-field"));
		WebElement pasteField = driver.findElement(By.id("paste-area"));
		
		copyField.sendKeys("Adopter de bonnes pratiques de tests");
		copyField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		copyField.sendKeys(Keys.chord(Keys.CONTROL, "c"));
		pasteField.sendKeys(Keys.chord(Keys.CONTROL, "v"));
		
		driver.quit();

	}

}
