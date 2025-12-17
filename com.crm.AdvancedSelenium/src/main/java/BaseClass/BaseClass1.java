package BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtility.ReadFile;

public class BaseClass1 {
    public static WebDriver driver = null;
//    public static String username = "Admin";
//    public static String password = "admin123";
//    public static String browser = "chrome";
    
    @BeforeClass
    public void preCondition() throws IOException{
    	String browser = ReadFile.propertiesFile("browser");
    	String url = ReadFile.propertiesFile("url");
    	
    	if(browser.equalsIgnoreCase("Chrome")) {
    		driver = new ChromeDriver();
    	}else if (browser.equalsIgnoreCase("edge")) {
    		driver = new EdgeDriver();
    	}else if (browser.equalsIgnoreCase("firefox")) {
    		driver = new FirefoxDriver();
    	}else {
    		driver = new ChromeDriver();
    	}
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//    	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    	driver.get(url);
    }
    
    @BeforeMethod
    public void login() throws IOException{
    	String username = ReadFile.propertiesFile("username");
    	String password = ReadFile.propertiesFile("password");
    	WebElement usernametextField = driver.findElement(By.name("username"));
        usernametextField.sendKeys(username);
        WebElement passwordtextField = driver.findElement(By.name("password"));
        passwordtextField.sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit')]")).click();
    }
    
    @AfterMethod
    public void logOut() throws InterruptedException {
      driver.findElement(By.className("oxd-userdropdown-img")).click();
  	  Thread.sleep(2000);
  	  driver.findElement(By.xpath("//a[text()='Logout']")).click();
  	  Thread.sleep(3000);
    }
    
    @AfterClass
    public void postCondition() {
    	driver.quit();
    }
}
