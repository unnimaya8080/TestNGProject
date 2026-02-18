package Parameterization;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestParameterization {

	@Test(dataProvider = "getData")        //add (dataProvider = "getData") along with @Test
	public void Login(String username, String password) {
		System.out.println(username + "   " + password);
	}

	@DataProvider // It has the method that provides data to the Test method. It always return 2D object (Object[][]) not void

	public Object[][] getData() {
		return new Object[][] {
			{"username1","password1"},
			{"username2","password2"},
			{"username3","password3"},
			{"yyy","f5yt5y"}
		};

	}

}
