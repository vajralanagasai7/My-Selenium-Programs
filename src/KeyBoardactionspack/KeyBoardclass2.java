package KeyBoardactionspack;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardclass2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/webhp?authuser=1");
		
	
		Actions a= new Actions(driver);
		Thread.sleep(2000);
		driver.findElement(By.id("ti6dpd")).sendKeys("I want to learn the selenium in 40 days");
		
		Thread.sleep(1000);
		//here key down means pressing the key in keyboard
		//here key up means relishing  the key the keyboard
		
		a.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		Thread.sleep(1000);
		a.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		Thread.sleep(1000);
		a.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		//which key we wand to press that key we have to write that key name 
		Thread.sleep(1000);
		a.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		Thread.sleep(1000);
		a.keyDown(Keys.BACK_SPACE).keyUp(Keys.BACK_SPACE).perform();
		Thread.sleep(1000);
		//here we handing the 2 keys at a same time like selecting the all in keyboard we know how to select the all in keyboard 
		//control + a press means that can select the all data or the text 
		//in selenium we can access only 2 keys at a time 
		a.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		System.out.println("The all text was selected seccessfully");
		Thread.sleep(2000);
		
		//now deleting the text
		
		a.keyDown(Keys.DELETE).keyUp(Keys.DELETE).perform();
		System.out.println(" the all the text was deleted seccessfully ");
		
		
		
		

		
	}

}
