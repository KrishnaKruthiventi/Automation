package amazon.automationsecond;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TagsInput {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationcentral.com/demo/tags_input.html");
		
		WebElement tagsInputField = driver.findElement(By.id("tags-input"));
		
		List<String> inputs = new ArrayList<>();
		inputs.add("Hi");
		inputs.add("Hello");
		inputs.add("Bye");
		
		for(String input: inputs) {
			tagsInputField.sendKeys(input + Keys.ENTER);
			Thread.sleep(2000);
			
		}
		
		WebElement removeElement = driver.findElement(By.xpath("//ul/li[1]"));
		removeElement.click();
		
		
	}
}
