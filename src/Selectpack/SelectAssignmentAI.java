package Selectpack;





	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;
	import java.util.List;

	public class SelectAssignmentAI {

	    public static void main(String[] args) throws InterruptedException {
	 
	        System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        try {
	            driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	            Thread.sleep(2000);
	            
	          
	            driver.findElement(By.name("txtUserName")).sendKeys("Nagasai");
	            Thread.sleep(2000);
	            driver.findElement(By.name("txtPassword")).sendKeys("Nagasai@67");
	            Thread.sleep(2000);
	            driver.findElement(By.name("Submit")).click();
	            
	            
	            driver.switchTo().frame("rightMenu");
	            
	            WebElement dd = driver.findElement(By.id("loc_code"));
	            Select s = new Select(dd);
	            
	         
	            List<WebElement> op = s.getOptions();
	            
	    
	            for (int i = 0; i < op.size(); i++) {
	                Thread.sleep(2000);
	                
	               
	                s.selectByIndex(i);
	                Thread.sleep(2000);
	                
	               
	                System.out.println("Selected Index " + i + " | Text: " + s.getFirstSelectedOption().getText());
	                
	               
	                if (i < op.size() - 1) {
	                    Thread.sleep(2000);
	                    s.selectByVisibleText("-Select-");
	                }
	            }
	            
	        } finally {
	           
	            driver.quit();
	        }
	    }
	}