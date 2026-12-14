package Roboclasspack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Robotautnclass {

	

		public static void main(String[] args) throws InterruptedException, AWTException {
			// TODO Auto-generated method stub
			System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://the-internet.herokuapp.com/basic_auth");

	
				Thread.sleep(2000);
				
				//to past the data we use the key board action in web applications in the window application we use the ROBOT CLASS
				//creating the ROBOT Class 
				
				Robot r=new Robot();
				r.keyPress(KeyEvent.VK_A);//in key board class we use key down key up in this we use key press, release,keyevents vk key name 
				r.keyPress(KeyEvent.VK_D);
				r.keyPress(KeyEvent.VK_M);//in key board class we use key down key up in this we use key press, release,keyevents vk key name 
				r.keyPress(KeyEvent.VK_I);
				r.keyPress(KeyEvent.VK_N);
				
				
				r.keyRelease(KeyEvent.VK_A);
				r.keyRelease(KeyEvent.VK_D);
				r.keyRelease(KeyEvent.VK_M);
				r.keyRelease(KeyEvent.VK_I);
				r.keyRelease(KeyEvent.VK_N);
Thread.sleep(1000);
				
				r.keyPress(KeyEvent.VK_TAB);
				r.keyRelease(KeyEvent.VK_TAB);
				Thread.sleep(1000);	
				r.keyPress(KeyEvent.VK_A);//in key board class we use key down key up in this we use key press, release,keyevents vk key name 
				r.keyPress(KeyEvent.VK_D);
				r.keyPress(KeyEvent.VK_M);//in key board class we use key down key up in this we use key press, release,keyevents vk key name 
				r.keyPress(KeyEvent.VK_I);
				r.keyPress(KeyEvent.VK_N);
				
				
				r.keyRelease(KeyEvent.VK_A);
				r.keyRelease(KeyEvent.VK_D);
				r.keyRelease(KeyEvent.VK_M);
				r.keyRelease(KeyEvent.VK_I);
				r.keyRelease(KeyEvent.VK_N);
Thread.sleep(1000);
				
			
				
			

				r.keyPress(KeyEvent.VK_ENTER);
				r.keyRelease(KeyEvent.VK_ENTER);
				
			
				
		}

}
