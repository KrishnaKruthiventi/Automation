package amazon.automationsecond;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationcentral.com/demo/alerts.html");
		
		WebElement alertBtn = driver.findElement(By.xpath("//button[@data-target='alert-tab']"));
		alertBtn.click();
		
		WebElement insideAlertBtn = driver.findElement(By.xpath("//button[@class='bg-blue-500 text-white px-4 py-2 rounded']"));
		insideAlertBtn.click();
		Alert alert = driver.switchTo().alert();
		alert.accept();
		WebElement alertMsg = driver.findElement(By.id("alert-message"));
		System.out.println(alertMsg.getText());
		
		Thread.sleep(2000);
		
		WebElement promptBtn = driver.findElement(By.xpath("//button[@data-target='prompt-tab']"));
		promptBtn.click(); 
		
		WebElement insidePromptBtn = driver.findElement(By.xpath("//button[@class='bg-green-500 text-white px-4 py-2 rounded']"));
		insidePromptBtn.click();
		alert = driver.switchTo().alert();
		alert.sendKeys("I am inside Alert");
		alert.accept();
		alertMsg = driver.findElement(By.id("prompt-message"));
		System.out.println(alertMsg.getText());
		
		Thread.sleep(2000);

		WebElement confirmBtn = driver.findElement(By.xpath("//button[@data-target='confirm-tab']"));
		confirmBtn.click(); 
		
		WebElement insideConfirmBtn = driver.findElement(By.xpath("//button[@class='bg-yellow-500 text-white px-4 py-2 rounded']"));
		insideConfirmBtn.click();
		alert = driver.switchTo().alert();
		alert.accept();
		alertMsg = driver.findElement(By.id("confirm-message"));
		System.out.println(alertMsg.getText());
	}

}
