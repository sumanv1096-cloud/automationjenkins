package seleniumprctice1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class selectclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 WebElement Sle=driver.findElement(By.id("dropdown-class-example"));
		Select s=new Select(Sle);
		//s.selectByIndex(1);
		//s.selectByValue("option2");
		s.selectByVisibleText("Option3");
		
		
		
	}

}
