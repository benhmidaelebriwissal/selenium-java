package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickDemo {

	public static void main(String[] args) {
	
		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://qatraining.fr/pages/features/double-click.html");

		driver.manage().window().maximize();

		WebElement btnRightClick = driver.findElement(By.id("double-click-btn"));

		//instantiate actions class
		Actions action = new Actions(driver);
		action.doubleClick(btnRightClick).build().perform();
		

	}

}
