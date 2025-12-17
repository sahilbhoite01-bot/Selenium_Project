package AssertionMethod;

import BaseClass.BaseClass1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WithoutAssertion {

	public static void main(String[] args) throws Exception {
      String expected_landingPage = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
      driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
      String actual_landingPage = driver.getCurrentUrl();
      if(actual_landingPage.equals(expected_landingPage)) {
    	  System.out.println("i am in login");
          WebElement usernametextField = driver.findElement(By.name("username"));
          usernametextField.sendKeys("Admin");
          WebElement passwordtextField = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input"));
          passwordtextField.sendKeys("admin123");
    	  driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
    	  Thread.sleep(2000);
    	  String actual_homePage = driver.getCurrentUrl();
    	  if(expected_landingPage.equals(actual_homePage)) {
    		  driver.close();
    		  throw new Exception("login is unsuccessfull");
    	  }else {
    		  System.out.println("login is successfull");
    	  }
      }else {
    	  driver.close();
    	  throw new Exception("i ma not in login page");
      }
	}

}
