package amazon.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class HorizontalSlider {

	public static void main(String[] args) {
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/horizontal_slider");
		
		WebElement slider = driver.findElement(By.xpath("//input[@type='range']"));
		
		Actions action = new Actions(driver);
		action.dragAndDropBy(slider, 80, 0).perform();

	}

}
