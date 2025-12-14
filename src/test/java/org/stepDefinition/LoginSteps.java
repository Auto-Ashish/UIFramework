package org.stepDefinition;

import com.baseclass.BaseClass;
import com.pages.LoginPage;
import com.utility.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

/**
 * Author: Ashish
 * Date: 08/12/25
 * Description: TODO
 */


    public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("user opens the application")
    public void user_opens_the_application() {
        BaseClass.getDriver().get(ConfigReader.get("baseUrl"));
    }

    @Then("user enters search keyword {string}")
    public void user_enters_search_keyword(String text) throws InterruptedException {
        loginPage.enterSearch(text);
    }

    @Then("user gets the list of all items")
    public void userGetsTheListOfAllItems() {
        loginPage.getItemList();
    }
}
