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

public class Robotassinment1 {

	

		public static void main(String[] args) throws InterruptedException, AWTException {
			// TODO Auto-generated method stub
			System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");

		
			Thread.sleep(1000);
			 	driver.findElement(By.name("txtUserName")).sendKeys("Nagasai");
			 	Thread.sleep(1000);
			 	driver.findElement(By.name("txtPassword")).sendKeys("Nagasai@67");
			 	Thread.sleep(1000);
			 	driver.findElement(By.name("Submit")).click();
			 	Thread.sleep(2000);
			 	
			 	Actions a =new Actions(driver);
			 	
				WebElement w= driver.findElement(By.xpath("//*[@id=\"pim\"]/a/span"));//mouse hover in web element
				
				a.moveToElement(w).perform();
				driver.findElement(By.xpath("//*[@id=\"pim\"]/ul/li[2]/a/span")).click();//after mouse hover click the web element
				Thread.sleep(1000);
				
				driver.switchTo().frame(driver.findElement(By.id("rightMenu")));//going inside of the frame to accuses web elements
			 	
			    driver.findElement(By.id("txtEmployeeId")).clear();//clearing the already existed text 
			  
				Thread.sleep(1000);
				driver.findElement(By.name("txtEmployeeId")).sendKeys("54367");//adding the data 
				Thread.sleep(1000);
				driver.findElement(By.name("txtEmpLastName")).sendKeys("sai");
				
				
				driver.findElement(By.name("txtEmpFirstName")).sendKeys("shiva");
				
				driver.findElement(By.name("txtEmpMiddleName")).sendKeys("krishna");
			
				driver.findElement(By.name("txtEmpNickName")).sendKeys("shiv");
		
				a.moveToElement(driver.findElement(By.id("photofile"))).click().perform();
				
				// in this i need too add an a employee in the application in this i have to upload the photo to the employee 
				//in selenium we can't accuses windows base application so we use ROBOT class to accuses the windows base application
				//to that we have the 3 challenges in this 
				//Challenge 1
				//copy the location from the file in LOCAL disk (ctrl+c) so we use String selection class 
				
				StringSelection ss= new StringSelection("C:\\Users\\HP\\Desktop\\639415.jpg");// here i not copy the image i just tell the location of the file 
				//we have use the toolkit to copy the image 
				Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);// this line can copy the location 
				
				//challenge 2
				//past the location in filename text box (ctrl+v)
				
				Thread.sleep(2000);
				
				//to past the data we use the key board action in web applications in the window application we use the ROBOT CLASS
				//creating the ROBOT Class 
				
				Robot r=new Robot();
				r.keyPress(KeyEvent.VK_CONTROL);//in key board class we use key down key up in this we use key press, release,keyevents vk key name 
				r.keyPress(KeyEvent.VK_V);
				r.keyRelease(KeyEvent.VK_CONTROL);
				r.keyRelease(KeyEvent.VK_V);
				
				Thread.sleep(2000);
				
				//challenge 3 
				//hit the enter to past coped image in the file text tox to upload the image 
				r.keyPress(KeyEvent.VK_ENTER);
				r.keyRelease(KeyEvent.VK_ENTER);
				
				driver.findElement(By.id("btnEdit")).click();
				Thread.sleep(2000);
				driver.findElement(By.className("backbutton")).click();
				Thread.sleep(2000);
				driver.switchTo().defaultContent();//here i getting out from the frame 
				
				a.moveToElement(driver.findElement(By.xpath("//*[@id=\"leave\"]/a/span"))).perform();//moving to the mover to next element
				
		}

}
