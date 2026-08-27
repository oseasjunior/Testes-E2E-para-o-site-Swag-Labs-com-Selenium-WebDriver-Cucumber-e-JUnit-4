# language: pt
Funcionalidade: Inventário de produtos no Swag Labs

Contexto:
Dado que estou logado com usuário "standard_user" e senha "secret_sauce"
E estou na página de inventário

Cenário: Visualizar lista de produtos
Quando acesso a página de inventário
Então devo ver a lista de produtos disponível
E cada produto deve exibir nome, descrição, preço e botão de adicionar ao carrinho

Cenário: Adicionar produto ao carrinho
Quando eu adiciono o produto "Sauce Labs Backpack" ao carrinho
Então o ícone do carrinho deve mostrar 1 item

Cenário: Remover produto do carrinho
Dado que eu já adicionei o produto "Sauce Labs Backpack" ao carrinho
Quando eu removo o produto do carrinho
Então o ícone do carrinho deve mostrar 0 itens

Cenário: Ordenar produtos por nome
Quando eu seleciono a ordenação "Name (A to Z)"
Então os produtos devem ser exibidos em ordem alfabética crescente

Cenário: Ordenar produtos por preço
Quando eu seleciono a ordenação "Price (low to high)"
Então os produtos devem ser exibidos do mais barato para o mais caro

Cenário: Acessar detalhes de um produto
Quando eu clico no produto "Sauce Labs Bike Light"
Então devo ver a página de detalhes com nome, descrição, preço e botão de adicionar ao carrinho
