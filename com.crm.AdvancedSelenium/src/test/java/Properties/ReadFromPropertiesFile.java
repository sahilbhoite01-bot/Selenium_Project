package Properties;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class ReadFromPropertiesFile {
	public static WebDriver driver = null;

	@Test
	public void main() throws IOException {
		Properties prop = new Properties();
		FileInputStream fls = new FileInputStream(".\\src\\test\\resources\\test.properties");	
		prop.load(fls);
		String browser = prop.getProperty("browser");
		String url = prop.getProperty("url");
		String username = prop.getProperty("username");
		String password = prop.getProperty("password");
		System.out.println(browser);
		System.out.println(url);
		System.out.println(username);
		System.out.println(password);
		
		if(browser.equalsIgnoreCase("chrome")) {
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
		driver.get(url);
		WebElement usernametextField = driver.findElement(By.name("username"));
        usernametextField.sendKeys(username);
        WebElement passwordtextField = driver.findElement(By.name("password"));
        passwordtextField.sendKeys(password);
        driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
	}
}
