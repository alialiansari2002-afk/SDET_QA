package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardnewWindow {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
		driver.manage().window().maximize();
		
		//Actions act = new Actions(driver);
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement body= driver.findElement(By.tagName("body"));
		body.sendKeys(Keys.CONTROL + "t");
		
		driver.quit();
		
		//act.keyDown(Keys.CONTROL).sendKeys("t").keyUp(Keys.CONTROL).perform();
		//Thread.sleep(1000);
		//driver.get("https://text-compare.com/");
		
		//driver.navigate().to("https://testautomationpractice.blogspot.com/");
		
		
		
		
		//WebElement onlinetraning=driver.findElement(By.xpath("//a[normalize-space()='Online Trainings']"));
		
		//act.keyDown(Keys.CONTROL).click(onlinetraning).keyUp(Keys.CONTROL).perform();
		

	}

}
