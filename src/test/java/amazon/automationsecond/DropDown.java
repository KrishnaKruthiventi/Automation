package amazon.automationsecond;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DropDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://testautomationcentral.com/demo/dropdown.html");
		
		WebElement simpleDropDown = driver.findElement(By.xpath("//button[@data-target='simple-dropdown']"));
		simpleDropDown.click();
		
		WebElement optionsInSimple = driver.findElement(By.xpath("(//select[@class='form-select block w-full mt-1'])[1]"));
		optionsInSimple.click();
		WebElement optionSelectInSimple = driver.findElement(By.xpath("(//option[@value='option3'])[1]"));
		optionSelectInSimple.click();
		
		Thread.sleep(2000);
		
		WebElement styledDropDown = driver.findElement(By.xpath("//button[@data-target='styled-dropdown']"));
		styledDropDown.click();
		
		WebElement optionsInStyled = driver.findElement(By.xpath("(//select[@class='form-select block w-full mt-1 border-blue-500 text-blue-500'])"));
		optionsInStyled.click();
		WebElement optionSelectInStyled = driver.findElement(By.xpath("(//option[@value='option2'])[2]"));
		optionSelectInStyled.click();
		
		Thread.sleep(2000);
		
		WebElement multiSelectDropDown = driver.findElement(By.xpath("//button[@data-target='multi-select-dropdown']"));
		multiSelectDropDown.click();
		
		WebElement optionSelectInMultiSelect = driver.findElement(By.xpath("(//option[@value='option2'])[3]"));
		optionSelectInMultiSelect.click();
		
		Thread.sleep(2000);
		
		WebElement groupedDropDown = driver.findElement(By.xpath("//button[@data-target='grouped-dropdown']"));
		groupedDropDown.click();
		
		WebElement optionsInGrouped = driver.findElement(By.xpath("(//select[@class='form-select block w-full mt-1'])[2]"));
		optionsInGrouped.click();
		WebElement optionSelectInGrouped = driver.findElement(By.xpath("(//option[@value='option4'])[2]"));
		optionSelectInGrouped.click();
		
		Thread.sleep(2000);
		
		WebElement dependentDropDown = driver.findElement(By.xpath("//button[@data-target='dependent-dropdowns']"));
		dependentDropDown.click();
		
		WebElement parentElement = driver.findElement(By.id("parent-dropdown"));
		parentElement.click();
		WebElement parentInput = driver.findElement(By.xpath("//option[@value='fruit']"));
		parentInput.click();
		
		WebElement childElement = driver.findElement(By.id("child-dropdown"));
		childElement.click();
		
		Thread.sleep(2000);
		
		
		
		
		
		

	}

}
