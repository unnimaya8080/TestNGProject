package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCaseDependencies extends BeforeAndAfterSuiteAnnotation {
	
// If one testcase depends on the other ie, it will be passed once the other is passed it is achived via dependsOnMethods="" dependancy
	
	
	@Test(priority=1)
	public void Login() {
		System.out.println("user logged in");
		Assert.fail("Forcefully failing the test");  //Since 1st TC failed the 2nd TC also fails as it depends on the first TC method
	}
	
	
	@Test(priority=2,dependsOnMethods="Login")
	public void Search()
	{
		System.out.println("Searching products");
	}
	
	
	@Test(priority=3,alwaysRun=true)  // this make sure that TC will always run even if it fails
	public void Addtocart()
	{
		System.out.println("Added to cart");
	}
}
