package Radiobuttonclass1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBoxclass1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stu
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/myselenium/selenium%20elements/drive-download-20261016T111228Z-1-001/Country%20Check%20box.html");
		
		
		List<WebElement> cb= driver.findElements(By.xpath("/html/body/form/input"));
        
        System.out.println("Total checkboxes found: " + cb.size());
        
        Thread.sleep(2000);
        // Use a for loop to click each checkbox
        for (int i = 0; i < cb.size(); i++) {
        	
        	WebElement currentCheckbox = cb.get(i);
            
            currentCheckbox.click();
            
            System.out.println("Selected Check Boxs " + i + " | THE Selected Countries are : " +  currentCheckbox.getAttribute("value"));
        }
		
		
		
		
		
		
		
		
		
	//	WebElement aa= driver.findElement(By.xpath("/html/body/form/input[1]"));	
		//driver.findElement(By.xpath("/html/body/form/input[2]")).click();
		//driver.findElement(By.xpath("/html/body/form/input[3]")).click();
		//driver.findElement(By.xpath("/html/body/form/input[4]")).click();
		//driver.findElement(By.xpath("/html/body/form/input[5]")).click();
		
	}

}
