# esDepuracao: Uma API de Depuracao por Anotacoes para Java

## Visao Geral

A **esDepuracao** e uma API de depuracao leve e poderosa para Java, projetada para facilitar a inspecao de objetos e o registro de informacoes de forma estruturada e configuravel. Inspirada pela necessidade de uma saida de log mais informativa em aplicacoes de engenharia e ciencia, a API utiliza anotacoes para extrair e formatar dados de seus objetos, enviando-os para diversas saidas como o console, arquivos ou uma interface grafica Swing.

O projeto foi desenvolvido com foco em simplicidade e extensibilidade, permitindo que desenvolvedores configurem facilmente o nivel, o formato e o destino das mensagens de depuracao sem poluir o codigo da aplicacao com chamadas `System.out.println()`.

![Screenshot da Saida Swing](screenshot/saidaswing.png) 
![Screenshot da Saida Console](screenshot/saidaconsole.png) 

---

## Funcionalidades Principais

- **Depuracao Declarativa com Anotacoes:** Inspecione o estado dos objetos simplesmente anotando seus campos com `@Depurar`, `@DepurarCalculo`, `@DepurarMatriz` e `@DepurarStatus`.
- **Saidas Multiplas e Configuraveis:**
  - **`SaidaConsole`:** Exibe a depuracao no console, com suporte a cores para melhor legibilidade.
  - **`SaidaArquivo`:** Salva o log de depuracao em um arquivo de texto.
  - **`SaidaSwing`:** Apresenta a depuracao em uma janela grafica dedicada.
- **Formatadores Flexiveis:** Controle a aparencia da saida com diferentes formatadores.
  - **`FormatadorPadrao`:** Uma saida simples e direta.
  - **`FormatadorTabela`:** Alinha os dados em colunas, ideal para matrizes e dados numericos.
- **Configuracao Centralizada:** A classe `GerenciadorDepuracao` atua como um ponto unico para configurar o comportamento da API (tipo de saida, nivel de log, formatador).
- **Controle de Nivel:** Filtre as mensagens de depuracao com niveis como `INFO`, `AVISO` e `ERRO`.
- **Processamento Automatico:** O `ProcessadorDepuracao` usa reflexao para ler as anotacoes e os valores dos campos de um objeto e gerar a saida de forma automatica.

---

## Tecnologias Utilizadas

- **Java 17+:** Desenvolvido utilizando recursos modernos da linguagem Java.
- **Swing:** Utilizado para a implementacao da saida em interface grafica (`SaidaSwing`).
- **Maven:** Ferramenta para gerenciamento de dependencias e automacao do build do projeto.

---

## Arquitetura

A API e estruturada em modulos coesos para garantir a separacao de responsabilidades e facilitar a extensao:

- **`nucleo`:** Contem as classes centrais da API.
  - `GerenciadorDepuracao`: Facade para configuracao global da depuracao.
  - `ProcessadorDepuracao`: Motor que processa os objetos anotados via reflexao.
  - `SaidaDepuracao`, `FormatadorDepuracao`: Interfaces que definem os contratos para extensoes de saida e formatacao.
  - Enums como `TipoSaida`, `NivelDepuracao`, `CorDepuracao`.
- **`anotacoes`:** Define as anotacoes (`@Depurar`, `@DepurarCalculo`, etc.) que sao a interface publica para o desenvolvedor marcar o codigo.
- **`saidas`:** Contem as implementacoes concretas da interface `SaidaDepuracao` (`SaidaConsole`, `SaidaArquivo`, `SaidaSwing`).
- **`formatadores`:** Contem as implementacoes concretas da interface `FormatadorDepuracao` (`FormatadorPadrao`, `FormatadorTabela`).
- **`exemplos`:** Classes que demonstram o uso pratico da API.

---

## Como Usar

### 1. Anote sua Classe

Adicione anotacoes de depuracao aos campos que voce deseja inspecionar.

```java
// Exemplo de uma classe de calculo anotada
@Depurar(rotulo = "Calculo de Viga", cor = CorDepuracao.VERDE)
public class TesteCalculoViga {

    @DepurarCalculo(rotulo = "Momento fletor maximo", unidade = "kN.m", casasDecimais = 2)
    private double momentoMaximo = 1250.3478;

    @DepurarStatus(rotulo = "Verificacao da flecha", cor = CorDepuracao.VERMELHO)
    private String statusFlecha = "Nao Atende";
}
```

### 2. Configure e Processe

No ponto de entrada da sua aplicacao ou em um metodo de teste, configure o gerenciador e peca para ele processar uma instancia do seu objeto.

```java
public static void main(String[] args) {
    // 1. Configura a saida desejada (CONSOLE, ARQUIVO ou SWING)
    GerenciadorDepuracao.definirSaida(TipoSaida.CONSOLE);

    // 2. Cria uma instancia do objeto a ser depurado
    TesteCalculoViga minhaViga = new TesteCalculoViga();

    // 3. Processa o objeto para gerar a saida de depuracao
    ProcessadorDepuracao.processar(minhaViga);
}
```

---

## Como Executar os Exemplos

### Pre-requisitos

- JDK (Java Development Kit) 17 ou superior.
- Apache Maven.

### Clonando o Projeto

```bash
# Clone este repositorio
git clone https://github.com/maiconalbertini/esDepuracao.git
cd esDepuracao
```

### Executando um Exemplo com Maven

Voce pode executar as classes de exemplo diretamente pela linha de comando usando o plugin `exec-maven-plugin`.

```bash
# Compila o codigo e executa a classe TesteCalculoViga
mvn clean compile exec:java -Dexec.mainClass="br.engenheirosagaz.apiDepuracao.exemplos.TesteCalculoViga"

# Para executar o exemplo com a saida Swing
mvn clean compile exec:java -Dexec.mainClass="br.engenheirosagaz.apiDepuracao.exemplos.TesteDepuracao"
```

---

## Estrutura do Projeto

```
src/main/java/
└── br/engenheirosagaz/apiDepuracao/
    ├── anotacoes/      # Definicao das anotacoes (@Depurar, etc.)
    ├── exemplos/       # Classes de exemplo (TesteDepuracao, TesteCalculoViga)
    ├── nucleo/         # Core da API (Gerenciador, Processador)
    │   └── formatadores/ # Implementacoes de FormatadorDepuracao
    └── saidas/         # Implementacoes de SaidaDepuracao
```
