package amazon.automationsecond;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class HorizontalSlider {
	
	public static void main(String[] args) {
		 
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationcentral.com/demo/slider_controls.html");
		
		WebElement slider = driver.findElement(By.id("slider"));
		Actions action = new Actions(driver);
		
		action.clickAndHold(slider).moveByOffset(78, 0).release().perform();
//		action.dragAndDropBy(slider, 75, 0).perform();
	}
}
