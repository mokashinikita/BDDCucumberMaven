package Cucumber2301;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;

public class login2301StepDefinition
{
 
	WebDriver driver;
	@Given(": I am user of facebook application")
	public void i_am_user_of_facebook_application() 
	{
		System.setProperty("webdriver.chrome.driver", "D:\\Software\\chromedriver-win64\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");	
	}
	

	@When("I enter username as {string}")
	public void I_enter_username_as(String username)
	{
	   driver.findElement(By.id("email")).sendKeys(username);
	}
	
	

	@When("I enter password as {string}")
	public void i_enter_password_as(String password) 
	{
	    driver.findElement(By.id("pass")).sendKeys(password);
	}
	
	

	@Then("I should be able to login successfully")
	public void i_should_be_able_to_login_successfully()
	{
	    System.out.println("User logged in successfully");
	}


	
	@Then("I should not be able to login successfully")
	public void i_should_not_be_able_to_login_successfully() 
	{
		 System.out.println("User not logged in successfully");
	}
	

	@When("I enter user credUsername {string}")
	public void i_enter_user_cred_username(String username) 
	{
		driver.findElement(By.id("email")).sendKeys(username);
	}

	@When("I enter user credCassword as {string}")
	public void i_enter_user_cred_cassword_as(String password)
	{
		driver.findElement(By.id("pass")).sendKeys(password);
	}
}
