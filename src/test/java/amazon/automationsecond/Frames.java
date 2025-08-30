package amazon.automationsecond;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Frames {

	public static void main(String[] args) {
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationcentral.com/demo/frames_iframes.html");
		
		WebElement frameBtn = driver.findElement(By.xpath("//button[@data-target='frame-tab']"));
		frameBtn.click();
		
		WebElement iframe = driver.findElement(By.xpath("(//iframe[@class='w-full h-64 border'])[1]"));
		driver.switchTo().frame(iframe);
		WebElement header = driver.findElement(By.xpath("//h1"));
		System.out.println(header.getText());
		WebElement paragraph = driver.findElement(By.xpath("//p"));
		System.out.println(paragraph.getText());
		
		driver.switchTo().defaultContent();
		WebElement homeScreenTag = driver.findElement(By.xpath("//div[@id='frame-tab']/h3"));
		System.out.println(homeScreenTag.getText());
		
	}

}
