package amazon.automation;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElement {

	public static void main(String[] args) {
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/hovers");
		
//		String mainWindow = driver.getWindowHandle();
//		
		
		Actions action = new Actions(driver);
		WebElement image = driver.findElement(By.xpath("(//img[@src='/img/avatar-blank.jpg'])[3]"));
		action.moveToElement(image).perform();
		
		WebElement link = driver.findElement(By.xpath("//a[@href=\"/users/3\"]"));
		link.click();
		
//		Set<String> allWindows = driver.getWindowHandles();
//		int size = allWindows.size();
//		System.out.println(size);
//		
//		for(String window: allWindows) {
//			if(!window.equals(mainWindow)) {
//				driver.switchTo().window(window);
//				break;
//			}
//		}
		
		WebElement header = driver.findElement(By.tagName("h1"));
		System.out.println(header.getText());
		
		
		
	}

}
