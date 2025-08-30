package amazon.automationsecond;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Checkboxes {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationcentral.com/demo/checkboxes.html");
		
		WebElement firstCheckBox = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
		WebElement thirdCheckBox = driver.findElement(By.xpath("(//input[@type='checkbox'])[3]"));
		WebElement styledSecondCheckBox = driver.findElement(By.xpath("(//input[@type='checkbox'])[5]"));
		WebElement styledThirdCheckBox = driver.findElement(By.xpath("(//input[@type='checkbox'])[6]"));
		
		
		firstCheckBox.click();
		thirdCheckBox.click();
		
		styledSecondCheckBox.click();
		styledThirdCheckBox.click();
		
	}

}
