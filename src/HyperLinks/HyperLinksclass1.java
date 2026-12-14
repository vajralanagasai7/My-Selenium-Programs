package HyperLinks;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HyperLinksclass1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stu
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/myselenium/selenium%20elements/drive-download-20261016T111228Z-1-001/Hyper%20links.html");
		
		driver.getTitle();
		
		Thread.sleep(2000);
		driver.findElement(By.partialLinkText("The Rock Says")).click();
		System.out.println("The 1st page link open title is  "+driver.getTitle());
		Thread.sleep(2000);
		driver.navigate().back();
		
		driver.findElement(By.partialLinkText("T & J")).click();
		System.out.println("The 2nd liknk Title is :"+driver.getTitle());
		Thread.sleep(2000);
		driver.navigate().back();
		
		
		
		
		
	
		

		
		
	}

}
