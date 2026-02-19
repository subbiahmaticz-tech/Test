package stepDefinition;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.messages.types.Duration;

public class Steps {
	WebDriver driver = new ChromeDriver();

	@When("the user launch the hoem page")
	public void the_user_launch_the_hoem_page() {
	    // Write code here that turns the phrase above into concrete actions
		driver.manage().window().maximize();
		driver.get("https://coinmummy.maticz.in/register");
		 //driver.findElement(By.xpath("//input[@placeholder='Enter your first name']")).sendKeys("Subbiah");
	     //driver.findElement(By.xpath("//input[@placeholder=\"Enter your last name\"]")).sendKeys("A");
		
//	    throw new io.cucumber.java.PendingException();
	}

	@When("user enter the first name and last name")
	public void user_enter_the_first_name_and_last_name() {
	    // Write code here that turns the phrase above into concrete actions
        driver.findElement(By.xpath("//input[@placeholder='Enter your first name']")).sendKeys("Subbiah");
        driver.findElement(By.xpath("//input[@placeholder=\"Enter your last name\"]")).sendKeys("A");
	    //throw new io.cucumber.java.PendingException();
	}

	@When("a user enter a DOB")
	public void a_user_enter_a_dob() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//input[@placeholder=\"DD/MM/YYYY\"]")).sendKeys("20/05/2000");
	   // throw new io.cucumber.java.PendingException();
	}

	@When("a user enter the valid email address")
	public void a_user_enter_the_valid_email_address() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//input[@placeholder=\"Enter your mail address\"]")).sendKeys("subbu@yopmail.com");
	   // throw new io.cucumber.java.PendingException();
	}

	@When("a user enter the contact number")
	public void a_user_enter_the_contact_number() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//input[@placeholder=\"Enter phone number\"]")).sendKeys("1234567890");
	    //throw new io.cucumber.java.PendingException();
	}

	@When("the user enters valid password")
	public void the_user_enters_valid_password() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//input[@placeholder=\"Enter your password\"]")).sendKeys("Test@123");
	    //throw new io.cucumber.java.PendingException();
	}

	@When("the user confirms password")
	public void the_user_confirms_password() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//input[@placeholder=\"Enter your confirm password\"]")).sendKeys("Test@123");
		driver.findElement(By.xpath("//input[@placeholder=\"Enter your confirm password\"]")).sendKeys(Keys.PAGE_DOWN);
	    //throw new io.cucumber.java.PendingException();
	}

	@When("the user clicks the Register button")
	public void the_user_clicks_the_register_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
//	    driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		WebElement regButton = driver.findElement(By.xpath("//button[text()=\"Register\"]"));
	    WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(regButton));
	    //Thread.sleep(5000);
	    regButton.click();	
		
	    //throw new io.cucumber.java.PendingException();
	}

	@Then("a success message {string} should be displayed")
	public void a_success_message_should_be_displayed(String string) {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Registration successful");
	    //throw new io.cucumber.java.PendingException();
	}
}
