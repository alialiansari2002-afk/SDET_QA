package TestNG;

import org.testng.annotations.Test;

public class SignupTest {
	
	@Test(priority=1, groups= {"regression"})
	void SignupByEmail() {
		System.out.println("Signup By Email");
	}
	@Test(priority=1, groups= {"regression"})
	void SignupByFacebook() {
		System.out.println("Signup By Facebook");
	}
	@Test(priority=1, groups= {"regression"})
	void SignupByTwitter() {
		System.out.println("Signup By Twitter");
}

}
