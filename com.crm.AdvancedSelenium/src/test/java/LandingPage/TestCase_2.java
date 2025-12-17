package LandingPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;import org.openqa.selenium.devtools.v122.fedcm.model.AccountUrlType;
import org.testng.annotations.Test;

public class TestCase_2 {
	@Test(priority = 1)
  public void TestCase_1() throws Exception {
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
	  WebElement leave = driver.findElement(By.xpath("//span[text()='Leave']"));
	  if(leave.isDisplayed()) {
		  System.out.println("leave is displaying");
	  }else {
		  driver.close();
		  throw new Exception("test case fail");
	  }
	  driver.close();
  }
	
  @Test(priority = 2)
	public void TestCase2() throws Exception{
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
		  driver.findElement(By.cssSelector(".oxd-input.oxd-input--active")).sendKeys("Admin");
		  Thread.sleep(2000);
		  WebElement search_text = driver.findElement(By.xpath("//span[text()='Admin']"));
		  if(search_text.isDisplayed()) {
			  System.out.println("admin is displayed in page");
		  }else {
			  driver.close();
			  throw new Exception("text is not displayed");
		  }
		  driver.close();
	}
  
	@Test(priority = 3)
  public void TestCase_3() throws Exception{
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
	  driver.findElement(By.xpath("//span[text()='Leave']")).click();
	  Thread.sleep(2000);
	  WebElement apply_leave = driver.findElement(By.xpath("//a[text()='Apply']"));
	  if(apply_leave.isEnabled()){
		  System.out.println("apply leave is enabled");
	  }else {
         driver.close();
         throw new Exception("leave is not enabled");
	  }
	  driver.findElement(By.className("oxd-userdropdown-img")).click();
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//a[text()='Logout']")).click();
	  Thread.sleep(3000);
	  driver.close();
  }
}























