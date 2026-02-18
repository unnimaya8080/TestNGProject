package testcases;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BeforeAndAfterSuiteAnnotation {
	
	
	//We can create a super class or base class which has all the methods that should be executed very first before executing the other methods of the child class
	
	/**
	 * @BeforeSuite
		This annotation marks a method that should run before everything else in your test suite — just once.
		
		You’d use it for setup stuff like:
		Connecting to a database
		Launching a browser
		Loading config files
		
		@AfterSuite
		This one runs after everything in the suite is done.
		
		You’d use it for:
		Quitting
		Closing database connections
		Shutting down the browser
		Logging final results	
		
		
		In the child class we need to add the keyword "public class childClassName extends BeforeAndAfterSuiteAnnotation"
	 */
	
	
	@BeforeSuite
	public void setUp()
	{
		System.out.println("Initializing everything!!!");
	}
	
	@AfterSuite
	public void tearDown()
	{
		System.out.println("Quittting everything!!!");
	}

}
