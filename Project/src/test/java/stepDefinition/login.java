package stepDefinition;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.When;

public class login {
	
	WebDriver driver = new ChromeDriver();

	@When("user launch the login page")
	public void user_launch_the_login_page() {
	    // Write code here that turns the phrase above into concrete actions
		driver.manage().window().maximize();
		driver.get("https://coinmummy.maticz.in/login");
	    //throw new io.cucumber.java.PendingException();
	}

	@When("user enter the valid email")
	public void user_enter_the_valid_email() {
		driver.findElement(By.xpath("//input[@placeholder=\"Enter Your Mail Address\"]")).sendKeys("testing1@yopmail.com");
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}

	@When("user enter the password")
	public void user_enter_the_password() {
		driver.findElement(By.xpath("//input[@placeholder=\"Enter Your Password\"]")).sendKeys("Test@123");
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}
	

	@When("user click the login button")
	public void user_click_the_login_button() throws InterruptedException {
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		Thread.sleep(30000);
	    // Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}
	
	@When("CLick the submit button after neter the OTP")
	public void c_lick_the_submit_button_after_neter_the_otp() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//button[normalize-space()='Submit']")).click();
		
		   //throw new io.cucumber.java.PendingException();
	}
}
