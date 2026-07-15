package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/drag-drop.html";
		driver.get(url);
		driver.manage().window().maximize();

		WebElement source = driver.findElement(By.id("drag-item"));
		WebElement target = driver.findElement(By.id("drop-zone"));
		
		Actions action = new Actions(driver);
		action.dragAndDrop(source, target).perform();
		
		//Thread => Explicit
		Thread.sleep(3000);
		
		String success_message = driver.findElement(By.id("success-popup")).getText();
		System.out.println(success_message);
		String text = "Déposé avec succès !";
		if (success_message.equals(text)) {
			System.out.println("Pass: Source is dropped to target as expected");
		} else {
			System.out.println("Fail: Source could not be dropped to target as expected");
		}
		
		driver.quit();

	}

}
