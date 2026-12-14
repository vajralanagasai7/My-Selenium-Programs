package KeyBoardactionspack;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardclass1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
	
		Actions a= new Actions(driver);
		Thread.sleep(2000);
		driver.findElement(By.name("txtUserName")).sendKeys("Nagasai");
		
		Thread.sleep(2000);
		
		a.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		Thread.sleep(2000);
		
		driver.findElement(By.name("txtPassword")).sendKeys("Nagasai@67");
		
		Thread.sleep(1000);
		
		a.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		Thread.sleep(1000);
		
		a.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		
		
		//driver.findElement(By.name("Submit")).click();
		Thread.sleep(2000);
		
		driver.close();

		
	}

}
