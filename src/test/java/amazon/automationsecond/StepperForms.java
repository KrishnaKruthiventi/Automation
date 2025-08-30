package amazon.automationsecond;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class StepperForms {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationcentral.com/demo/stepper_forms.html");
		
		WebElement name = driver.findElement(By.xpath("//input[@placeholder='Enter your name']"));
		name.sendKeys("Yoyo");
		Thread.sleep(2000);
		WebElement submitBtn = driver.findElement(By.xpath("(//button[@class='btn-next btn-blue'])[1]"));
		submitBtn.click(); 
		
		WebElement email = driver.findElement(By.xpath("//input[@placeholder='Enter your email']"));
		email.sendKeys("yoyo@gmail.com");
		Thread.sleep(2000);
		WebElement emailSubmitBtn = driver.findElement(By.xpath("(//button[@class='btn-next btn-blue'])[2]"));
		emailSubmitBtn.click();
		
		WebElement finalSubBtn = driver.findElement(By.xpath("//button[@class='btn-submit btn-green']"));
		finalSubBtn.click();
		
		Alert alert = driver.switchTo().alert();
		Thread.sleep(2000);
		alert.accept();
	}
}
