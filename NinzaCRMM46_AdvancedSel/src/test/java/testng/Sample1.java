package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample1 {

	@Test
	public void A1() {
		Reporter.log("Execute A1", true);
	}
	@Test
	public void a1() {
		Reporter.log("execute a1", true);
	}
	@Test
	public void AA() {
		Reporter.log("execute AA", true);
	}
	@Test
	public void aa() {
		Reporter.log("execute aa", true);
	}
	@Test
	public void bb() {
		Reporter.log("execute bb", true);
	}
	@Test
	public void BB() {
		Reporter.log("execute BB", true);
	}
}
