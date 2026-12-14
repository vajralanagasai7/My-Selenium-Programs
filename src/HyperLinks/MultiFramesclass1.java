package HyperLinks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultiFramesclass1 {

	public static void main(String[] args) throws InterruptedException {
		  System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	        
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("file:///D:/myselenium/selenium%20elements/drive-download-20261016T111228Z-1-001/Frames.html");
	        
	        System.out.println("Home Page Title: " + driver.getTitle());
	        Thread.sleep(2000);
	        
	     // XPath use chesi frame loki velladaniki:
	        WebElement myFrame = driver.findElement(By.xpath("/html/frameset/frame[1]"));
	        driver.switchTo().frame(myFrame);

	        System.out.println("\n--- Inside Frame 1 ---");
	        // frame lo panulu aypoyaka malli bayataki ravali
	        driver.switchTo().defaultContent();
	        
	     // XPath use chesi frame loki velladaniki:
	        WebElement my = driver.findElement(By.xpath("/html/frameset/frame[2]"));
	        driver.switchTo().frame(my);

	        System.out.println("\n--- Inside Frame 2 ---");
	        // frame lo panulu aypoyaka malli bayataki ravali
	        driver.switchTo().defaultContent();
	        
	     // XPath use chesi frame loki velladaniki:
	        WebElement mf = driver.findElement(By.xpath("/html/frameset/frame[3]"));
	        driver.switchTo().frame(mf);

	        System.out.println("\n--- Inside Frame 3 ---");
	        // frame lo panulu aypoyaka malli bayataki ravali
	       
	       
	     
	        Thread.sleep(2000);
			driver.findElement(By.partialLinkText("The Rock Says")).click();
			System.out.println("The 1st page link open title is  "+driver.getTitle());
			Thread.sleep(2000);
			driver.navigate().back();
			
			driver.switchTo().frame(mf); 

			Thread.sleep(2000);

			// 2nd Link click cheyadam (Partial text badhulu tagName tho leda safe text tho chudali)
			driver.findElement(By.partialLinkText("T & J")).click();
			System.out.println("The 2nd link Title is: " + driver.getTitle());
			Thread.sleep(2000);

			driver.navigate().back();
	        driver.switchTo().defaultContent();   // frame lo panulu aypoyaka malli bayataki ravali       // Malli main page ki ravali ante idhi rayali:
	}

}
