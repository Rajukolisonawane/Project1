package package1.project1;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Hmepage {
	WebDriver driver;
	//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	FluentWait<WebDriver> wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);
//declaration
	@FindBy(xpath = "//span[@class='nav-line-2 ']")
	                 
	private WebElement AccountAndList;
	
	@FindBy(xpath = "//a[@class='nav-action-signin-button']")
    
	private WebElement signinhome;
	
	@FindBy(xpath="//span[text()='Sign Out']")
	 private WebElement Signout;
	
	
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	private WebElement searchbox;

	//Utilization
	public void hoveroveronaccountandlist(WebDriver driver) throws InterruptedException {
		
		wait.until(ExpectedConditions.visibilityOf(AccountAndList));
		Actions s=new Actions(driver);
		s.moveToElement(AccountAndList).perform();
	}
	public void signinHomepage() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(signinhome));
		signinhome.click();
	}
		public void clickonsignoutbutton() throws InterruptedException {
			wait.until(ExpectedConditions.elementToBeClickable(Signout));
			Signout.click();
		}
		public void searchproduct() throws InterruptedException {
			wait.until(ExpectedConditions.visibilityOf(searchbox));
			searchbox.sendKeys("shoes" +Keys.ENTER);
		}
		
		//Initilization
		
	
	public Hmepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
}
