package basepackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepackage.RegPage;

public class BaseClass {
public static WebDriver driver;
	public RegPage regobj;
	
	@BeforeTest
	public void setup() {
		driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
	}
	@BeforeMethod
	public void objectmethod() {
		
		regobj = new RegPage(driver);

}
}
