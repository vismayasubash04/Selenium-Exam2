package pagepackage;

import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;

import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegPage {

	WebDriver driver;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div[2]/div[1]/h1//")WebElement practice ;
	@FindBy(xpath="//*[@id=\"firstName\"]")WebElement firstname ;
	@FindBy(xpath="//*[@id=\"lastName\"]")WebElement lastname ;
	@FindBy(xpath="//*[@id=\"userEmail\"]")WebElement email;
	@FindBy(xpath="//*[@id=\"genterWrapper\"]/div[2]/div[2]/label")WebElement gender;
	@FindBy(xpath="//*[@id=\"userNumber\"]")WebElement phnumber;
	@FindBy(xpath="//*[@id=\"dateOfBirthInput\"]")WebElement dob;
	@FindBy(xpath="//*[@id=\"subjectsContainer\"]/div/div[1]/div[2]")WebElement subject;
	@FindBy(xpath="//*[@id=\"hobbies-checkbox-2\"]")WebElement hobby;
	@FindBy(xpath="//*[@id=\"currentAddress\"]")WebElement address;
	@FindBy(xpath="//*[@id=\"stateCity-wrapper\"]/div[3]")WebElement city;
	
	
public RegPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
	
	public String titlemethod() {
		String title=driver.getTitle();
		return title;
	}
			
	public void reg_mthd(String fn,String ln,String em) {
		firstname.sendKeys(fn);
		lastname.sendKeys(ln);
		email.sendKeys(em);

	}
	public void gender_mthd() {
	    gender.click();
	}
	public void mobile_mthd(String num) {
	    phnumber.sendKeys(num);
	}
	
	
	
	
	public void subject_mthd(String sub) {
	    subject.sendKeys(sub);
	    subject.sendKeys(Keys.ENTER);
	}
	public void hobby_mthd() {
	    hobby.click();
	}
	public void city_mthd(String cityn) {
		city.click();   
	}
	public void screenshot_mthd() throws IOException
	{
	    File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	    FileHandler.copy(src, new File("C:\\Users\\Aiswarya\\Desktop\\selenium exam2\\ss"));
	}

	   
}
