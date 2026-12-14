package Roboclasspack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Sendkeysclass1 {

    public static void main(String[] args) throws InterruptedException, AWTException {
        System.setProperty("webdriver.chrome.driver", "D:\\myselenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");

        Thread.sleep(1000);
        driver.findElement(By.name("txtUserName")).sendKeys("Nagasai");
        Thread.sleep(1000);
        driver.findElement(By.name("txtPassword")).sendKeys("Nagasai@67");
        Thread.sleep(1000);
        driver.findElement(By.name("Submit")).click();
        Thread.sleep(2000);
        
        Actions a = new Actions(driver);
        
        WebElement w = driver.findElement(By.xpath("//*[@id=\"pim\"]/a/span")); // mouse hover in web element
        a.moveToElement(w).perform();
        driver.findElement(By.xpath("//*[@id=\"pim\"]/ul/li[2]/a/span")).click(); // after mouse hover click the web element
        Thread.sleep(1000);
        
        driver.switchTo().frame(driver.findElement(By.id("rightMenu"))); // going inside of the frame
        
        driver.findElement(By.id("txtEmployeeId")).clear();
        Thread.sleep(1000);
        driver.findElement(By.name("txtEmployeeId")).sendKeys("54367");
        Thread.sleep(1000);
        driver.findElement(By.name("txtEmpLastName")).sendKeys("sai");
        driver.findElement(By.name("txtEmpFirstName")).sendKeys("shiva");
        driver.findElement(By.name("txtEmpMiddleName")).sendKeys("krishna");
        driver.findElement(By.name("txtEmpNickName")).sendKeys("shiv");

        // --- FILE UPLOAD FIX ---
        // Direct ga input element (photofile) ke sendKeys apply cheyyandi.
        // Mani click cheyyalsina avasaram ledu, sendKeys auto ga path ni accept chestundi.
        WebElement uploadElement = driver.findElement(By.id("photofile"));
        uploadElement.sendKeys("C:\\Users\\HP\\Desktop\\639415.jpg");
    }
}