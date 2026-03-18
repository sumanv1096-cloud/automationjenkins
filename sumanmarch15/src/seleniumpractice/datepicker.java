package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class datepicker {

	

		// TODO Auto-generated method stub
		public static void main(String[] args) throws InterruptedException {

		    WebDriver driver = new ChromeDriver();
		    driver.get("https://demo.automationtesting.in/Datepicker.html");
		    driver.manage().window().maximize();

		    driver.findElement(By.id("datepicker1")).click();

		    String month = "May";
		    String year = "2026";

		    while(true)
		    {
		        String mon = driver.findElement(By.className("ui-datepicker-month")).getText();
		        String yr = driver.findElement(By.className("ui-datepicker-year")).getText();

		        if(mon.equals(month) && yr.equals(year))
		        {
		            break;
		        }

		        driver.findElement(By.cssSelector(".ui-datepicker-next")).click();
	}

}
}
