package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsTestNG {
	
/*
 * Instead of using if, else we can make use of assertions to check if actual and expected are correct.
 */

	
	@Test
	public void AssertionsTest()
	{
		String expectedTitle="Welcome";
		String actualTitle="come";
		Assert.assertEquals(actualTitle, expectedTitle);

// We can forcefully fail(or pass) a test using Assert.fail() method, which only takes boolean value(ex if user not logged in don't start search)
		
		
/**		Assert.assertTrue(isElementPresent("xpath")); **/
	}
}
