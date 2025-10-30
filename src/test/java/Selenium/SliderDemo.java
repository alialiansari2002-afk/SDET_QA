package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		Actions act = new Actions(driver);
		
		WebElement Minslider=driver.findElement(By.xpath("//div[@id='HTML7']//span[1]"));
		
		System.out.println("location of slider: "+ Minslider.getLocation());	//(890, 2019)
		
		act.dragAndDropBy(Minslider, 1390, 2029).perform();
		
		System.out.println("location of minslider: "+ Minslider.getLocation());
		

	}

}
