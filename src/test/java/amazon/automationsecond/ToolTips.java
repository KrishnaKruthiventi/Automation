package amazon.automationsecond;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class ToolTips {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver  = new FirefoxDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationcentral.com/demo/tool_tips.html");
		
		WebElement hoverBtn = driver.findElement(By.id("tool-tip-button"));
		
		Actions action = new Actions(driver);
		
		action.moveToElement(hoverBtn).perform();
		Thread.sleep(2000);
		
		System.out.println(hoverBtn.getAttribute("title"));
		
		driver.quit();
	}
}
