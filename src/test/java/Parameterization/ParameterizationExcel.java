package Parameterization;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utils.ExcelUtils;
public class ParameterizationExcel {

	
	@Test(dataProvider="getData")
	public void Login(String username, String password)
	{
		System.out.println(username+"   "+password);
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		return ExcelUtils.readExcel("C:\\\\Users\\\\unnim\\\\OneDrive\\\\Documents\\\\JavaPlaywright\\\\TestNG\\\\src\\\\main\\\\java\\\\TestData\\\\SampleExcel.xlsx", "Sheet1");
		
	}

	
	
	
}
