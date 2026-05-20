package testNgObjectPackage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ObjectClass {
	WebDriver driver;
	WebDriverWait wait;
	@BeforeTest
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.bookswagon.com/");
		wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		System.out.println("waiting here ... ");
	}
	
	@Test(priority = 1)
	public void testCase() {
		driver.findElement(By.xpath("//input[@id='inputbar']")).sendKeys("Selenium Webdriver");
		wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		driver.findElement(By.xpath("//input[@type='button']")).click();
		wait = new WebDriverWait(driver, Duration.ofSeconds(4));
		
		
		
		//Check the number of search results displayed are greater than 10.
		List<WebElement> list = driver.findElements(By.xpath("//div[@class='list-view-books']"));
		int num = list.size();
		if(num > 10) {
			System.out.println("search results displayed are greater than 10.");
		}else {
			System.out.println("search results displayed are not greater than 10.");
			return;
		}
		
		//
		wait = new WebDriverWait(driver, Duration.ofSeconds(4));
		WebElement element = driver.findElement(By.xpath("/html/body/form/div[11]/div[1]/div[2]/div[1]/div[2]/div/div[3]/select"));
		Select se = new Select(element);
		se.selectByVisibleText("Price - Low to High");
		
		
	}
	
	//Get the name and price of first 5 displayed results and print.
	@Test(priority = 2)
	public void getBooks() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		List<WebElement> list = driver.findElements(By.xpath("//div[@class='list-view-books']"));
		
		System.out.println("Count of result : "+ list.size());
   
         driver.findElement(By.xpath("//*[@id=\"listSearchResult\"]/div[2]/div[3]/div[1]/a"));
                 
         for(int i=1;i<6;i++)
           {
              String name=  driver.findElement(By.xpath("//*[@id=\"listSearchResult\"]/div["+i+"]/div[3]/div[1]/a")).getText();
              System.out.println(name);
                	 
                	 
              String price=driver.findElement(By.xpath("//*[@id=\"listSearchResult\"]/div["+i+"]/div[3]/div[5]/div[1]/div")).getText();
              System.out.println(price);
              System.out.println();
                	               
          } 
	}
	
	//Close the browser.
	@AfterTest
	public void closeBrowser() {
		driver.close();
	}
}
