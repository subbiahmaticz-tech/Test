package stepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class kyc {
	
	WebDriver driver = new ChromeDriver();
	
	@When("a user launch individual verification page")
	public void a_user_launch_individual_verification_page() {
	    // Write code here that turns the phrase above into concrete actions
		driver.manage().window().maximize();
		driver.get("https://coinmummy.maticz.in/verification");
	    
	}

	@When("a user enter the First and Last name")
	public void a_user_enter_the_first_and_last_name() {
	    // Write code here that turns the phrase above into concrete actions
		//enter the first and last name
		
	    
	}

	@When("a user enter the DOB and Birth place")	
	public void a_user_enter_the_dob_and_birth_place() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//input[@placeholder=\"DD/MM/YYYY\"]")).sendKeys("20/05/2000");
	    
	}

	@When("a user enter the personal identifier and code")
	public void a_user_enter_the_personal_identifier_and_code() {
	    // Write code here that turns the phrase above into concrete actions
	    
	}

	@When("a user enter the address")
	public void a_user_enter_the_address() {
	    // Write code here that turns the phrase above into concrete actions
		//enter the address
		driver.findElement(By.xpath("//input[@placeholder=\"Enter the address\"]")).sendKeys("RAJAMBADI");
		//enter the city
		driver.findElement(By.xpath("//input[@placeholder=\"Enter the city\"]")).sendKeys("MADURAI");
		//enter the country
		driver.findElement(By.xpath("//input[@placeholder=\"Enter the country\"]")).sendKeys("INDIA");
	    
	}

	@When("a user enter the Residence address")
	public void a_user_enter_the_residence_address() {
	    // Write code here that turns the phrase above into concrete actions
		//enter the address
		driver.findElement(By.xpath("//input[@placeholder=\"Enter the residence Address\"]")).sendKeys("TOWN");
		//enter the city
		driver.findElement(By.xpath("//input[@placeholder=\"Enter the residence city\"]")).sendKeys("TIRUNELVELI");
		//enter the country
		driver.findElement(By.xpath("//input[@placeholder=\"Enter the residence country\"]")).sendKeys("INDIA");
		
	   
	}

	@When("a user enter the financial information")
	public void a_user_enter_the_financial_information() {
	    // Write code here that turns the phrase above into concrete actions
		//current occupation
		driver.findElement(By.xpath("//div[text()=\"Self-employed\"]")).click();
		//source of funds
		driver.findElement(By.xpath("//input[@placeholder=\"Enter Source of Funds\"]")).sendKeys("Salary");
		//purpose of business
		driver.findElement(By.xpath("//input[@placeholder=\"Enter Purpose of business relationship\"]")).sendKeys("Maticz");
		//annual volume trade
		driver.findElement(By.xpath("//input[@placeholder=\"Enter Estimated annual volume to be traded\"]")).sendKeys("10000");
		//monthly income
		driver.findElement(By.xpath("//input[@placeholder=\"Enter Monthly Income\"]")).sendKeys("20000");
	    
	}

	@When("a user accept the Trading condition")
	public void a_user_accept_the_trading_condition() {
	    // Write code here that turns the phrase above into concrete actions
		
		}

	@Then("user click the send form button.")
	public void user_click_the_send_form_button() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//button[text()=\"Send Form\"]")).click();
	    
	}

}
