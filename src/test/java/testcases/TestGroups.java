package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestGroups extends BeforeAndAfterSuiteAnnotation{
	
//We can classify the test cases into diffrent gropus based on our requirement
//In the suite (.xml file) we just need to add a tag <groups> and <run> and the mention which group to include/exclude
	
	
	@Test(priority=1, groups= {"regression","smoke"})
	public void Login() {
		System.out.println("user logged in");
	Assert.fail("Forcefully failing the test");  
	}
	
	
	@Test(priority=2,dependsOnMethods="Login", groups= {"regression"})
	public void Search()
	{
		System.out.println("Searching products");
	}
	
	
	@Test(priority=3,alwaysRun=true, groups= {"smoke"})  
	public void Addtocart()
	{
		System.out.println("Added to cart");
	}
}
