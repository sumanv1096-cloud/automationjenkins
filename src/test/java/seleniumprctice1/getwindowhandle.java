package seleniumprctice1;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getwindowhandle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		String Parentwindow=driver.getWindowHandle();
		driver.findElement(By.xpath("//button[@id='openwindow']")).click();
		Thread.sleep(3000);
		Set<String> allwindow=driver.getWindowHandles();
		
		for(String window: allwindow) {
			if(!window.equals(Parentwindow)) {
				System.out.println(driver.switchTo().window(window).getTitle());
				driver.manage().window().maximize();
		
			}
		}
	}

}
