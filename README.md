# Testes Selenium Cucumber Swag Labs

Projeto de testes automatizados para o site [Swag Labs](https://www.saucedemo.com/) usando Selenium WebDriver, Cucumber e JUnit 4.

## Tecnologias

- Java 21
- Maven
- Selenium WebDriver 4.23.0
- Cucumber 7.18.0
- JUnit 4.13.2
- ChromeDriver via Selenium Manager

## Pré-requisitos

- Java 21 instalado e configurado no `PATH`
- Maven instalado e configurado no `PATH`
- Google Chrome instalado
- Acesso à internet para abrir o Swag Labs e baixar dependências

Confira as versões instaladas:

```bash
java -version
mvn -version
```

## Executando os testes

Abra o terminal na pasta que contém o `pom.xml`:

```bash
cd testes-selenium-cucumber-swaglabs
mvn test
```

O comando correto é `mvn test`, no singular. O projeto está configurado para executar `TestRunner.java` pelo Maven Surefire.

## Relatório

Após a execução, o relatório HTML é gerado em:

```text
target/cucumber-report.html
```

Os resultados detalhados do Surefire ficam em:

```text
target/surefire-reports/
```

## Estrutura do projeto

```text
src/
└── test/java/com/oseas/
    ├── features/
    │   ├── login.feature
    │   └── produtos.feature
    ├── hooks/
    │   └── Hooks.java
    ├── pages/
    │   ├── LoginPage.java
    │   └── ProdutosPage.java
    ├── runners/
    │   └── TestRunner.java
    └── steps/
        ├── LoginSteps.java
        └── ProdutosSteps.java
```

## Organização dos testes

### Features

Os arquivos `.feature` descrevem os comportamentos em Gherkin. Como os cenários estão em português, eles começam com:

```gherkin
# language: pt
```

A feature de produtos utiliza `Esquema do Cenário` e `Exemplos` para executar o mesmo fluxo com diferentes dados.

### Steps

As classes em `steps` conectam as frases do Gherkin às ações Java. Elas devem orquestrar o fluxo e delegar os detalhes da interface aos Page Objects.

### Page Objects

As classes em `pages` concentram locators e ações de cada tela. Isso evita espalhar chamadas `driver.findElement(...)` pelos steps e facilita a manutenção quando a interface muda.

### Hooks

`Hooks.java` controla o ciclo de vida do navegador:

- `@Before`: inicia o Chrome antes de cada cenário.
- `@After`: fecha o navegador depois de cada cenário.

### Runner

`TestRunner.java` configura:

- localização dos arquivos `.feature`;
- pacotes de steps e hooks em `glue`;
- saída no console;
- relatório HTML.

O `glue` usa nomes de pacotes Java, por exemplo:

```java
glue = { "com.oseas.steps", "com.oseas.hooks" }
```

Não use caminhos como `src/test/java/com/oseas/steps` no `glue`.

## Cenários cobertos

- Login com usuários válidos e bloqueados
- Visualização da lista de produtos
- Validação das informações dos produtos
- Adição e remoção de produtos do carrinho
- Contagem de itens no carrinho
- Ordenação por nome
- Ordenação por preço
- Acesso aos detalhes de um produto

## Solução de problemas

### `FeatureParserException`

Verifique se o arquivo em português possui a diretiva na primeira linha:

```gherkin
# language: pt
```

Use as palavras-chave em português, como `Funcionalidade`, `Contexto`, `Cenário`, `Dado`, `Quando` e `Então`.

### `UndefinedStepException`

A frase do `.feature` precisa corresponder exatamente à expressão da anotação Java. Por exemplo:

```gherkin
Então devo ver "resultado"
```

corresponde a:

```java
@Então("devo ver {string}")
```

### Maven não encontra o projeto

Execute o comando na pasta onde está o `pom.xml`. Use `mvn test`, e não `mvn tests`.

### Aviso de CDP do Selenium

O aviso `Unable to find CDP implementation matching ...` indica que a versão do Chrome pode ser mais nova que a implementação CDP disponível na versão do Selenium. Se os testes continuarem passando, o aviso não é uma falha funcional.

## Resultado esperado

Uma execução bem-sucedida termina com uma saída semelhante a:

```text
Tests run: 12, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```
