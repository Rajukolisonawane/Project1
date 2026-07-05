package utility;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest extends ListnerLogic {
	//public WebDriver driver;
@Parameters("browser")
	@BeforeMethod
	public void launchBrowser(String nameofBrowser) {
		if (nameofBrowser.equals("chrome")) {
			driver = new ChromeDriver();
		}
		if (nameofBrowser.equals("fire")) {
			driver = new FirefoxDriver();
		}
		if (nameofBrowser.equals("edge")) {
			driver = new EdgeDriver();
		}
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
		@AfterMethod
		public void quitBrowser() throws InterruptedException {
			Thread.sleep(5000);
			
		}
	}

