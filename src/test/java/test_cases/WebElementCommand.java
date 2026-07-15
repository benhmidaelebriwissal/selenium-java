package test_cases;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommand {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/login.html";
		driver.get(url);
		driver.manage().window().maximize();
		
		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement btLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));
		
		username.clear();
		username.sendKeys("Admin");
		password.clear();
		password.sendKeys("Admin123");
		btLogin.click();

		//accept alert
		driver.switchTo().alert().accept();
		
		//element size
		Dimension dimension = btLogin.getSize();
		System.out.println("Height : " + dimension.height);
		System.out.println("Width : " + dimension.width);
		
		//element localization
		Point point = password.getLocation();
		System.out.println("X coordinate : " + point.x);
		System.out.println("Y coordinate : " + point.y);
		
		//verifier si un element est affiché
		boolean result1 = username.isDisplayed();
		System.out.println(result1);
		
		//verifier si un element est activé
		boolean result2 = username.isEnabled();
		System.out.println(result2);
		
		//verifier si un element existe
		List <WebElement> loginBtn = driver.findElements(By.xpath("//button[normalize-space()='Se connecter']"));
		if (loginBtn.size() !=0) {
			System.out.println("The login button exist");	
		}else {
			System.out.println("The login button does not exist");	
		}
		
		}


		

	}


