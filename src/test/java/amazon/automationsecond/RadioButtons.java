package amazon.automationsecond;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RadioButtons {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationcentral.com/demo/radiobuttons.html");
		
		WebElement secondRadio = driver.findElement(By.xpath("(//input[@type='radio'])[2]"));
		WebElement thirdStyledRadio = driver.findElement(By.xpath("(//input[@type='radio'])[6]"));
		
		secondRadio.click();
		thirdStyledRadio.click();
	}

}
