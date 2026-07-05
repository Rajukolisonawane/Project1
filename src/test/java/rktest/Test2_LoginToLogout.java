package rktest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import package1.project1.Hmepage;
import package1.project1.Loginpage;
import utility.BaseTest;
import utility.ListnerLogic;
import utility.RetryLogic;
@Listeners(ListnerLogic.class)
public class Test2_LoginToLogout extends BaseTest  {
@Test(retryAnalyzer = RetryLogic.class)
public void login() throws InterruptedException {
	Hmepage homepage=new Hmepage(driver);
	homepage.hoveroveronaccountandlist(driver);
	homepage.signinHomepage();
	
	
	Loginpage Login=new Loginpage(driver);
		Login.enterUsername();
		Login.clickonContinueButton();
		Login.enterPassword();
		Login.clickonSiginbutton();
		
		homepage.hoveroveronaccountandlist(driver);
		
		homepage.clickonsignoutbutton();
}
}
