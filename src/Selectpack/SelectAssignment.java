package Selectpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectAssignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		
		driver.findElement(By.name("txtUserName")).sendKeys("Nagasai");
		driver.findElement(By.name("txtPassword")).sendKeys("Nagasai@67");
		driver.findElement(By.name("Submit")).click();
		
		
		driver.switchTo().frame("rightMenu");//going into frame based on value 
		
		WebElement dd= driver.findElement(By.id("loc_code"));
		
		Select s= new Select(dd);
		Thread.sleep(2000);
		s.selectByVisibleText("-Select-");
		Thread.sleep(2000);
		
		s.selectByIndex(1);
		Thread.sleep(2000);
		s.selectByVisibleText("-Select-");
		Thread.sleep(2000);
		
		s.selectByIndex(2);
		Thread.sleep(2000);
		s.selectByVisibleText("-Select-");
		Thread.sleep(2000);
		
		s.selectByIndex(3);
		Thread.sleep(2000);
		s.selectByVisibleText("-Select-");
		Thread.sleep(2000);
		
		s.selectByIndex(4);
		Thread.sleep(2000);
		s.selectByVisibleText("-Select-");
		Thread.sleep(2000);
		
		s.selectByIndex(5);
		Thread.sleep(2000);
		s.selectByVisibleText("-Select-");
		Thread.sleep(2000);
		
		s.selectByIndex(6);
		Thread.sleep(2000);
		s.selectByVisibleText("-Select-");
		Thread.sleep(2000);
		
		s.selectByIndex(7);
		Thread.sleep(2000);
		s.selectByVisibleText("-Select-");
		Thread.sleep(2000);
		
		s.selectByIndex(8);
		Thread.sleep(2000);
		s.selectByVisibleText("-Select-");
		
		
		
	}

}
