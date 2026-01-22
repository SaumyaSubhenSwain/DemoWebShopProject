package AdvancedSelenium;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethods {

	@Test
	public void createAccount() {
		Reporter.log("Accoiunt created successfully", true);

	}

	@Test(dependsOnMethods = "createAccount")
	public void editAccount() {
		Reporter.log("Accoiunt edited successfully", true);

	}

	@Test(dependsOnMethods = "editAccount")
	public void deleteAccount() {
		Reporter.log("Accoiunt deleted successfully", true);

	}

}