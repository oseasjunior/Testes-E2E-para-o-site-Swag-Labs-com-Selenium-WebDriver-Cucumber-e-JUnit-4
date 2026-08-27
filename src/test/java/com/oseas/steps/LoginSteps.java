package com.oseas.steps;

import com.oseas.pages.LoginPage;
import com.oseas.hooks.Hooks;
import io.cucumber.java.pt.*;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertEquals;

public class LoginSteps {

    private LoginPage loginPage;

    @Dado("que estou logado com usuário {string} e senha {string}")
    public void que_estou_logado_com_usuario_e_senha(String usuario, String senha) {
        loginPage = new LoginPage(Hooks.getDriver());
        loginPage.acessarPaginaLogin();
        loginPage.fazerLogin(usuario, senha);
    }

    @Dado("que estou na página de login")
    public void que_estou_na_pagina_de_login() {
        loginPage = new LoginPage(Hooks.getDriver());
        loginPage.acessarPaginaLogin();
    }

    @Quando("eu insiro usuário {string} e senha {string}")
    public void eu_insiro_usuario_e_senha(String usuario, String senha) {
        loginPage.preencherUsuario(usuario);
        loginPage.preencherSenha(senha);
    }

    @E("clico no botão de login")
    public void clico_no_botao_de_login() {
        loginPage.clicarBotaoLogin();
    }

    @Então("devo ver {string}")
    public void devo_ver_resultado(String resultadoEsperado) {
        if (resultadoEsperado.equals("Epic sadface: Sorry, this user has been locked out.")) {
            assertEquals(resultadoEsperado, loginPage.obterMensagemErro());
            return;
        }

        assertTrue(loginPage.estaNaPaginaProdutos());
    }

    @Então("devo ver a página inicial com produtos")
    public void devo_ver_a_pagina_inicial_com_produtos() {
        assertTrue(loginPage.estaNaPaginaProdutos());
    }

    @Então("devo ver a mensagem de erro {string}")
    public void devo_ver_a_mensagem_de_erro(String mensagemEsperada) {
        String mensagem = loginPage.obterMensagemErro();
        assertEquals(mensagemEsperada, mensagem);
    }
}
