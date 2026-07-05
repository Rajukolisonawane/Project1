package package1.project1;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {
	WebDriver driver;
	//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	FluentWait<WebDriver> wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);
//Declaration 
	@FindBy(name = "email")
	
	WebElement username;

	@FindBy(xpath = "//input[@type='submit']")
	WebElement continuebutton;

	@FindBy(xpath = "//input[@type='password']")
	WebElement password;

	@FindBy(xpath = "//input[@id='signInSubmit']")
	WebElement signin;

//Utilization
	public void enterUsername() {
		wait.until(ExpectedConditions.visibilityOf(username));
		username.sendKeys("rajukoli6789@gmail.com");
	}

	public void clickonContinueButton() {
		wait.until(ExpectedConditions.elementToBeClickable(continuebutton));
		continuebutton.click();
	}

	public void enterPassword() {
		wait.until(ExpectedConditions.visibilityOf(password));
		password.sendKeys("Rksolar@1994");
	}

	public void clickonSiginbutton() {
		wait.until(ExpectedConditions.elementToBeClickable(signin));
		signin.click();
	}

	// Initilization

	public Loginpage(WebDriver driver) {
		PageFactory.initElements(driver, this);

	}

}
