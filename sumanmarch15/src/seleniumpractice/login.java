package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.id("name")).sendKeys("suman");
		driver.findElement(By.id("email")).sendKeys("sumanv1096@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("8167893456");
		driver.findElement(By.id("textarea")).sendKeys("nkn");
	}

}
