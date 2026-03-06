package com.nttdata.stepsdefinitions;

import com.nttdata.steps.StoreSteps;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.*;

public class StoreStepsDef {

    private WebDriver driver;

    private StoreSteps storeSteps(WebDriver driver){
        return new StoreSteps(driver);
    }

    @Given("estoy en la página de la tienda")
    public void estoy_en_la_pagina_de_la_tienda() {

        driver = getDriver();

        storeSteps(driver).goToStore();

        screenShot();
    }

    @When("doy click en la opción iniciar sesión")
    public void click_login() {

        storeSteps(driver).clickSignIn();

        esperaImplicita();

        screenShot();
    }

    @And("doy click en el link text cree una cuenta aquí")
    public void click_create_account() {

        storeSteps(driver).clickCreateAccount();

        esperaImplicita();

        screenShot();
    }

    @And("lleno los campos del formulario para el registro")
    public void fill_form() {

        storeSteps(driver).fillRegistrationForm();

        screenShot();
    }

    @And("doy click en el botón guardar")
    public void click_save() {

        storeSteps(driver).clickSave();

        esperaImplicita();

        screenShot();
    }

    @Then("debería visualizar mi usuario logeado en la pantalla")
    public void validate_login() {

        String user = storeSteps(driver).getLoggedUser();

        Assertions.assertTrue(user.length() > 0);

        screenShot();
    }

}