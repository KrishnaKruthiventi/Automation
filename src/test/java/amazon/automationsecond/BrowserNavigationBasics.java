package amazon.automationsecond;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserNavigationBasics {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
//		driver.get("https://testautomationcentral.com/demo/browser_navigation.html");
//		System.out.println("1. Navigated to: " + driver.getCurrentUrl());
//		System.out.println("Page Title: " + driver.getTitle());
//		
//		Thread.sleep(2000);
		
//		WebElement refreshTab = driver.findElement(By.xpath("//button[@data-target='refresh-tab']"));
//		refreshTab.click();
//		WebElement refreshPageBtn = driver.findElement(By.xpath("//button[@class='bg-yellow-500 text-white px-4 py-2 rounded']"));
//		refreshPageBtn.click();
		
//		driver.navigate().refresh();
//		System.out.println("2. Page refreshed");
//		
//		Thread.sleep(2000);
		
//		WebElement backTab = driver.findElement(By.xpath("//button[@data-target='back-tab']"));
//		backTab.click();
//		WebElement backPageBtn = driver.findElement(By.xpath("//button[@class='bg-blue-500 text-white px-4 py-2 rounded']"));
//		backPageBtn.click();
		
//		driver.navigate().back();
//		System.out.println("3. Navigated back to: " + driver.getCurrentUrl());
//		
//		Thread.sleep(2000);
		
//		WebElement forwardTab = driver.findElement(By.xpath("//button[@data-target='forward-tab']"));
//		forwardTab.click();
//		WebElement forwardPageBtn = driver.findElement(By.xpath("//button[@class='bg-green-500 text-white px-4 py-2 rounded']"));
//		forwardPageBtn.click();
		
//		driver.navigate().forward();
//		System.out.println("4. Navigated forward to: " + driver.getCurrentUrl());
//		
//		Thread.sleep(2000);
		
//		Navigation using url
		
//		driver.navigate().to("https://testautomationcentral.com/");
//		System.out.println("Navigated to: " + driver.getCurrentUrl());
//		
//		Thread.sleep(2000);
//		
//		driver.navigate().back();
//		System.out.println("Navigated back to: " + driver.getCurrentUrl());
//		
//		Thread.sleep(2000);
//		
//		driver.navigate().forward();
//		System.out.println("Navigated forward to: " + driver.getCurrentUrl());
//		
//		Thread.sleep(2000);
//		
//		driver.navigate().back();
//		System.out.println("Back to original: " + driver.getCurrentUrl());
//		
//		Thread.sleep(2000);
		
//		Navigation using javascript
		
		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.location.href = \'https://testautomationcentral.com/about/\'");
		Thread.sleep(2000);
		System.out.println("JavaScript navigation to: " + driver.getCurrentUrl());
		
//		driver.navigate().back();
//		Thread.sleep(2000);
//		System.out.println("Back to: " + driver.getCurrentUrl());
//		Thread.sleep(2000);
//		
//		driver.navigate().to("https://testautomationcentral.com/demo/browser_navigation.html?test=123");
//		Thread.sleep(2000);
//		System.out.println("Navigation with query params: " + driver.getCurrentUrl());
		
		System.out.println("Browser Info - Current URL:" + driver.getCurrentUrl());
		System.out.println(" Page Title: " + driver.getTitle());
		System.out.println("Page Source Length: " + driver.getPageSource().length() + " characters");
		
	}

}
