package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

	/*skip classes will not mentioned 
	as when we give enabled=false testng wont 
	consider it as test srcipt
	 */
public class Enabled {

	@Test(enabled=false)
	public void cricket()
	{
		Reporter.log("play cricket",true);
	}
	
	@Test(priority = 3)
	public void basketball()
	{
		Reporter.log("play basketball",true);
	}
	
	@Test(priority = 1,enabled=true)
	public void hockey()
	{
		Reporter.log("play hockey",true);
	}
	
	@Test(priority = 2,enabled=true)
	public void football()
	{
		Reporter.log("play football",true);
	}
	
	@Test(priority=-1,enabled=false)
	public void baseball()
	{
		Reporter.log("play baseball",true);
	}
}
