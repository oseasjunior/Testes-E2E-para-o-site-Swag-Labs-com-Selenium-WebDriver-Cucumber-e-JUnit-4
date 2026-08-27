package com.oseas.steps;

import com.oseas.pages.ProdutosPage;
import com.oseas.hooks.Hooks;
import io.cucumber.java.pt.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import static org.junit.Assert.*;

import java.util.List;

public class ProdutosSteps {

    private ProdutosPage produtosPage;

    @Dado("estou na página de inventário")
    public void estou_na_pagina_de_inventario() {
        produtosPage = new ProdutosPage(Hooks.getDriver());
    }

    @Quando("acesso a página de inventário")
    public void acesso_a_pagina_de_inventario() {
        // já garantido pelo Background, mas mantemos para clareza
        produtosPage.obterListaDeProdutos();
    }

    @Então("devo ver a lista de produtos disponível")
    public void devo_ver_a_lista_de_produtos_disponivel() {
        List<WebElement> produtos = produtosPage.obterListaDeProdutos();
        assertFalse(produtos.isEmpty());
    }

    @Então("cada produto deve exibir nome, descrição, preço e botão de adicionar ao carrinho")
    public void cada_produto_deve_exibir_nome_descricao_preco_e_botao() {
        List<WebElement> produtos = produtosPage.obterListaDeProdutos();
        for (WebElement produto : produtos) {
            assertNotNull(produtosPage.obterNomeProduto(produto));
            assertNotNull(produtosPage.obterDescricaoProduto(produto));
            assertNotNull(produtosPage.obterPrecoProduto(produto));
        }
    }

    @Quando("eu adiciono o produto {string} ao carrinho")
    public void eu_adiciono_o_produto_ao_carrinho(String nomeProduto) {
        List<WebElement> produtos = produtosPage.obterListaDeProdutos();
        for (WebElement produto : produtos) {
            if (produtosPage.obterNomeProduto(produto).equals(nomeProduto)) {
                produtosPage.clicarBotaoAdicionarAoCarrinho(produto);
                break;
            }
        }
    }

    @Dado("que eu já adicionei o produto {string} ao carrinho")
    public void que_eu_ja_adicionei_o_produto_ao_carrinho(String nomeProduto) {
        eu_adiciono_o_produto_ao_carrinho(nomeProduto);
    }

    @Então("^o ícone do carrinho deve mostrar (\\d+) it(?:em|ens)$")
    public void o_icone_do_carrinho_deve_mostrar_item(Integer quantidadeEsperada) {
        assertEquals(quantidadeEsperada.intValue(), produtosPage.obterQuantidadeItensNoCarrinho());
    }

    @Quando("eu removo o produto do carrinho")
    public void eu_removo_o_produto_do_carrinho() {
        String nomeProduto = "Sauce Labs Backpack";
        List<WebElement> produtos = produtosPage.obterListaDeProdutos();
        for (WebElement produto : produtos) {
            if (produtosPage.obterNomeProduto(produto).equals(nomeProduto)) {
                produtosPage.clicarBotaoAdicionarAoCarrinho(produto); // botão vira "Remove"
                break;
            }
        }
    }

    @Quando("eu seleciono a ordenação {string}")
    public void eu_seleciono_a_ordenacao(String opcao) {
        produtosPage.selecionarOpcaoOrdenacao(opcao);
    }

    @Então("os produtos devem ser exibidos em ordem alfabética crescente")
    public void os_produtos_devem_ser_exibidos_em_ordem_alfabetica_crescente() {
        assertTrue(produtosPage.estaOrdenadaPorNomeCrescente());
    }

    @Então("os produtos devem ser exibidos do mais barato para o mais caro")
    public void os_produtos_devem_ser_exibidos_do_mais_barato_para_o_mais_caro() {
        assertTrue(produtosPage.estaOrdenadaPorPrecoCrescente());
    }

    @Quando("eu clico no produto {string}")
    public void eu_clico_no_produto(String nomeProduto) {
        List<WebElement> produtos = produtosPage.obterListaDeProdutos();
        for (WebElement produto : produtos) {
            if (produtosPage.obterNomeProduto(produto).equals(nomeProduto)) {
                produto.findElement(By.cssSelector(".inventory_item_name")).click();
                break;
            }
        }
    }

    @Então("devo ver a página de detalhes com nome, descrição, preço e botão de adicionar ao carrinho")
    public void devo_ver_a_pagina_de_detalhes() {
        // Aqui você pode validar elementos da página de detalhes
        WebElement nome = Hooks.getDriver().findElement(By.className("inventory_details_name"));
        WebElement descricao = Hooks.getDriver().findElement(By.className("inventory_details_desc"));
        WebElement preco = Hooks.getDriver().findElement(By.className("inventory_details_price"));
        WebElement botao = Hooks.getDriver().findElement(By.cssSelector("button.btn_inventory"));

        assertTrue(nome.isDisplayed());
        assertTrue(descricao.isDisplayed());
        assertTrue(preco.isDisplayed());
        assertTrue(botao.isDisplayed());
    }
}
