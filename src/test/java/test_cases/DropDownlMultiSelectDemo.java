package test_cases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownlMultiSelectDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		String url = "https://qatraining.fr/pages/features/dropdown.html";
		driver.get(url);
		driver.manage().window().maximize();
		

		WebElement multiSelectMenu = driver.findElement(By.id("multiselect-dropdown"));

		// create a select object
		Select multiSelect = new Select(multiSelectMenu);

		// check if the select element supports multiple selections
		if (multiSelect.isMultiple()) {
			int[] indices = { 1, 2, 3 };

			for (int index : indices) {
				multiSelect.selectByIndex(index);
			}

			// deselect the 3rd option
			//multiSelect.deselectByIndex(2);

		}

	}
}
