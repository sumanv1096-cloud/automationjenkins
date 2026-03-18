package seleniumpractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkbox {

	public static  void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("female")).click();
		
		//driver.findElement(By.id("female")).click();
		
		
		//selecting all checkbox
		List<WebElement> checkbox1=driver.findElements(By.className("form-group"));
		for(WebElement chk:checkbox1)
			
		{
			chk.click();
		    Thread.sleep(4000);
		}
		
		//}
	}
}
//div[@class='form-group']/label[text()='Days:']/div[@class='form-check form-check-inline']


