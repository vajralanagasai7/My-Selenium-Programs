package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionxlass1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		Thread.sleep(2000);
		
		driver.findElement(By.name("txtUserName")).sendKeys("Nagasai");
	 	driver.findElement(By.name("txtPassword")).sendKeys("Nagasai@67");
	 	driver.findElement(By.name("Submit")).click();
	 	
		
		
		Actions a=  new Actions(driver);
		
		
		
		WebElement w= driver.findElement(By.id("admin"));
		
		a.moveToElement(w).perform();
		
		
	}

}
