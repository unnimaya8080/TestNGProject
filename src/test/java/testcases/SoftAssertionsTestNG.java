package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;



public class SoftAssertionsTestNG extends BeforeAndAfterSuiteAnnotation {
	
	
//Assertions can be hard assertions(general) or softassertions
//We can handlu multiple failures using softasserion bcz in hard assertion once the assertion fails it wont execute further
//In soft assertions we have to create an object for SoftAssert class
	
	@Test
	public void softassertions()
	{
	String actualTitle= "Welcome";
	String expectedTitle="WelcomeHome";
	//1st assertion (failed)
	SoftAssert softassert=new SoftAssert();
	softassert.assertEquals(actualTitle, expectedTitle);
	System.out.println("Validating title");
	
	//2nd assertion (failed)
	System.out.println("Validating image");
	softassert.assertEquals(false, true,"Wrong image");
	
	
	//3rd assertion (failed)
	System.out.println("Validating content");
	softassert.assertEquals(false, true,"Wrong content");
	
	
	
	softassert.assertAll();   //iF we dont give this the testcase will be passed even if the assertions fail
	
	}
	
	


}
