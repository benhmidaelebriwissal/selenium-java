package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://qatraining.fr/pages/features/file-upload.html";
		driver.get(url);
		driver.manage().window().maximize();

		WebElement uploadFile = driver.findElement(By.id("file-upload"));
		
		uploadFile.sendKeys("C:\\Users\\zeine\\Desktop\\Formation_auto\\data\\Tunisie.JPG");
		
		driver.quit();
		

	}

}
