# Conversor de Moedas em Java

Projeto desenvolvido como desafio do **Programa ONE (Oracle Next Education) em parceria com a Alura**.  
O objetivo é criar um conversor de moedas utilizando **Java**, consumo de **API externa**, manipulação de **JSON** e interação com o usuário via **console**.

---

## 🧠 Descrição do Projeto

Este projeto consiste em um conversor de moedas que permite ao usuário escolher moedas de origem e destino, informar um valor e obter o resultado da conversão com base em taxas de câmbio atualizadas em tempo real.

As taxas são obtidas por meio da **ExchangeRate API**, e o programa possui um menu interativo que permite realizar múltiplas conversões até que o usuário decida encerrar a aplicação.

---

## 🎮 Funcionalidades

- Menu interativo no console
- Conversão de moedas em tempo real
- Validação das moedas permitidas
- Consumo de API REST com Java
- Processamento de JSON com a biblioteca Gson
- Código organizado com separação de responsabilidades

---

## 💱 Moedas Disponíveis

O conversor trabalha com as seguintes moedas:

- ARS — Peso Argentino
- BOB — Boliviano
- BRL — Real Brasileiro
- CLP — Peso Chileno
- COP — Peso Colombiano
- USD — Dólar Americano

---

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Maven**
- **Gson (2.11.0)** — para manipulação de JSON
- **HttpClient (java.net.http)** — para consumo da API
- **ExchangeRate API** — fonte das taxas de câmbio

---

## 🧩 Como Executar o Projeto

### Pré-requisitos
- Java JDK 17 ou superior
- Maven instalado
- IDE de sua preferência (ex: IntelliJ IDEA)

### Passos

1. Clone o repositório:
```bash
   git clone https://github.com/PatriciaGouvea/conversor-moedas-java.git
```
2. Acesse o diretório do projeto:
```bash
   cd conversor-moedas-java
```
3. Compile o projeto:
```bash
   mvn compile
```
4. Execute a aplicação:
```bash
   mvn exec:java -Dexec.mainClass="br.com.conversor.Main"
```
Ou execute diretamente pela IDE, rodando a classe Main.

### 🔁 Fluxo de Uso

Ao iniciar o programa, o usuário verá o menu:
CONVERSOR DE MOEDAS
```bash
   1 - Converter moedas
   2 - Sair
```
#### Passos para conversão:

1. Escolher a opção 1;
2. Selecionar a moeda de origem;
3. Selecionar a moeda de destino;
4. Informar o valor a ser convertido;
5. Visualizar o valor convertido no console.

O programa permite realizar quantas conversões forem desejadas até a escolha da opção Sair.

### 🧪 Exemplo de Execução
```bash
Moedas disponíveis:
- ARS
- BOB
- BRL
- CLP
- COP
- USD

Digite a moeda de origem: BRL
Digite a moeda de destino: USD
Digite o valor a ser convertido: 10

Valor convertido: 1.81
```
### 📁 Estrutura do Projeto
```bash
  conversor-moedas/
│
├── src/
│   └── main/
│       └── java/
│           └── br/com/conversor/
│               ├── Main.java
│               ├── ConsultaExchangeRate.java
│               └── ConversorMoedas.java
│
├── pom.xml
└── README.md
```

<p align="center">

👩‍💻 **Desenvolvido por Patricia Leite Gouvêa**  
Formação: Oracle NEXT Education (ONE) + Alura

</p>
