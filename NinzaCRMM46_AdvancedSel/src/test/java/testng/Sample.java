package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Sample {

	@Test(priority = -2)
	public void zepto() {
		Reporter.log("order from zepto", true);
	}
	@Test(priority = -1)
	public void amazon() {
		Reporter.log("order from amazon", true);
	}
	@Test(priority = 0)
	public void blinkit() {
		Reporter.log("order from blinkit", true);
	}
	@Test(priority = 1)
	public void swiggyInstamart() {
		Reporter.log("order from swiggyInstamart", true);
	}
	@Test(priority = 2)
	public void milkBasket() {
		Reporter.log("order from milkBasket", true);
	}
	@Test(priority = 3)
	public void flipkartMinutes() {
		Reporter.log("order from flipkartMinutes", true);
	}
}
