package amazon.automationsecond;

import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;


public class Links {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationcentral.com/demo/links.html");
		
		WebElement basicLink = driver.findElement(By.xpath("//button[@data-target='basic-link']"));
		basicLink.click();
		
		WebElement linkinBasicLink = driver.findElement(By.xpath("(//a[@class='text-blue-500 hover:underline'])[1]"));
		linkinBasicLink.click();
		WebElement parainBasicLink = driver.findElement(By.id("basic-message"));
		System.out.println(parainBasicLink.getText());
		
		Thread.sleep(2000);
		
		WebElement externalLink = driver.findElement(By.xpath("//button[@data-target='external-link']"));
		externalLink.click();
		
		WebElement linkinExternalLink = driver.findElement(By.xpath("(//a[@class='text-blue-500 hover:underline'])[2]"));
		linkinExternalLink.click();
		
		String mainWindow = driver.getWindowHandle();
		Set<String> allWindows = driver.getWindowHandles();
		
		for(String window: allWindows) {
			if(!window.equals(mainWindow)) {
				driver.switchTo().window(window);
				Thread.sleep(2000);
				driver.close();
				driver.switchTo().window(mainWindow);
				break;
			}
		}
		
		Thread.sleep(2000);
		WebElement parainExternalLink = driver.findElement(By.id("external-message"));
		System.out.println(parainExternalLink.getText());
		
		Thread.sleep(2000);
		
		WebElement anchorLink = driver.findElement(By.xpath("//button[@data-target='anchor-link']"));
		anchorLink.click();
		
		WebElement linkinAnchorLink = driver.findElement(By.xpath("(//a[@class='text-blue-500 hover:underline'])[3]"));
		linkinAnchorLink.click();
//		WebElement parainAnchorLink = driver.findElement(By.id("anchor-message"));
//		System.out.println(parainAnchorLink.getText());
		
		Thread.sleep(5000);
		
		WebElement mailLink = driver.findElement(By.xpath("//button[@data-target='mailto-link']"));
		mailLink.click();
		
		WebElement linkinMailLink = driver.findElement(By.xpath("(//a[@class='text-blue-500 hover:underline'])[4]"));
		linkinMailLink.click();
		WebElement parainMailLink = driver.findElement(By.id("mailto-message"));
		System.out.println(parainMailLink.getText());
		
		Thread.sleep(2000);
		
		WebElement phoneLink = driver.findElement(By.xpath("//button[@data-target='phone-link']"));
		phoneLink.click();
		
		WebElement linkinPhoneLink = driver.findElement(By.xpath("(//a[@class='text-blue-500 hover:underline'])[5]"));
		linkinPhoneLink.click();
		
		Thread.sleep(1000);
		Alert alert = driver.switchTo().alert();
		alert.dismiss();
		Thread.sleep(2000);
		WebElement parainPhoneLink = driver.findElement(By.id("phone-message"));
		System.out.println(parainPhoneLink.getText());
		
		Thread.sleep(2000);
	}

}
