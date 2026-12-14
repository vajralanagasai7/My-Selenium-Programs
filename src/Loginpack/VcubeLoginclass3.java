package Loginpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VcubeLoginclass3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.setProperty("webdriver.chrome.driver", "D:\\\\myselenium\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
WebDriver driver =new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://testing.vcube.co.in/#/");


 	driver.findElement(By.name("identifier")).sendKeys("vajralanagasai7@gmail.com");
 	driver.findElement(By.name("password")).sendKeys("jz5pfm44");
 	driver.findElement(By.name("submit")).click();



	}

}
