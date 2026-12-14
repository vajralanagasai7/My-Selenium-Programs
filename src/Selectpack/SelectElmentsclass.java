package Selectpack;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectElmentsclass{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///D:/myselenium/selenium%20elements/drive-download-20261016T111228Z-1-001/Country%20Name.Htm");
	
	
		
		
	WebElement de = driver.findElement(By.id("CheckList"));
    Select s = new Select(de);
    
    
    List<WebElement> allOptions = s.getOptions(); 
    
    
    System.out.println("The Number of Countries: " + allOptions.size());
    
    // Check if the dropdown allows multiple selections
    if (s.isMultiple()) {
        // Loop through and select every option by index
        for (int i = 0; i < allOptions.size(); i++) {
            s.selectByIndex(i);
            System.out.println("Selected: " + allOptions.get(i).getText());
        }
    } else {
        System.out.println("This is a single-select dropdown. You cannot select multiple items simultaneously.");
    }
	
	
	

}
}