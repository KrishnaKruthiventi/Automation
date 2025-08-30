package amazon.automationsecond;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ImplicitWaitAndExplicitWait {
	
	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); // implicitly waiting
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // explicitly waiting wait variable
		
		driver.get("https://testautomationcentral.com/demo/dynamic_loading.html");
		
		WebElement startLoadingContent = driver.findElement(By.xpath("//div[@id='start-loading-tab']/button"));
		startLoadingContent.click();
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class='spinner']"))); // explicitly waiting
		
		WebElement loadedContent = driver.findElement(By.id("loading-content"));
		
		System.out.println(loadedContent.getText());
		
		
	}
}
