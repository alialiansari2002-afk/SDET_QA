package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutorDemo {

	public static void main(String[] args) {
		// jab locators, xpath se input na ho ya click na ho then use karte hai (Executescript) method
		
		WebDriver driver = new ChromeDriver();
		//ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
		
		WebElement inputbox = driver.findElement(By.xpath("//input[@id='input-firstname']"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value','Rustam')",inputbox);
		
		WebElement inputbox2 = driver.findElement(By.xpath("//input[@id='input-lastname']"));
		js.executeScript("arguments[0].setAttribute('value','ansari')",inputbox2);

	}

}
