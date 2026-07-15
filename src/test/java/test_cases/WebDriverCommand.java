package test_cases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverCommand {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/login.html";
		driver.get(url);
		driver.manage().window().maximize();
		
		String titlePage = driver.getTitle();
		int lenghtTitle = titlePage.length();
		System.out.println("The title of the page is :  "+ titlePage);
		System.out.println("The lenght of the title is :  "+ lenghtTitle);
		
		String actualURL = driver.getCurrentUrl();
		if(actualURL.equals(url)) {
		System.out.println("verification is successfull - the correct url is opened");
		}
		
		else {
		System.out.println("verification is failed - an incorrect url is opened");
		
		}
		
		String pageSource = driver.getPageSource();
		int lenghtSource = pageSource.length();
		System.out.println("The lenght of the source page is :  "+ lenghtSource);
		
		

	}
		
	}


