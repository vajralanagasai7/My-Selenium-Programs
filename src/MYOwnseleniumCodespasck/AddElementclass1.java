package MYOwnseleniumCodespasck;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddElementclass1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
		
		System.out.println(driver.getTitle());
		
		driver.findElement(By.xpath("//*[@id=\"content\"]/div/button")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.className("added-manually")).click();
		
		

	}

}
