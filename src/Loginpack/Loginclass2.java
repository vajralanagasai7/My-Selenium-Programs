package Loginpack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Loginclass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64.2\\chromedriver-win64\\chromedriver.exe");
WebDriver driver =new ChromeDriver();
driver.manage().window().maximize();
driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");

//printing the title before login
String htitle=driver.getTitle();
//System.out.println("The Dashboard Title is : "+htitle);

if(htitle.equals("OrangeHRM - New Level of HR Management")) {
	System.out.println("The Home Page Title Vaildated Successfully!");
}else {
	System.out.println("Incorrect Home Page Title");
}


 	driver.findElement(By.name("txtUserName")).sendKeys("Nagasai");
 	driver.findElement(By.name("txtPassword")).sendKeys("Nagasai@67");
 	driver.findElement(By.name("Submit")).click();
 	
 	
 	//after the homepage login results
 	String atitle = driver.getTitle();
 	//System.out.println("After Login the home page : "+atitle);
if(atitle.equals("OrangeHRM")) {
	System.out.println("After the Login page  Title Vaildated Successfully!");
}else {
	System.out.println("Incorrect After Login page Title");
}


	}

}
