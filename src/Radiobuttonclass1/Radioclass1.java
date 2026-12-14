package Radiobuttonclass1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radioclass1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stu
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/myselenium/selenium%20elements/drive-download-20261016T111228Z-1-001/Gender%20Radio%20%20Button%20-%20Copy.html");
		
		
		driver.findElement(By.xpath("/html/body/form/input[1]")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/form/input[2]")).click();
		driver.quit();
		
	}
}