package com.oseas.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProdutosPage {
    private WebDriver driver;

    // locators

    private final String SELETOR_ITEM_PRODUTO = ".inventory_item";
    private final String SELETOR_NOME_PRODUTO = ".inventory_item_name";
    private final String SELETOR_DESC_PRODUTO = ".inventory_item_desc";
    private final String SELETOR_PRECO_PRODUTO = ".inventory_item_price";
    private final String SELETOR_BOTAO_CARRINHO = "button.btn_inventory";
    private final String SELETOR_BADGE_CARRINHO = ".shopping_cart_badge";
    private final String SELETOR_ORDENACAO = ".product_sort_container";

    public ProdutosPage(WebDriver driver) {
        this.driver = driver;
    }

    // retorna lista de produtos
    public List<WebElement> obterListaDeProdutos() {
        return driver.findElements(By.cssSelector(SELETOR_ITEM_PRODUTO));
    }

    // retorna nome do produto
    public String obterNomeProduto(WebElement produto) {
        return produto.findElement(By.cssSelector(SELETOR_NOME_PRODUTO)).getText();
    }

    // retorna descrição do produto
    public String obterDescricaoProduto(WebElement produto) {
        return produto.findElement(By.cssSelector(SELETOR_DESC_PRODUTO)).getText();
    }

    // retorna preço do produto
    public String obterPrecoProduto(WebElement produto) {
        return produto.findElement(By.cssSelector(SELETOR_PRECO_PRODUTO)).getText();
    }

    // clica no botão de adicionar ao carrinho
    public void clicarBotaoAdicionarAoCarrinho(WebElement produto) {
        produto.findElement(By.cssSelector(SELETOR_BOTAO_CARRINHO)).click();
    }

    // retorna quantidade de itens no carrinho
    public int obterQuantidadeItensNoCarrinho() {
        if (driver.findElements(By.cssSelector(SELETOR_BADGE_CARRINHO)).isEmpty()) {
            return 0;
        }

        String quantidade = driver.findElement(By.cssSelector(SELETOR_BADGE_CARRINHO)).getText();
        return Integer.parseInt(quantidade);
    }

    // seleciona opção de ordenação
    public void selecionarOpcaoOrdenacao(String opcao) {
        WebElement dropdown = driver.findElement(By.cssSelector(SELETOR_ORDENACAO));
        dropdown.click();
        dropdown.findElement(By.xpath("//option[text()='" + opcao + "']")).click();
    }

    // verifica se a lista de produtos está ordenada por preço crescente
    public boolean estaOrdenadaPorPrecoCrescente() {
        List<WebElement> produtos = obterListaDeProdutos();
        double precoAnterior = 0.0;

        for (WebElement produto : produtos) {
            String precoTexto = obterPrecoProduto(produto).replace("$", "");
            double precoAtual = Double.parseDouble(precoTexto);

            if (precoAtual < precoAnterior) {
                return false;
            }
            precoAnterior = precoAtual;
        }
        return true;

    }

    public boolean estaOrdenadaPorNomeCrescente() {
        List<WebElement> produtos = obterListaDeProdutos();
        String nomeAnterior = "";

        for (WebElement produto : produtos) {
            String nomeAtual = obterNomeProduto(produto);
            if (nomeAtual.compareToIgnoreCase(nomeAnterior) < 0) {
                return false;
            }
            nomeAnterior = nomeAtual;
        }
        return true;
    }
}
