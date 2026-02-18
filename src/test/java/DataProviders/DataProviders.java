package DataProviders;

import org.testng.annotations.DataProvider;

public class DataProviders {

	/*
	 * Instead of writing the code for Test and DataProviders in the same class, we
	 * can have a seperate class for dataproviders and while writing the code for
	 * test we have to mention the class of the dataproviders along with @Test Also
	 * we have multiple dataproviders and give different names to it
	 * Then we have seperate Test class and call the data provider by it's name
	 * 			ex:-  @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
	 *  
	 */
	
	//Here we have two data providers


	@DataProvider(name = "LoginData")
	public Object[][] getData1() {
		return new Object[][] 
				{ 
				{ "user1@gmail.com", "user1" }, 
				{ "user2@gmail.com", "user2" },
				{ "user3@gmail.com", "user3" }
				};
	}
	
	
	@DataProvider(name="Info")
	public Object[][] CandidateInfo()
	{
		return new Object[][]
				{
			{"Tim","Smith","25"},
			{"Ron","Joe","28"},
			{"Chloe","Cooper","35"}
			
				};
		
	}
	
	
	
	

}
