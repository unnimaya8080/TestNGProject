package ParallelTest;

import java.util.Date;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ParallelTestUsingDataProvider {
	
	@Test(dataProvider="getData")
	public void BrowserTest(String b) 
	{
		Date d= new Date();
		System.out.println(b+"   "+d);
	}
	
	
	
	@DataProvider(parallel=true)    //By providing parallel=true we are enabling parallel execution
	public Object[][] getData()
	{
		return new Object[][]
				{
			{"chrome"},
			{"firefox"}
			
				};
		
	}

}
