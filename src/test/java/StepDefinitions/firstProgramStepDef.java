package StepDefinitions;

import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class firstProgramStepDef {

	
	

@Given("User is on NetBanking landing page")
public void user_is_on_net_banking_landing_page() {
    // Write code here that turns the phrase above into concrete actions

}
@When("User login into application with user {string} and password {string}")
public void user_login_into_application_with_user_and_password(String username, String password) {
    // Write code here that turns the phrase above into concrete actions
    System.out.println("username: "+username +"  password: "+password);
}

@Then("Home page is displayed")
public void home_page_is_displayed() {
    // Write code here that turns the phrase above into concrete actions
   
}
@And("Cars are displayed")
public void cars_are_displayed() {
    // Write code here that turns the phrase above into concrete actions

}


@Given("setup and enter")
public void setup_and_enter() {
    // Write code here that turns the phrase above into concrete actions
  System.out.println("Backgroup given ");
}
@When("backgroun")
public void backgroun() {
    // Write code here that turns the phrase above into concrete actions
   
}
@Then("login done")
public void login_done() {
    // Write code here that turns the phrase above into concrete actions
   
}

@Given("User is on Practise website landing page")
public void user_is_on_practise_website_landing_page() {
  
}

@When("User user signup into application")
public void user_user_signup_into_application(DataTable dataTable) {
    // Write code here that turns the phrase above into concrete actions
    // For automatic transformation, change DataTable to one of
    // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
    // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
    // Double, Byte, Short, Long, BigInteger or BigDecimal.
    //
    // For other transformations you can register a DataTableType.
	for(int i =0;i<dataTable.asList().size();i++) {
		 System.out.println(dataTable.asList().get(i) +" from Data Table");
	}
   
}



@Given("User is on NetBanking landing page fail")
public void user_is_on_net_banking_landing_page_fail() {
    // Write code here that turns the phrase above into concrete actions

}
@When("User login into application with user {string} and password {string} fail")
public void user_login_into_application_with_user_and_password_fail(String string, String string2) {
    // Write code here that turns the phrase above into concrete actions

}
@Then("Home page is displayed fail")
public void home_page_is_displayed_fail() {
    // Write code here that turns the phrase above into concrete actions

}
@Then("Cars are displayed fail")
public void cars_are_displayed_fail() {
    // Write code here that turns the phrase above into concrete actions
  Assert.assertFalse(true);
}

}
