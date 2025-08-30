package amazon.automationsecond;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TextBox {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationcentral.com/demo/textboxes.html");
		
		WebElement simpleTextBox = driver.findElement(By.xpath("//button[@data-target='simple-textbox']"));
		simpleTextBox.click();
		
		WebElement simpleTextBoxInput = driver.findElement(By.xpath("//input[@placeholder='Enter text']"));
		simpleTextBoxInput.sendKeys("Simple Text");
		
		Thread.sleep(2000);
		
		WebElement placeHolderTextBox = driver.findElement(By.xpath("//button[@data-target='placeholder-textbox']"));
		placeHolderTextBox.click();
		
		WebElement placeHolderTextBoxInput = driver.findElement(By.xpath("//input[@placeholder='Placeholder text']"));
		placeHolderTextBoxInput.sendKeys("Place holder Text");
		
		Thread.sleep(2000);
		
		WebElement passwordTextBox = driver.findElement(By.xpath("//button[@data-target='password-textbox']"));
		passwordTextBox.click();
		
		WebElement passwordTextBoxInput = driver.findElement(By.xpath("//input[@placeholder='Enter password']"));
		passwordTextBoxInput.sendKeys("password");
		
		Thread.sleep(2000);
		
		WebElement textAreaTextBox = driver.findElement(By.xpath("//button[@data-target='text-area']"));
		textAreaTextBox.click();
		
		WebElement textAreaTextBoxInput = driver.findElement(By.xpath("//textarea[@placeholder='Enter detailed text']"));
		textAreaTextBoxInput.sendKeys("This is text area test box");
		
		Thread.sleep(2000);
		
		WebElement readOnlyTextBox = driver.findElement(By.xpath("//button[@data-target='readonly-textbox']"));
		readOnlyTextBox.click();
		
		WebElement readOnlyBoxInput = driver.findElement(By.xpath("//input[@value='Read-only text']"));
		System.out.println(readOnlyBoxInput.getAttribute("value"));
		
		Thread.sleep(2000);
		
		WebElement disabledTextBox = driver.findElement(By.xpath("//button[@data-target='disabled-textbox']"));
		disabledTextBox.click();
		
		WebElement disabledBoxInput = driver.findElement(By.xpath("//input[@value='Disabled text']"));
		System.out.println(disabledBoxInput.getAttribute("value"));
	}

}
