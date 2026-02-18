package Parameterization;

import java.io.IOException;
import java.util.Hashtable;
import utils.ExcelUtilsHashtable;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;



public class ParameterizationExcelHastable {
	
	@Test(dataProvider="getData")
	public void Login(Hashtable<String, String> data)
	{

		System.out.println(data.get("username")+"   "+(data.get("password")));
		System.out.println(data);
	}
	
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		return ExcelUtilsHashtable.readExcelAsHashTable("C:\\\\Users\\\\unnim\\\\OneDrive\\\\Documents\\\\JavaPlaywright\\\\TestNG\\\\src\\\\main\\\\java\\\\TestData\\\\SampleExcel.xlsx", "Sheet1");
		
	}

}
