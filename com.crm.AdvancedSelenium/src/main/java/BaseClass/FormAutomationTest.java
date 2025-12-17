package BaseClass;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FormAutomationTest {

	public static void main(String[] args) throws InterruptedException {
          WebDriver driver = new ChromeDriver();
          driver.manage().window().maximize();
          driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
          driver.get("https://demo.automationtesting.in/Register.html");
          
          driver.findElement(By.xpath("//input[@ng-model='FirstName']")).sendKeys("Sahil");
          driver.findElement(By.xpath("//input[@ng-model=\"LastName\"]")).sendKeys("Bhoite");
          driver.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("at.post.shindewadi.tal.khandala,dist.satara, pin - 412801");
          driver.findElement(By.xpath("//input[@ng-model=\"EmailAdress\"]")).sendKeys("sahilbhoite01@gmail.com");
          driver.findElement(By.xpath("//input[@ng-model=\"Phone\"]")).sendKeys("9209398131");
          driver.findElement(By.name("radiooptions")).click();
          driver.findElement(By.id("checkbox1")).click();
          driver.findElement(By.id("checkbox2")).click();
          driver.findElement(By.id("checkbox3")).click();
  
          
          WebElement lang = driver.findElement(By.id("msdd"));
          lang.click();
          driver.findElement(By.xpath("(//a[contains(@class,'ui-corner-all')])[8]")).click();
//          Select sel = new Select(lang);
//          sel.selectByIndex(6);
          Thread.sleep(1000);
          
          WebElement skills = driver.findElement(By.id("Skills"));
          Select sel = new Select(skills);
	}

}

