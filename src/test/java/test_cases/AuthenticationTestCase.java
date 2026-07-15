package test_cases;

import java.time.Duration;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AuthenticationTestCase {

	public static void main(String[] args) throws InterruptedException {

		//open chrome browser 
		WebDriver driver = new ChromeDriver();
		
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		//open URL app 
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//maximize browser
		driver.manage().window().maximize();
		
		//wait 2sec
		Thread.sleep(10);
		
		//fill username
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys("Admin");

		//fill password
		driver.findElement(By.name("password")).clear();
		driver.findElement(By.name("password")).sendKeys("admin123");

		//click on login
		//driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		
		//click on login using explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20)); 
		WebElement btnLogin;
		btnLogin = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type=\"submit\"]")));	
        btnLogin.click(); 
		
		//validate home page
		String homePage = driver.findElement(By.xpath("//a[@class='oxd-main-menu-item active']")).getText();
		Assertions.assertEquals(homePage, "Dashboard");

		//kill session
		driver.quit();
		
	}

}
