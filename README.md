# Challenge Conversor de Moedas - Alura & Oracle ONE

![Java](https://img.shields.io/badge/Java-17%2B-blue)
![Alura](https://img.shields.io/badge/Challenge%20by-Alura-%233087B7)
![Oracle](https://img.shields.io/badge/Oracle%20ONE-FF0000)

Um conversor de moedas desenvolvido como parte do Challenge Back End da Alura em parceria com a Oracle ONE. O projeto utiliza a API do Exchange Rate para realizar conversões em tempo real entre Dólar e as principais moedas da América Latina e Europa.

## 🚀 Funcionalidades

- Conversão em tempo real com base nas taxas mais recentes
- Interface de linha de comando (CLI) intuitiva
- 8 opções de conversão:
    - USD ↔ ARS (Peso Argentino)
    - USD ↔ BRL (Real Brasileiro)
    - USD ↔ COP (Peso Colombiano)
    - USD ↔ EUR (Euro)
- Configuração segura usando arquivo properties
- Validação de formato da chave API

## ⚙️ Tecnologias Utilizadas

- Java 17
- Exchange Rate API
- Maven (gerenciamento de dependências)
- JSON.org (processamento de JSON)
- JUnit 5 (testes unitários)

## 📂 Estrutura do Projeto

```
challenge-conversor-de-moedas-java/
├── .gitignore
├── README.md
└── src/
    └── main/
        ├── java/
        │   ├── config/
        │   │   └── ApiConfig.java
        │   ├── model/
        │   │   ├── CurrencyConverter.java
        │   │   └── ExchangeRateAPI.java
        │   └── main/
        │       └── MainApp.java
        └── resources/
            └── api.properties
```

## ✅ Pré-requisitos

- Java JDK 17
- Maven 3.8+
- Conta no [Exchange Rate API](https://www.exchangerate-api.com/) (gratuita)

## 🚀 Como Configurar e Executar

### 1. Clonar o repositório
```bash
git clone https://github.com/seu-usuario/challenge-conversor-de-moedas-java.git
cd challenge-conversor-de-moedas-java
```

### 2. Configurar a API Key
- Crie um arquivo `api.properties` em `src/main/resources/`:
```properties
exchange.api.key=sua_chave_api_aqui
exchange.api.base.url=https://v6.exchangerate-api.com/v6/
```

### 3. Compilar e executar com Maven
```bash
mvn clean package
java -jar target/currency-converter-1.0.0.jar
```

### 4. Executar no IntelliJ IDEA
- Importe o projeto como Maven Project
- Configure a JDK 17
- Execute a classe `MainApp` em `src/main/java/com/alura/challengeconversor/main/`

## 🧭 Como Usar

1. Execute o programa
2. Escolha uma opção do menu (1-8)
3. Digite o valor a ser convertido
4. Veja o resultado instantaneamente
5. Repita ou escolha 0 para sair

### Exemplo de Uso
```
*** Conversor de Moedas ***
1) Dólar → Peso Argentino
2) Peso Argentino → Dólar
3) Dólar → Real Brasileiro
4) Real Brasileiro → Dólar
5) Dólar → Peso Colombiano
6) Peso Colombiano → Dólar
7) Dólar → Euro
8) Euro → Dólar
0) Sair
Escolha uma opção: 3
Digite o valor: 100

USD 100.00 = BRL 512.34
```

## 🔧 Personalização

Para adicionar novas moedas:
1. Modifique `CurrencyConverter.java`:
```java
rates.put("USD-NOVA", ratesData.getDouble("CODIGO_DA_MOEDA"));
rates.put("NOVA-USD", 1 / rates.get("USD-NOVA"));
```
2. Atualize `MainApp.java` com novas opções no menu

## 🧪 Testes
Execute os testes unitários com:
```bash
mvn test
```

## ⚠️ Limitações

- Taxas atualizadas apenas uma vez ao dia (limitação da versão gratuita da API)
- Requer conexão com internet para primeira execução
- Limite de 1,500 requisições/mês

## 🔮 Melhorias Futuras

- [ ] Adicionar interface gráfica (GUI)
- [ ] Implementar cache das taxas
- [ ] Adicionar histórico de conversões
- [ ] Suporte para mais moedas
- [ ] Conversão entre moedas não-USD

## 🤝 Contribuição

Este projeto foi desenvolvido como parte do Challenge Back End da Alura em parceria com a Oracle ONE. Contribuições são bem-vindas! Siga estes passos:

1. Faça um fork do projeto
2. Crie uma branch (`git checkout -b feature/nova-funcionalidade`)
3. Commit suas alterações (`git commit -m 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/nova-funcionalidade`)
5. Abra um Pull Request

## 📄 Licença

Desenvolvido com ❤️ por Jefferson Alves como parte do Challenge Back End da Alura e Oracle ONE - 2025

> "A educação é a moeda mais valiosa que você pode ter." 

