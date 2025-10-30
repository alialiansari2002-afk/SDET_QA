package TestNG;

import org.testng.annotations.Test;

public class Payment {
	
	@Test(priority=1, groups={"sanity","regression","functional"})
	void paymentInRupee() {
		System.out.println("payment in rupees");
	}
	@Test(priority=2, groups={"sanity","regression","functional"})
	void paymentInDollar() {
		System.out.println("payment in Dollar");
	}
	

}
