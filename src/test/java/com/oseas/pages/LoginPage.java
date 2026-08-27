package com.oseas.pages;

import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertEquals;

import org.openqa.selenium.By;

public class LoginPage {
    private WebDriver driver;

    private final String URL = "https://www.saucedemo.com/";
    private final String CMP_USERNAME = "user-name";
    private final String CMP_PASSWORD = "password";
    private final String CMP_LOGIN_BUTTON = "login-button";

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void acessarPaginaLogin() {
        driver.get(URL);
    }

    public void preencherUsuario(String usuario) {
        driver.findElement(By.id(CMP_USERNAME)).sendKeys(usuario);
    }

    public void preencherSenha(String senha) {
        driver.findElement(By.id(CMP_PASSWORD)).sendKeys(senha);
    }

    public void clicarBotaoLogin() {
        driver.findElement(By.id(CMP_LOGIN_BUTTON)).click();
    }

    public void fazerLogin(String usuario, String senha) {
        preencherUsuario(usuario);
        preencherSenha(senha);
        clicarBotaoLogin();
    }

    public boolean estaNaPaginaProdutos() {
        String pageTitle = driver.getTitle();
        assertEquals("Swag Labs", pageTitle);
        return true;
    }

    public String obterMensagemErro() {
        return driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
    }

}
