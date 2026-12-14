package Alertspasck;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertsclass2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/myselenium/selenium%20elements/drive-download-20261016T111228Z-1-001/AlertsOkCancel.html");
		
		driver.findElement(By.xpath("/html/body/button")).click();
		
		Thread.sleep(2000);
		
		Alert a= driver.switchTo().alert();// creating the alert reference bz Alert is an a interface
	System.out.println(a.getText());// getting the alert inside text 
		Thread.sleep(1000);
		
	//	a.accept();//pressing the ok in alert pop up
		a.dismiss();// pressing the cancel 
		//Thread.sleep(1000);
	//System.out.println(a.getText());
		
driver.close();
	}

}
