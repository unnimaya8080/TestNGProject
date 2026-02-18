package Parameterization;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersFromTestNGxml {
	
	
	@Parameters({"browser"})
	@Test
	public void getBrowserName(String browser)
	{
		
		System.out.println(browser);
	}
	
	

}
