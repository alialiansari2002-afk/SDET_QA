package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	public static void main(String[] args) {
		
		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//Method-1 with sendkeys
		//driver.findElement(By.id("datepicker")).sendKeys("09/25/2025");	//Date Picker 1 (mm/dd/yyyy)
		
		//Method-2 using date picker
		
		//expected date
		String year ="2023";
		String month ="June";
		String date = "24";
		
		driver.findElement(By.id("datepicker")).click();
		
		
		while(true) {
			String ActualMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String ActualYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			//String Actualdate=driver.findElement(By.xpath("(//td[@data-handler='selectDay'])[1]")).getText();
			
			if(ActualMonth.equals(month) && ActualYear.equals(year)) {
				break;
				
			}
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();	// previous
			//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click(); //next
			
			
		}
		//driver.findElement(By.xpath("(//td[@data-handler='selectDay'])[1]")).click();
		

	}

}
