package Selectpack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectbyVisibleText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		
		driver.findElement(By.name("txtUserName")).sendKeys("Nagasai");
		driver.findElement(By.name("txtPassword")).sendKeys("Nagasai@67");
		driver.findElement(By.name("Submit")).click();
		
		driver.switchTo().frame(driver.findElement(By.id("rightMenu")));//webelement
		
	WebElement dd=	driver.findElement(By.name("loc_code"));
	Select s=new Select(dd);
	s.selectByVisibleText("Sub-Division");//based on the  VisibleText 
	
	List<WebElement>allds= dd.findElements(By.tagName("option"));
	System.out.println("The numbers of elements in Dropdown is "+allds.size());
		
		for(int a=0;a<allds.size();a++) {
			System.out.println(allds.get(a).getText());
			
		}
		
		
	}

}
