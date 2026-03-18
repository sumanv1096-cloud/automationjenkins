package seleniumprctice1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autocomplete {



	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		Thread.sleep(4000);
	 driver.findElement(By.xpath("//input[@id='autocomplete']")).sendKeys("Ind");
	 Thread.sleep(4000);
	 List<WebElement> list=driver.findElements(By.xpath("//ul[@id='autocomplete']"));
	 Thread.sleep(4000);
	 System.out.println(list.size());
	                    

	
                 
	
		
	}
	

}
