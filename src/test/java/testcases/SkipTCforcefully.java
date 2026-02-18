package testcases;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class SkipTCforcefully {
	
	
	@Test
	public void SkipTC()
	{
		throw new SkipException("Forcefully skippinf TC");
	}

}
