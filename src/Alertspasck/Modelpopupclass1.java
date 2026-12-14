package Alertspasck;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Modelpopupclass1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/myselenium/selenium%20elements/drive-download-20261016T111228Z-1-001/Model%20Popup.html");
		Thread.sleep(2000);
		driver.findElement(By.id("Modal")).click();
		
		Thread.sleep(2000);
		
		WebElement a= driver.switchTo().activeElement();// switch to the model pop up
		System.out.println(a.getText());
		Thread.sleep(2000);
		driver.findElement(By.className("close")).click();
		
	
//driver.close();
	}

}
