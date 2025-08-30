package amazon.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/dropdown");
		
//		WebElement dropdown = driver.findElement(By.xpath("//select[@id=\"dropdown\"]"));
//		dropdown.click();
//		
//		WebElement option = driver.findElement(By.xpath("//select[@id=\"dropdown\"]/option[3]"));
//		option.click();
//		System.out.println("Selected Option: " + option.getText());
//		
		
		WebElement dropdown = driver.findElement(By.xpath("//select[@id=\"dropdown\"]"));
		Select select = new Select(dropdown);
		
		select.selectByIndex(1);
		Thread.sleep(2000);
		select.selectByIndex(2);
		Thread.sleep(2000);
		select.selectByValue("1");
		Thread.sleep(2000);
		select.selectByValue("2");
		Thread.sleep(2000);
		select.selectByVisibleText("Option 1");
		Thread.sleep(2000);
		select.selectByVisibleText("Option 2");
		Thread.sleep(2000);
		
		driver.quit();
	}

}
