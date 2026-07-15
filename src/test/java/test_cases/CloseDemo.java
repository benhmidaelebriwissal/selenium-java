package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/index.html";
		driver.get(url);
		driver.manage().window().maximize();
		
		WebElement iconResource = driver.findElement(By.xpath("//a[@aria-label='Redirection vers GitHub']//div[@class='icon-container']"));
		iconResource.click();
		
		driver.close();

	}

}
