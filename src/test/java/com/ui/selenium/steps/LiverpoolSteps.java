package com.ui.selenium.steps;

import com.ui.selenium.hooks.Hooks;
import com.ui.selenium.pages.HomePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;


public class LiverpoolSteps {

    private HomePage home;

    @Given("the user open the website")
    public void openWebsite() {
        Hooks.driver.get("https://www.liverpool.com.mx/");
        System.out.println("opening browser");
    }

    @And("select categories button")
    public void categoriesList() throws InterruptedException {
         home = new HomePage(   Hooks.driver);
         home.selectCategories();
         Thread.sleep(3000);
    }


}
