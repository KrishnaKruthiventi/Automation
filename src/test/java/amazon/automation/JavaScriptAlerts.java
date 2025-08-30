package amazon.automation;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class JavaScriptAlerts {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Actions action = new Actions(driver);
		
		WebElement firstAlert = driver.findElement(By.xpath("//button[@onclick=\"jsAlert()\"]"));
		action.click(firstAlert).perform();
		
		Thread.sleep(2000);
		
		Alert alert = driver.switchTo().alert();
		alert.accept();
		
		WebElement secondAlert = driver.findElement(By.xpath("//button[@onclick=\"jsConfirm()\"]"));
		action.click(secondAlert).perform();
		
		Thread.sleep(2000);
		
		alert = driver.switchTo().alert();
		alert.accept();
		
		WebElement thirdAlert = driver.findElement(By.xpath("//button[@onclick=\"jsPrompt()\"]"));
		action.click(thirdAlert).perform();
		
		Thread.sleep(2000);
		
		alert = driver.switchTo().alert();
		alert.sendKeys("Hello");
		
		Thread.sleep(2000);
		alert.accept();
		
	}

}
