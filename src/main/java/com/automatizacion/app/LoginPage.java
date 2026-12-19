package com.automatizacion.app;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username){
        writeInput(usernameInput, username);
    }

    public void enterPassword(String password){
        writeInput(passwordInput, password);
    }

    public void clickLoginButton(){
        click(loginButton);
    }
}
