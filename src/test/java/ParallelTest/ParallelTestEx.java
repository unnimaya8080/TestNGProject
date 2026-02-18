package ParallelTest;

import java.util.Date;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParallelTestEx {
	
	@Parameters({"browser"})               // here the test is executed parallelly 
	@Test
	public void parallelTesting(String b)
	{
		Date d = new Date();
		System.out.println(b+"    "+d);
	}

}
