package amazon.automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CheckBox {

	public static void main(String[] args) {
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/checkboxes");
		
//		WebElement checkbox1 = driver.findElement(By.xpath("//form[@id=\"checkboxes\"]/input[1]"));
//		WebElement checkbox2 = driver.findElement(By.xpath("//form[@id=\"checkboxes\"]/input[2]"));
//		
//		if(!checkbox1.isSelected()) {
//			checkbox1.click();
//		}
//		
//		if(!checkbox2.isSelected()) {
//			checkbox2.click();
//		}
		
		List<WebElement> checkboxes = driver.findElements(By.xpath("//form[@id=\"checkboxes\"]/input"));
		
		if(!checkboxes.get(0).isSelected()) {
			checkboxes.get(0).click();
		}
		
		if(!checkboxes.get(1).isSelected()) {
			checkboxes.get(1).click();
		}
		
		
		driver.quit();
		
	}

}
