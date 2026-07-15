package test_cases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SuperCalculator {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://juliemr.github.io/protractor-demo");

		driver.manage().window().maximize();
		
		WebElement firstNumber = driver.findElement(By.xpath("//input[@class='input-small ng-valid ng-dirty ng-touched']"));
		WebElement secondNumber = driver.findElement(By.xpath("//input[@class='input-small ng-valid ng-touched ng-dirty']"));
		WebElement btGo = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));
		
		firstNumber.sendKeys("5");
		secondNumber.sendKeys("2");
		btGo.click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[normalize-space()='3']")));
		
        System.out.println("Résultat = " + result.getText());
	  
	  
	}

}
