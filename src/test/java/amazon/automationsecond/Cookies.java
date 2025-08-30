package amazon.automationsecond;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Cookies {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationcentral.com/demo/cookies.html");
		
//		WebElement setCookieBtn = driver.findElement(By.xpath("//button[@data-target='set-cookie-tab']"));
//		setCookieBtn.click();
//		
//		WebElement cookieBtn = driver.findElement(By.xpath("//button[@class='bg-blue-500 text-white px-4 py-2 rounded']"));
//		cookieBtn.click();
//		WebElement cookieconfirm = driver.findElement(By.id("set-cookie-message"));
//		System.out.println(cookieconfirm.getText());
//		
//		Thread.sleep(2000);
//		
//		WebElement getCookieBtn = driver.findElement(By.xpath("//button[@data-target='get-cookie-tab']"));
//		getCookieBtn.click();
//		
//		cookieBtn = driver.findElement(By.xpath("//button[@class='bg-green-500 text-white px-4 py-2 rounded']"));
//		cookieBtn.click();
//		WebElement cookieValue = driver.findElement(By.id("get-cookie-message"));
//		System.out.println(cookieValue.getText());
		
		System.out.println("1. Navigated to: " + driver.getCurrentUrl());
		System.out.println("Page Title: " + driver.getTitle());
		
		Thread.sleep(2000);
		
		Set<Cookie> cookies = driver.manage().getCookies();
		System.out.println("2. Initial cookies count: " + cookies.size());
		
		for(Cookie cookie : cookies) {
			System.out.println("Cookie: " + cookie.getName() + " = " + cookie.getValue());
		}
		
		Thread.sleep(2000);
		
		Cookie newCookie = new Cookie("test_cookie", "cookie_value_123");
		driver.manage().addCookie(newCookie);
		System.out.println("3. Added new cookie: " + newCookie.getName());
		
		Thread.sleep(2000);
		
		Cookie testCookie = driver.manage().getCookieNamed("test_cookie");
		if(testCookie != null) System.out.println("4. Retrieved cookie: " + testCookie.getName() + " = " + testCookie.getValue());
		
		Thread.sleep(2000);
		
		cookies = driver.manage().getCookies();
		System.out.println("5. Total cookies after adding : " + cookies.size());
		
		for(Cookie cookie : cookies) {
			System.out.println("Cookie: " + cookie.getName() + " = " + cookie.getValue());
		}
		
		Thread.sleep(2000);
		
		driver.manage().deleteCookieNamed("test_cookie");
		System.out.println("6. Deleted cookie: test_cookie");
		
		Thread.sleep(2000);
		
		testCookie = driver.manage().getCookieNamed("test_cookie");
		if(testCookie == null) System.out.println("7. Cookie 'test_cookie' successfully deleted");
		
		Thread.sleep(2000);
		
		driver.manage().deleteAllCookies();
		System.out.println("8. Deleted all cookies");
		
		Thread.sleep(1000);
		
		cookies = driver.manage().getCookies();
		System.out.println("9. Remaining cookies after deleteAll:" + cookies.size());
		
		Thread.sleep(2000);
		
		System.out.println("10. Testing cookie operations with page elements");
		
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		driver.manage().addCookie(new Cookie("session_id", "abc123xyz"));
		driver.manage().addCookie(new Cookie("user_preference", "dark_mode"));
		driver.manage().addCookie(new Cookie("language", "english"));
		
		System.out.println("Added 3 new cookies for demonstration");
		
		cookies = driver.manage().getCookies();
		System.out.println("Current cookies:" + cookies.size());
		for(Cookie cookie : cookies) {
			System.out.println(" " + cookie.getName() + " = " + cookie.getValue() + "(Domain: " + cookie.getDomain() + ")");
		}
		
		Thread.sleep(2000);
		
		Cookie sessionCode = driver.manage().getCookieNamed("session_id");
		if(sessionCode != null) {
			System.out.println("11. Cookie Properties: ");
			System.out.println("  Name: " + sessionCode.getName());
			System.out.println("  Value: " + sessionCode.getValue());
			System.out.println("  Domain: " + sessionCode.getDomain());
			System.out.println("  Path: " + sessionCode.getPath());
			System.out.println("  Expiry: " + sessionCode.getExpiry());
			System.out.println("  Is Secure: " + sessionCode.isSecure());
			System.out.println("  Is HTTP Only: " + sessionCode.isHttpOnly());
		}
		
		Thread.sleep(2000);
		
		System.out.println("12. Testing cookie persistance after navigation");
		
		driver.navigate().to("https://testautomationcentral.com/demo/");
		Thread.sleep(2000);
		
		cookies = driver.manage().getCookies();
		System.out.println("Cookies after navigation: " + cookies.size());
		
		driver.navigate().back();
		Thread.sleep(2000);
		
		cookies = driver.manage().getCookies();
		System.out.println("Cookies after navigating back: " + cookies.size());
	}

}
