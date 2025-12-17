package AssertionMethod;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.helpers.Reporter;
import org.testng.annotations.Test;

public class withAssertMethod {
	@Test
   public void main() throws InterruptedException {
	   String expected_landingPage = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	      WebDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	      driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	      String actual_landingPage = driver.getCurrentUrl();
	      assertEquals(expected_landingPage, actual_landingPage,"i am not in login page");
	      org.testng.Reporter.log("i am in login page",true);
	      WebElement usernametextField = driver.findElement(By.name("username"));
          usernametextField.sendKeys("Admin");
          WebElement passwordtextField = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input"));
          passwordtextField.sendKeys("admin123");
//    	  driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
    	  Thread.sleep(2000);
    	  String actual_Homepage = driver.getCurrentUrl();
    	  assertNotEquals(actual_Homepage, expected_landingPage,"login is unsuccessfull");
    	  org.testng.Reporter.log("login is succcessfull",true);
    	  driver.close();
   }
}
