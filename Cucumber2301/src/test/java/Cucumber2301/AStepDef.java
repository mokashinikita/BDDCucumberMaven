package Cucumber2301;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;

public class AStepDef 
{
	WebDriver driver;
	@Given(": I am user of facebook applications")
	public void i_am_user_of_facebook_applications() 
	{
		System.setProperty("webdriver.chrome.driver", "D:\\Software\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");	
	}

	@When("I enter usernames as {string}")
	public void i_enter_usernames_as(String username) 
	{
		driver.findElement(By.id("email")).sendKeys(username);
	}

}
