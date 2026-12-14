package Loginpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Loginclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\HP\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe");
WebDriver driver =new ChromeDriver();
driver.manage().window().maximize();
driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
WebElement A= driver.findElement(By.name("txtUserName"));
A.sendKeys("Nagasai");

WebElement d= driver.findElement(By.name("txtPassword"));
d.sendKeys("Nagasai@67");
WebElement g=driver.findElement(By.name("Submit"));
g.click();



	}

}
