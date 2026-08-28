package StepDefinitions;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;

public class Hooks {

	
	@BeforeAll()
	public static void netBankingLogins() {
		System.out.println("Before ALL: Set up the entries in netbanking database");
	}
	
	
	
	
	@BeforeStep("@NetBanking")
	public void netBankingLoginstep() {
		System.out.println("Beforestep:Set up the entries in netbanking database");
	}
	


	
	
	@Before("@NetBanking")
	public void netBankingLogin() {
		System.out.println("Before:Set up the entries in netbanking database");
	}
	
	
	public void mortgageSetup() {
		System.out.println("Set up the entries in mortgage database");
	}


}
