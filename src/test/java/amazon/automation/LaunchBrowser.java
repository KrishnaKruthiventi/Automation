package amazon.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchBrowser {

	public static void main(String[] args) {
	
		WebDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/login");
		
		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));
		
		username.sendKeys("tomsmith");
		password.sendKeys("SuperSecretPassword!");
		
		WebElement button = driver.findElement(By.className("radius"));
		button.click();
		WebElement message = driver.findElement(By.id("flash"));
		System.out.println(message.getText());
		System.out.println("Color: " + message.getCssValue("color"));
		
		WebElement button2 = driver.findElement(By.className("icon-signout"));
		button2.click();
		
		WebElement message2 = driver.findElement(By.id("flash"));
		System.out.println(message2.getText());
		System.out.println("Background-color: " + message2.getCssValue("background-color"));
		
		driver.quit();
	}

}
