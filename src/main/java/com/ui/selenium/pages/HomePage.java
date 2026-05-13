package com.ui.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



public class HomePage extends BasePage {
    private final By categoriesButton = By.cssSelector("[data-testid='blt26617d4f2e17657d-header-button-category']");
//    private final By manoptions = By.cssSelector();
//    private final By Cinturonesoption = By.cssSelector();
//    private final By ImagecinturonPE = By.cssSelector();
//    private final By AddButton = By.cssSelector();
//    private final By BuyButton = By.cssSelector();

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void selectCategories(){
        click(categoriesButton);
    }

//    public void selectman(){
//        click(manoptions);
//    }
//
//    public void selectCinturon(){
//        click(Cinturonesoption);
//    }
//
//    public void selectImage(){
//        click(ImagecinturonPE);
//    }
//
//    public void selectAddButton(){
//        click(AddButton);
//    }
//
//    public void selectBuyButton(){
//        click(BuyButton);
//    }
}
