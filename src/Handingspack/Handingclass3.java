package Handingspack;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handingclass3 {

	public static void main(String[] args) throws InterruptedException {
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
		 	System.out.println("The Dashboard Title is : "+driver.getTitle());
		 	Actions a =new Actions(driver);
		 	
		 	WebElement s= driver.findElement(By.id("help"));
		 	a.moveToElement(s).perform();
		 	Thread.sleep(2000);
		 	driver.findElement(By.xpath("//*[@id=\"help\"]/ul/li[2]")).click();
		 	Thread.sleep(2000);
		 	
		 	
		Set<String> allwindos= driver.getWindowHandles();//counting the windows by using of set the windows not in order 
		System.out.println("the number of windows open is  :"+allwindos.size());
		
		//keeping the windows in the order by using of array 
		//creating the array list 
		ArrayList<String> myorder=new ArrayList<>(allwindos);// ot keep in order the set keeping in the arraylist allwindos
		//calling the sub window with index value  	
	driver.switchTo().window(myorder.get(1));// moving into main window to subwindow 
	System.out.println("the after support click title : "+driver.getTitle());
	
	Thread.sleep(2000);
	
	//again moving to the main window 
	driver.switchTo().window(myorder.get(0));// moving into main window to main window  
	System.out.println("Get back to  : "+driver.getTitle());
	Thread.sleep(2000);
	
	
	driver.switchTo().window(myorder.get(1));// moving into main window to subwindow 
	System.out.println("the after support click title : "+driver.getTitle());
	
	Thread.sleep(2000);
	
	driver.switchTo().window(myorder.get(0));// moving into main window to main window  
	System.out.println("Get back to  : "+driver.getTitle());
	Thread.sleep(2000);
	
	driver.switchTo().window(myorder.get(1));// moving into main window to subwindow 
	System.out.println("the after support click title : "+driver.getTitle());
	
	Thread.sleep(2000);
	
	driver.switchTo().window(myorder.get(0));// moving into main window to main window  
	System.out.println("Get back to  : "+driver.getTitle());
	Thread.sleep(2000);
	
	
	}

}
