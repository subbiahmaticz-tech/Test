package stepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class derivative {
	
	WebDriver driver = new ChromeDriver();
	
	@When("a user launch the login page")
	public void a_user_launch_the_login_page() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		driver.manage().window().maximize();
		driver.get("https://coinmummy.maticz.in/login");
		driver.findElement(By.xpath("//input[@placeholder=\"Enter Your Mail Address\"]")).sendKeys("testing1@yopmail.com");
		driver.findElement(By.xpath("//input[@placeholder=\"Enter Your Password\"]")).sendKeys("Test@123");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		Thread.sleep(30000);
		driver.findElement(By.xpath("//button[normalize-space()='Submit']")).click();

    
	}

	@When("a user redirect to the derivative trading page")
	public void a_user_redirect_to_the_derivative_trading_page() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//a[@href=\"/derivative-trading/\"]")).clear();
	    
	}
	
	@When("a user select the pair to trade")
	public void a_user_select_the_pair_to_trade() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		//WebElement pair = driver.findElement(By.xpath("//li[2]//img[1]"));
		//WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
		    //wait.until(ExpectedConditions.elementToBeClickable(pair));
		   // pair.click();
		 Thread.sleep(5000);
	}

	@When("a user enter the quantity in the field")
	public void a_user_enter_the_quantity_in_the_field() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//input[@name=\"quantity\"]")).sendKeys("5");
		   
	}
	
	@When("a user select the take profit option")
	public void a_user_select_the_take_profit_option() {
	    // Write code here that turns the phrase above into concrete actions
	   driver.findElement(By.xpath("//div[@class='col-sm-6']//span[@class='checkbox_checkmark']")).click();
	   //enter the profit percentage
	   driver.findElement(By.xpath("//input[@placeholder='Profit']")).sendKeys("40");
	}

	@When("a user select the stop loss option")
	public void a_user_select_the_stop_loss_option() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//div[@class='col-sm-6 ']//span[@class='checkbox_checkmark']")).click();
		//enter the stop loss percentage
		driver.findElement(By.xpath("//input[@placeholder=\"Loss\"]")).sendKeys("30"); 
	   
	}

	@Then("a user click the Buy button")
	public void a_user_click_the_buy_button() {
	    // Write code here that turns the phrase above into concrete actions
        //driver.findElement(By.xpath("//button[@class=\"trade_value_button w-100 d-flex align-items-center justify-content-center buy_button\"]")).click();	    
	}


}
