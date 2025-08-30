package amazon.automationsecond;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverActions {
	
	public static void main(String[] args) {
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/hovers");
		
		
		WebElement img = driver.findElement(By.xpath("(//img[@src='/img/avatar-blank.jpg'])[1]"));
		
		Actions action = new Actions(driver);
		action.moveToElement(img).perform();
		
		WebElement userLink = driver.findElement(By.xpath("//a[@href='/users/1']"));
		userLink.click();
		WebElement user = driver.findElement(By.tagName("h1"));
		System.out.println(user.getText());
		
	}
}
