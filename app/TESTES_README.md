# CompareJa - Testes Automatizados BDD

## 📋 Sumário

- [Visão Geral](#visão-geral)
- [Estrutura dos Testes](#estrutura-dos-testes)
- [Configuração](#configuração)
- [Executando os Testes](#executando-os-testes)
- [Relatórios](#relatórios)
- [Cenários BDD Implementados](#cenários-bdd-implementados)

## 🎯 Visão Geral

Este projeto implementa testes automatizados utilizando **BDD (Behavior Driven Development)** com **Gherkin** e **Cucumber** para validar as funcionalidades do aplicativo CompareJa, garantindo qualidade e alinhamento com os pilares ESG (Ambiental, Social e Governança).

### Tecnologias Utilizadas

- **Cucumber** - Framework BDD para testes
- **Gherkin** - Linguagem para escrita de cenários
- **JUnit** - Framework de testes
- **Mockito** - Framework de mocking
- **REST Assured** - Testes de API REST
- **JaCoCo** - Cobertura de código

## 📁 Estrutura dos Testes

```
app/
├── src/
│   ├── test/
│   │   ├── java/br/com/fiap/compareja/
│   │   │   ├── api/                          # Testes de API
│   │   │   │   ├── ProductApiTest.kt
│   │   │   │   └── MarketApiTest.kt
│   │   │   ├── runners/                      # Runners Cucumber
│   │   │   │   └── CucumberTestRunner.kt
│   │   │   └── steps/                        # Step Definitions
│   │   │       ├── ProductSearchSteps.kt
│   │   │       ├── PriceComparisonSteps.kt
│   │   │       ├── NavigationSteps.kt
│   │   │       ├── ApiIntegrationSteps.kt
│   │   │       └── EsgIndicatorsSteps.kt
│   │   └── resources/
│   │       └── features/                      # Arquivos .feature (Gherkin)
│   │           ├── 01_busca_produtos.feature
│   │           ├── 02_comparacao_precos.feature
│   │           ├── 03_categorias_produtos.feature
│   │           ├── 04_api_integracao.feature
│   │           └── 05_esg_indicadores.feature
```

## ⚙️ Configuração

### Pré-requisitos

- Java JDK 17 ou superior
- Android SDK
- Gradle 8.5 ou superior
- Dependências instaladas (executar `./gradlew build`)

### Dependências Adicionadas

```kotlin
// Cucumber para testes BDD
testImplementation("io.cucumber:cucumber-java:7.14.0")
testImplementation("io.cucumber:cucumber-junit:7.14.0")
testImplementation("io.cucumber:cucumber-core:7.14.0")

// REST Assured para testes de API
testImplementation("io.rest-assured:rest-assured:5.3.2")
testImplementation("io.rest-assured:json-path:5.3.2")

// Mockito para mocks
testImplementation("org.mockito:mockito-core:5.5.0")
testImplementation("org.mockito.kotlin:mockito-kotlin:5.1.0")

// Hamcrest para asserções
testImplementation("org.hamcrest:hamcrest:2.2")
```

## 🚀 Executando os Testes

### 1. Testes Unitários e BDD

```bash
# Executar todos os testes
./gradlew test

# Executar apenas testes do Cucumber
./gradlew test --tests "CucumberTestRunner"

# Executar com relatórios HTML
./gradlew test jacocoTestReport
```

### 2. Testes de API

```bash
# Executar testes de API
./gradlew test --tests "ProductApiTest"
./gradlew test --tests "MarketApiTest"
```

### 3. Executar Testes Específicos

```bash
# Testes de busca
./gradlew test --tests "*ProductSearchSteps*"

# Testes de comparação de preços
./gradlew test --tests "*PriceComparisonSteps*"

# Testes de navegação
./gradlew test --tests "*NavigationSteps*"

# Testes de API
./gradlew test --tests "*ProductApiTest*"
```

### 4. Executar com Docker

```bash
# Usando Docker Compose
docker-compose run android-tester

# Build e testes
docker-compose up android-tester
```

## 📊 Relatórios

### Relatórios do Cucumber

Os relatórios HTML são gerados automaticamente em:
```
build/reports/tests/test/index.html
target/cucumber-reports/cucumber-html-report/index.html
```

### Relatórios de Cobertura (JaCoCo)

```bash
./gradlew jacocoTestReport
```

Os relatórios são gerados em:
```
build/reports/jacoco/test/html/index.html
```

### Visualizar Relatórios

1. Abra o arquivo HTML no navegador
2. Explore os cenários executados
3. Veja detalhes de falhas e sucessos

## 📝 Cenários BDD Implementados

### 1. Busca de Produtos (`01_busca_produtos.feature`)

**Funcionalidade:** Permitir busca de produtos por palavra-chave

**Cenários:**
- ✅ Busca bem-sucedida de produto
- ✅ Busca sem resultados
- ✅ Busca com filtro de preço baixo

**Total de cenários:** 3

### 2. Comparação de Preços (`02_comparacao_precos.feature`)

**Funcionalidade:** Comparar preços entre mercados com indicadores visuais

**Cenários:**
- ✅ Visualizar indicadores de variação de preço
- ✅ Produto com preço alto (indicador vermelho)
- ✅ Produto com preço baixo (indicador verde)
- ✅ Produto com preço médio (indicador cinza)

**Total de cenários:** 4

### 3. Categorias de Produtos (`03_categorias_produtos.feature`)

**Funcionalidade:** Navegar entre categorias de produtos

**Cenários:**
- ✅ Visualizar categoria Hortifruti
- ✅ Visualizar categoria Açougue
- ✅ Visualizar categoria Laticínios
- ✅ Verificar informações completas do produto

**Total de cenários:** 4

### 4. Integração com API (`04_api_integracao.feature`)

**Funcionalidade:** Integrar com API de produtos

**Cenários:**
- ✅ API retorna lista de produtos com sucesso (200)
- ✅ API valida estrutura JSON
- ✅ API retorna erro 404 para produto inexistente
- ✅ API retorna erro 500 em caso de falha

**Total de cenários:** 4

### 5. Indicadores ESG (`05_esg_indicadores.feature`)

**Funcionalidade:** Visualizar indicadores de sustentabilidade ESG

**Cenários:**
- ✅ Visualizar indicador de eficiência energética
- ✅ Preço baixo promove economia doméstica (Social)
- ✅ Transparência de preços promove governança (Governança)
- ✅ Consumo consciente reduz desperdício (Ambiental)

**Total de cenários:** 4

### **Total Geral:** 19 cenários BDD implementados

## 🧪 Testes de API

### ProductApiTest

Testa a API de produtos com validação de:
- ✅ Status codes (200, 404, 500)
- ✅ Estrutura JSON
- ✅ Tipos de dados
- ✅ Formato de preços
- ✅ Filtros por categoria

**Total de testes:** 7

### MarketApiTest

Testa a API de mercados com validação de:
- ✅ Lista de mercados
- ✅ Estrutura de dados
- ✅ Coordenadas geográficas
- ✅ ESG Score
- ✅ Headers HTTP
- ✅ Rate limiting

**Total de testes:** 8

## 📈 Cobertura de Testes

Execute o relatório de cobertura:

```bash
./gradlew jacocoTestReport
open build/reports/jacoco/test/html/index.html
```

## 🎯 Integração ESG

Os testes validam que a aplicação:

1. **Ambiental (E):** Promove consumo sustentável e redução de desperdício
2. **Social (S):** Facilita economia doméstica e acesso a preços
3. **Governança (G):** Garante transparência de preços e dados

## 🐛 Troubleshooting

### Erro: "Cucumber options not found"

```bash
./gradlew clean test
```

### Erro: "Feature files not found"

Verifique se os arquivos `.feature` estão em:
```
app/src/test/resources/features/
```

### Erro: "Step definitions not found"

Verifique se as classes de steps estão em:
```
app/src/test/java/br/com/fiap/compareja/steps/
```

## 📚 Documentação Adicional

- [Cucumber Documentation](https://cucumber.io/docs/cucumber/)
- [Gherkin Syntax](https://cucumber.io/docs/gherkin/)
- [REST Assured Documentation](https://rest-assured.io/)
- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)

## 👥 Autores

- **Rian Barbosa Fiore da Camara**
- **Tiago Henrique Ramos da Silva**
- **Erick Matheus da Silva Calixto**
- **Bruno Rodrigues Rocha**

## 📄 Licença

Este projeto é parte do curso FIAP - Fase 7 Emerging Technologies.

