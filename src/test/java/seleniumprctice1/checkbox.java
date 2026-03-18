package seleniumprctice1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkbox {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		List<WebElement> chb= driver.findElements(By.xpath("//div[@id='checkbox-example']"));
		 
		for( WebElement check: chb)
		{
			Thread.sleep(4000);
			check.click();
		}
		
		
		
		
		
		
		
	}

}
