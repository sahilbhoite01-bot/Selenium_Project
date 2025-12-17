package LandingPage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CreateDependencies {
	@Test(priority = 0,dependsOnMethods = "CreateAccount")
    public void deleteAccount() {
    	System.out.println("i am deleteaccount");
    	WebDriver driver = new ChromeDriver(); 
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.royalchallengers.com/");
        driver.close();
    }
    
	@Test(priority=1)
    public void CreateAccount() throws Exception {
    	System.out.println("i am create account");
    	WebDriver driver = new ChromeDriver(); 
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.chennaisuperkings.com/");
        driver.close();
        throw new Exception("account is not created");
    }
    
	@Test(priority = 2,dependsOnMethods = "CreateAccount")
    public void UpdateAccount() {
    	System.out.println("i am update account");
    	WebDriver driver = new ChromeDriver(); 
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://www.mumbaiindians.com/");
        driver.close();
    }
}
