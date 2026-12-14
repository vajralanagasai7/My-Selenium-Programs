package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseDragandDropclass1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("D:\\myselenium\\selenium elements\\drive-download-20261016T111228Z-1-001\\Drag and Drop.html");
		Thread.sleep(2000);
		
		
		Actions a=  new Actions(driver);
		
		WebElement s= driver.findElement(By.id("drag1"));
		WebElement w= driver.findElement(By.id("draghere"));
		
	
		a.dragAndDrop(s, w).perform();// performing the dragand drop action in moves action 
		
		
		
	}

}
