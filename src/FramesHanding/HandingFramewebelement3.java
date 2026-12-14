package FramesHanding;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandingFramewebelement3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		
		driver.findElement(By.name("txtUserName")).sendKeys("Nagasai");
		driver.findElement(By.name("txtPassword")).sendKeys("Nagasai@67");
		driver.findElement(By.name("Submit")).click();
		
		
		driver.switchTo().frame(driver.findElement(By.id("rightMenu")));//going into frame based on WebElement
		
		WebElement dd= driver.findElement(By.id("loc_code"));
		
		driver.switchTo().defaultContent();//moves out of the frames
		
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Logout")).click();
		
		Thread.sleep(2000);
		
		System.out.println(driver.getTitle());
	}

}
