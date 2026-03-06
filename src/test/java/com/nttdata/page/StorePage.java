package com.nttdata.page;

import org.openqa.selenium.By;

public class StorePage {

    public static By signInButton = By.linkText("Iniciar sesión");

    public static By createAccountLink = By.linkText("¿No tiene una cuenta? Cree una aquí");

    public static By gender = By.id("field-id_gender-2");

    public static By firstName = By.id("field-firstname");

    public static By lastName = By.id("field-lastname");

    public static By email = By.id("field-email");

    public static By password = By.id("field-password");

    public static By birthday = By.id("field-birthday");

    public static By privacyCheck = By.name("customer_privacy");

    public static By termsCheck = By.name("psgdpr");

    public static By saveButton = By.cssSelector("button[data-link-action='save-customer']");

    public static By loggedUser = By.cssSelector(".account");
}