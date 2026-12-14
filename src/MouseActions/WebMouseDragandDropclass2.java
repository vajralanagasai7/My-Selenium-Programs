package MouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WebMouseDragandDropclass2 {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable");
		Thread.sleep(2000);
		
		Actions a = new Actions(driver);
		
		WebElement target = driver.findElement(By.id("droppable"));
		WebElement source = driver.findElement(By.id("draggable"));
		
		
		a.dragAndDrop(source, target).perform();
		System.out.println("The !st DragandDrop is successfully");
				Thread.sleep(1000);
				
				
				
				//changing the Tap
				WebElement acceptTab = driver.findElement(By.id("droppableExample-tab-accept"));
		        acceptTab.click();
		        Thread.sleep(1000);
		        
		        // 2nd Drag and Drop (Accept Tab)
		    
		        WebElement acceptableSource = driver.findElement(By.id("acceptable"));
		        WebElement acceptTarget = driver.findElement(By.xpath("//*[@id=\"acceptDropContainer\"]/div[2]"));
		        
		        a.dragAndDrop(acceptableSource, acceptTarget).perform();
		        Thread.sleep(2000);
		        
		        //2.1 Drag and Drop (Accept Tab)
		        
		        WebElement acceptSource = driver.findElement(By.xpath("//*[@id=\"acceptDropContainer\"]/div[1]/div[2]"));
		        WebElement acceptsTarget = driver.findElement(By.xpath("//*[@id=\"acceptDropContainer\"]/div[2]"));
		        
		        a.dragAndDrop(acceptSource, acceptsTarget).perform();
		        Thread.sleep(2000);
		        
		        
		        
		    
		        //changing the Tab 3
		        WebElement preventTab = driver.findElement(By.id("droppableExample-tab-preventPropogation"));
		        preventTab.click();
		        Thread.sleep(1000);
		        // 3rd Drag and Drop (preventTab) 
		        WebElement prevSource =driver.findElement(By.id("dragBox"));
		        WebElement prevTarget=driver.findElement(By.xpath("//*[@id=\"notGreedyDropBox\"]/p"));
		        a.dragAndDrop(prevSource, prevTarget).perform();		        
		    }
		}
			