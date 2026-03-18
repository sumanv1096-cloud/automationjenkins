package seleniumpractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class pagination {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://practice.expandtesting.com/dynamic-pagination-table");
		driver.manage().window().maximize();

		List<WebElement> pages = driver.findElements(By.xpath("//ul[@class='pagination']//a"));

		for(int i=0;i<pages.size();i++) {

		    pages = driver.findElements(By.xpath("//ul[@class='pagination']//a"));
		    Thread.sleep(2000);
		    pages.get(i).click();

		    Thread.sleep(2000);
	    }
	}


}
