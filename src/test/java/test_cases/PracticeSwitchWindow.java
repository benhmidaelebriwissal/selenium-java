package test_cases;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeSwitchWindow {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/window-focus.html";
		driver.get(url);
		driver.manage().window().maximize();
		
		
		//Store and Print the first window 
		String handle = driver.getWindowHandle();
		System.out.println("The first windoow name is: "+ handle);
		
		WebElement btnNewWindow = driver.findElement(By.id("open-window-btn"));
		btnNewWindow.click();
		
		//Store and Print the name of all windows 
		Set<String> handles = driver.getWindowHandles();
		System.out.println("The name of all the windoows are: "+ handles);
		
		//Pass window handle to other window
		for(String handle1 : handles) {
			driver.switchTo().window(handle1);
		}
		
		WebElement textField = driver.findElement(By.xpath("//input[@placeholder='Entrez votre texte ici']"));
		textField.sendKeys("Test Windows");
		
		driver.quit();

		}
		
		
		

	}

