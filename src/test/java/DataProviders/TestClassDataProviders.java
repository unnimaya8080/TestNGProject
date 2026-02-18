package DataProviders;

import org.testng.annotations.Test;

public class TestClassDataProviders {
	
	
	@Test(dataProvider = "Info", dataProviderClass = DataProviders.class)
	public void infoNeeded(String fName, String lName, String Age )
	{
		System.out.println(fName+"   "+lName+"   "+Age);
	}
	

}
