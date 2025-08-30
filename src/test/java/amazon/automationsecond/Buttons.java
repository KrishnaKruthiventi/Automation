package amazon.automationsecond;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Buttons {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationcentral.com/demo/buttons.html");
		
		WebElement basicButton = driver.findElement(By.xpath("//button[@data-target='basic-button']"));
		basicButton.click();
		
		WebElement basicButtonInsideButton = driver.findElement(By.xpath("//button[@class='bg-blue-500 text-white px-4 py-2 rounded']"));
		basicButtonInsideButton.click();
		WebElement basicPara = driver.findElement(By.id("basic-message"));
		System.out.println(basicPara.getText());
		
		Thread.sleep(2000);
		
		WebElement submitButton = driver.findElement(By.xpath("//button[@data-target='submit-button']"));
		submitButton.click();
		
		WebElement submitButtonInsideButton = driver.findElement(By.xpath("//button[@class='bg-green-500 text-white px-4 py-2 rounded']"));
		submitButtonInsideButton.click();
		WebElement submitPara = driver.findElement(By.id("submit-message"));
		System.out.println(submitPara.getText());
		
		Thread.sleep(2000);
		
		WebElement resetButton = driver.findElement(By.xpath("//button[@data-target='reset-button']"));
		resetButton.click();
		
		WebElement resetButtonInsideButton = driver.findElement(By.xpath("//button[@class='bg-yellow-500 text-white px-4 py-2 rounded']"));
		resetButtonInsideButton.click();
		WebElement resetPara = driver.findElement(By.id("reset-message"));
		System.out.println(resetPara.getText());
		
		Thread.sleep(2000);
		
		WebElement iconButton = driver.findElement(By.xpath("//button[@data-target='icon-button']"));
		iconButton.click();
		
		WebElement iconButtonInsideButton = driver.findElement(By.xpath("//button[@class='bg-purple-500 text-white px-4 py-2 rounded flex items-center']"));
		iconButtonInsideButton.click();
		WebElement iconPara = driver.findElement(By.id("icon-message"));
		System.out.println(iconPara.getText());
		
		Thread.sleep(2000);
		
		WebElement disabledButton = driver.findElement(By.xpath("//button[@data-target='disabled-button']"));
		disabledButton.click();
		
		WebElement disabledButtonInsideButton = driver.findElement(By.xpath("//button[@class='bg-gray-500 text-white px-4 py-2 rounded']"));
		disabledButtonInsideButton.click();
		WebElement disablePara = driver.findElement(By.id("disabled-message"));
		System.out.println(disablePara.getText());

	}

}
