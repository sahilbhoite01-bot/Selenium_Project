package Basic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Launch {	
@Test(enabled = true)
public void csk() {
    WebDriver driver = new ChromeDriver(); 
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    driver.get("https://www.chennaisuperkings.com/");
}

@Test(priority = 1)
public void mumbaiIndians() {
    WebDriver driver = new ChromeDriver(); 
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    driver.get("https://www.mumbaiindians.com/");
}

@Test(priority = 2,invocationCount = 3,threadPoolSize = 2)
public void RoyalChallengers() {
    WebDriver driver = new ChromeDriver(); 
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    driver.get("https://www.royalchallengers.com/");
}

}
