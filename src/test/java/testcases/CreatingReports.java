package testcases;

public class CreatingReports {
	
	
	/*
	 * 1. In order to create html reports another method is to add the Reportng dependancy (in pom file) from maven repository
	 * 
	 * 2. In the suite class (here testng2.xml) add the reportng class 
	 * 		<listener class-name="org.uncommons.reportng.HTMLReporter"></listener>
	 * 
	 * 3. Now add the google guice library dependancy from mvn repositiry to your pom file
	 * 
	 * 4. In the listener file below the onTestFailure() method add the following command
	 * 		System.setProperty("org.uncommons.reportng.escape-output", "false");
	 * 
	 * 5. below the test-output>html> there is index.html open it in browser and see the report
	 * 
	 * 
	 */

}
