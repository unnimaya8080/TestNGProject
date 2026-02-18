package testcases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class IntroductionTestNG extends BeforeAndAfterSuiteAnnotation{
	
/*
 * There wont be any main method in testNG, instead will be using annotations
 * Code written below @Test will be treated as a testcase
 * 
 * @Test: The actual test method-	This is the main test block
 * @BeforeMethod	will be executed before every @Test method
 * @AfterMethod		will be executed after every @Test method
 * @BeforeTest 		will be executed before first @Test method
 * @AfterTest		will be executed after last @Test method
 */
	
	
	//  After executing we will be getting the count of testases passed and failed that's why incorporating testng in other frameworks like selenium, appium etc



	@BeforeMethod
	public void LaunchBrowser() 
	{
		System.out.println("Chrome browser launched");
	}
	
	@AfterMethod
	public void CloseBrowser() 
	{
		System.out.println("Chrome browser closed");
	}
	
	@BeforeTest
	public void EstablishDBConnection() 
	{
		System.out.println("Data base connection established");
	}
	
	@AfterTest
	@BeforeTest
	public void DisconnectDBConnection() 
	{
		System.out.println("Data base connection disconnected");
	}

	@Test(priority=1)
	public void Login()
	{
		System.out.println("Login credentials entered");
	}
	@Test(priority=2)
	public void Search()
	{
		System.out.println("Enter search criteria");
	}
	

}
