/*
 * A TestNG listener is like a watchdog that "listens" to your test execution and performs extra actions automatically when something happens — like when a test passes, fails, or starts running.
 * 
 * Suppose you want to:
Take a screenshot whenever a test fails
Print a message whenever a test starts
Send a report after all tests finish
You don’t want to write this inside every test method.
Instead, you write it once inside a listener.



 * 1.  create a new package customListeners and add a new class Listeners 
 * now this class class will contain special code that runs during the test lifecycle (e.g., when a test passes, fails
 *
 * 2. Below the menthods like  onTestStart(), onTestSuccess(), onTestFailure(), onFinish() you can write the code which 
 *
 * 3. In the test suite give the listener class name
 *  <listeners> 
 *  <listener class-name="customListeners.Listeners"></listener>
 *  </listeners>
 *  
 *  
 * 
 */


package customListeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Listeners implements ITestListener{    //ITestListener is a special interface from TestNG.It has built-in methods like:, onTestStart(), onTestSuccess(), onTestFailure(), onFinish()

	public void onTestStart(ITestResult result) {
		System.out.println("Test Started: ");
		
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Passed: "+result.getName());  //Using result.getName() we can see which Test got affected
		
	}

	public void onTestFailure(ITestResult result) {
		System.setProperty("org.uncommons.reportng.escape-output", "false");
		//System.out.println("Screenshot captured"+result.getName());
		Reporter.log("<a href=\"img.jpg\">Failed screenshot</a>");
		
		
	}

	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

}
