package com.nttdata.steps;

import com.nttdata.page.StorePage;
import org.openqa.selenium.WebDriver;

public class StoreSteps {

    private WebDriver driver;

    public StoreSteps(WebDriver driver){
        this.driver = driver;
    }

    public void goToStore(){
        driver.get("https://qalab.bensg.com/store");
    }

    public void clickSignIn(){
        driver.findElement(StorePage.signInButton).click();
    }

    public void clickCreateAccount(){
        driver.findElement(StorePage.createAccountLink).click();
    }

    public void fillRegistrationForm(){

        driver.findElement(StorePage.gender).click();

        driver.findElement(StorePage.firstName).sendKeys("Usuario");

        driver.findElement(StorePage.lastName).sendKeys("Demo");

        String emailRandom = "test" + System.currentTimeMillis() + "@gmail.com";

        driver.findElement(StorePage.email).sendKeys(emailRandom);

        driver.findElement(StorePage.password).sendKeys("Test123456@.");

        driver.findElement(StorePage.birthday).sendKeys("10/10/1990");

        driver.findElement(StorePage.termsCheck).click();

        driver.findElement(StorePage.privacyCheck).click();
    }

    public void clickSave(){
        driver.findElement(StorePage.saveButton).click();
    }

    public String getLoggedUser(){

        return driver.findElement(StorePage.loggedUser).getText();
    }

}