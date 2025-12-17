package LandingPage;

import java.time.Duration;

//import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Login {
  
	@Test
	public void tc_001() throws Exception{
     String username = "Admin";
     WebDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
     WebElement usernametextField = driver.findElement(By.name("username"));
     usernametextField.sendKeys(username);
//     @Nullable
	 String currrent_data = usernametextField.getAttribute("value");
     if(username.equals(currrent_data)) {
    	 System.out.println("data is successfully passes");
     }else {
    	 driver.close();
    	 throw new Exception("data is not passed inside username textfield and test case is failed");
     }
     driver.close();
	}


@Test

public void tc_002() throws Exception{
	String Password = "admin123";
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    WebElement passwordtextField = driver.findElement(By.name("password"));
    passwordtextField.sendKeys(Password);
    String currentdata = passwordtextField.getAttribute("value");
    if(currentdata.equals(Password)) {
   	 System.out.println("data is successfully passed");
     }else {
    	 driver.close();
    	 throw new Exception("data is not passed inside username textfield and test case is failed");
     }
    driver.close();
}

@Test
public void tc_003() throws Exception{
	 String expected_url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	 String username = "Admin";
	 String Password = "admin123";
     WebDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
     WebElement usernametextField = driver.findElement(By.name("username"));
     usernametextField.sendKeys(username);
     WebElement passwordtextField = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input"));
     passwordtextField.sendKeys(Password);
     driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
     Thread.sleep(2000);
     String actual_url = driver.getCurrentUrl();
     if(expected_url.equals(actual_url)) {
    	 System.out.println("login is successfull and testcase pass");
     }else {
    	 driver.close();
    	 throw new Exception("login is unsuccessfull and testcase fail");
     }
     driver.close();
}
}