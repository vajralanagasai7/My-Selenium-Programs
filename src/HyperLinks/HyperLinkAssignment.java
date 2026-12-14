package HyperLinks;



	import java.util.List;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class HyperLinkAssignment {

	    public static void main(String[] args) throws InterruptedException {
	        System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	        
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("file:///D:/myselenium/selenium%20elements/drive-download-20261016T111228Z-1-001/Hyper%20links.html");
	        
	        System.out.println("Home Page Title: " + driver.getTitle());
	        Thread.sleep(2000);
	        
	        // 1. Page lo unna anni hyperlinks ni find chesi oka List loki thechukovali
	        List<WebElement> lk = driver.findElements(By.tagName("a"));
	        System.out.println("Total links found: " + lk.size());
	        
	        // 2. Loop dwara prathi link ki vellali
	        for (int i = 0; i < lk.size(); i++) {
	            // Prathi saria back vachaka fresh ga elements refetch cheyali (StaleElementReferenceException raakunda)
	            lk = driver.findElements(By.tagName("a"));
	            WebElement currentLink = lk.get(i);
	            
	            String linkText = currentLink.getText();
	            System.out.println("\nOpening Link " + (i + 1) + ": " + linkText);
	            
	            // Link ni click chesi open cheyyi
	            currentLink.click();
	            Thread.sleep(2000); // Page load avvadaniki konchem time
	            
	            // Open aina page title ni print cheyyi
	            System.out.println("Opened Page Title: " + driver.getTitle());
	            
	            // 3. Malli back ravali
	            driver.navigate().back();
	            Thread.sleep(2000);
	        }
	        
	        // Brwoser close cheyyadaniki
	        //driver.quit();
	    }
	}

	
