package MYOwnseleniumCodespasck;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CanvasClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/canvas");
		
		System.out.println(driver.getTitle());
		
		Actions a= new Actions(driver);
		
		
		
		WebElement canvas = driver.findElement(By.id("canvas"));

		// 1. Canvas medaki mouse ni techhi, akkadi nundi X and Y directions lo move chesi click cheyadam
		a.moveToElement(canvas).click().perform();
		System.out.println("Clicked at position 1");// Center lo click avtundi

		// Konchem pakkaki (example: x = 50, y = 20 pixels move chesi click cheyadaniki)
		a.moveToElement(canvas, 50, 20).click().perform(); 
		System.out.println("Clicked at position 2");

		// Inko chota click cheyali ante coordinates marchali
		a.moveToElement(canvas, -30, 40).click().perform();
		System.out.println("Clicked at position 3");
		
		a.moveToElement(canvas, 10, 10).clickAndHold().moveByOffset(100, 50) // 100 pixels right, 50 pixels down ki drag avtundi
		.release()
		 .perform();
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("canvas")).sendKeys("hagshsfshsg");
		Thread.sleep(2000);
		driver.findElement(By.id("canvas")).click();
		a.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		
		WebElement s= driver.findElement(By.xpath("//*[@id=\"canvas-log\"]"));
		
		System.out.println(s.getText());
		driver.quit();
		
		

	}

}
