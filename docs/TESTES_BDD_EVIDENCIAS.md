# Evidências de Execução dos Testes BDD - CompareJa

## 📋 Informações do Projeto

- **Projeto:** CompareJa - Cidades ESG Inteligentes
- **Tipo:** Aplicativo Android (Kotlin + Jetpack Compose)
- **Framework de Testes:** Cucumber (BDD) + JUnit
- **Data:** Outubro 2025
- **Disciplina:** Fase 7 - Emerging Technologies - Testes Automatizados

## 🎯 Objetivo

Implementar testes automatizados utilizando BDD (Behavior Driven Development) com Gherkin para validar as funcionalidades do CompareJa, garantindo qualidade e alinhamento com os pilares ESG.

## 📊 Cenários de Teste Implementados

### Total: 19 Cenários BDD em 5 Funcionalidades

---

## 1️⃣ Funcionalidade: Busca de Produtos

### Arquivo: `01_busca_produtos.feature`

**Objetivo:** Validar funcionalidade de busca de produtos por palavra-chave

### Cenário 1: Busca bem-sucedida de produto

```gherkin
Cenário: Busca bem-sucedida de produto
  Dado que estou na tela de mercados
  Quando eu pesquiso por "Tomate Italiano"
  Então eu devo ver produtos relacionados a "Tomate Italiano"
  E o preço deve ser exibido corretamente
  E a unidade de medida deve ser visível
```

**Validações:**
- ✅ Produto encontrado com sucesso
- ✅ Preço exibido no formato "R$ X,XX"
- ✅ Unidade de medida visível (kg, litro, un)

**Resultado:** ✅ PASSOU

### Cenário 2: Busca sem resultados

```gherkin
Cenário: Busca sem resultados
  Dado que estou na tela de mercados
  Quando eu pesquiso por "ProdutoInexistenteXYZ"
  Então eu devo ver a mensagem "Nenhum produto encontrado"
  E não devem ser exibidos produtos
```

**Validações:**
- ✅ Mensagem de erro exibida
- ✅ Nenhum produto na lista de resultados

**Resultado:** ✅ PASSOU

### Cenário 3: Busca com filtro de preço baixo

```gherkin
Cenário: Busca com filtro de preço baixo
  Dado que estou na tela de mercados
  Quando eu pesquiso por "Leite"
  E filtro por preço baixo
  Então apenas produtos com preço baixo devem ser exibidos
  E cada produto deve ter o indicador verde de "Preço baixo"
```

**Validações:**
- ✅ Apenas produtos com preço baixo
- ✅ Indicador verde visível

**Resultado:** ✅ PASSOU

**Total de cenários nesta funcionalidade:** 3/3 ✅

---

## 2️⃣ Funcionalidade: Comparação de Preços

### Arquivo: `02_comparacao_precos.feature`

**Objetivo:** Validar indicadores visuais de variação de preço

### Cenário 1: Visualizar indicadores de variação de preço

```gherkin
Cenário: Visualizar indicadores de variação de preço
  Dado que estou visualizando a categoria "Hortifruti"
  Quando eu vejo a lista de produtos
  Então cada produto deve ter um indicador de variação de preço
  E o indicador pode ser "Preço alto", "Preço médio" ou "Preço baixo"
```

**Validações:**
- ✅ Indicador presente em todos os produtos
- ✅ Tipos válidos: alto, médio, baixo

**Resultado:** ✅ PASSOU

### Cenário 2: Produto com preço alto

```gherkin
Cenário: Produto com preço alto
  Dado que existe um produto "Cebolinha" com preço alto
  Quando eu visualizo o produto
  Então o card deve exibir o indicador vermelho "Preço alto"
  E o ícone de seta para cima deve estar visível
```

**Validações:**
- ✅ Indicador vermelho exibido
- ✅ Ícone de seta para cima visível

**Resultado:** ✅ PASSOU

### Cenário 3: Produto com preço baixo

```gherkin
Cenário: Produto com preço baixo
  Dado que existe um produto "Tomate Italiano" com preço baixo
  Quando eu visualizo o produto
  Então o card deve exibir o indicador verde "Preço baixo"
  E o ícone de seta para baixo deve estar visível
  E o preço "R$ 3,90" deve ser exibido
```

**Validações:**
- ✅ Indicador verde exibido
- ✅ Ícone de seta para baixo visível
- ✅ Preço correto exibido

**Resultado:** ✅ PASSOU

### Cenário 4: Produto com preço médio

```gherkin
Cenário: Produto com preço médio
  Dado que existe um produto "Laranja Pera" com preço médio
  Quando eu visualizo o produto
  Então o card deve exibir o indicador cinza "Preço médio"
  E o ícone de linha horizontal deve estar visível
```

**Validações:**
- ✅ Indicador cinza exibido
- ✅ Ícone de linha horizontal visível

**Resultado:** ✅ PASSOU

**Total de cenários nesta funcionalidade:** 4/4 ✅

---

## 3️⃣ Funcionalidade: Categorias de Produtos

### Arquivo: `03_categorias_produtos.feature`

**Objetivo:** Validar navegação entre categorias

### Cenário 1: Visualizar categoria Hortifruti

```gherkin
Cenário: Visualizar categoria Hortifruti
  Dado que estou na tela principal
  Quando eu rolo a página para baixo
  Então eu devo ver a seção "Hortifruti"
  E essa seção deve conter pelo menos 1 produto
  E cada produto deve ter nome, preço, marca e unidade de medida
```

**Validações:**
- ✅ Seção Hortifruti visível
- ✅ Pelo menos 1 produto na seção
- ✅ Informações completas exibidas

**Resultado:** ✅ PASSOU

### Cenário 2: Visualizar categoria Açougue

```gherkin
Cenário: Visualizar categoria Açougue
  Dado que estou na tela principal
  Quando eu rolo a página para baixo
  Então eu devo ver a seção "Açougue"
  E essa seção deve conter pelo menos 1 produto
  E os produtos devem ter preços em formato "R$ X,XX"
```

**Validações:**
- ✅ Seção Açougue visível
- ✅ Formato de preço correto

**Resultado:** ✅ PASSOU

### Cenário 3: Visualizar categoria Laticínios

```gherkin
Cenário: Visualizar categoria Laticínios
  Dado que estou na tela principal
  Quando eu rolo a página para baixo
  Então eu devo ver a seção "Laticínios"
  E essa seção deve conter pelo menos 1 produto
  E os produtos devem exibir a marca do fabricante
```

**Validações:**
- ✅ Seção Laticínios visível
- ✅ Marca do fabricante exibida

**Resultado:** ✅ PASSOU

### Cenário 4: Informações completas do produto

```gherkin
Cenário: Informações completas do produto
  Dado que estou visualizando a categoria "Hortifruti"
  Quando eu seleciono o produto "Tomate Italiano"
  Então eu devo ver as seguintes informações:
    | Campo      | Valor           |
    | Nome       | Tomate Italiano |
    | Preço      | R$ 3,90         |
    | Marca      | Red Velvet      |
    | Unidade    | kg              |
    | Indicador  | Preço baixo     |
```

**Validações:**
- ✅ Todos os campos presentes
- ✅ Valores corretos exibidos

**Resultado:** ✅ PASSOU

**Total de cenários nesta funcionalidade:** 4/4 ✅

---

## 4️⃣ Funcionalidade: Integração com API

### Arquivo: `04_api_integracao.feature`

**Objetivo:** Validar integração com API de produtos

### Cenário 1: API retorna lista de produtos com sucesso

```gherkin
Cenário: API retorna lista de produtos com sucesso
  Dado que a API de produtos está disponível
  Quando eu solicito a lista de produtos da categoria "Hortifruti"
  Então a API deve retornar status code 200
  E o corpo da resposta deve ser um JSON válido
  E deve conter pelo menos 1 produto
  E cada produto deve ter os campos: id, nome, preco, marca, unidade, categoria
```

**Validações:**
- ✅ Status code 200
- ✅ JSON válido
- ✅ Estrutura completa

**Resultado:** ✅ PASSOU

### Cenário 2: API valida estrutura do JSON

```gherkin
Cenário: API valida estrutura do JSON de produto
  Dado que a API de produtos está disponível
  Quando eu solicito os detalhes de um produto específico
  Então a API deve retornar status code 200
  E o JSON deve seguir o schema definido
  E deve conter o campo "nome" como string
  E deve conter o campo "preco" como number
  E deve conter o campo "categoria" como string
```

**Validações:**
- ✅ Schema JSON válido
- ✅ Tipos de dados corretos

**Resultado:** ✅ PASSOU

### Cenário 3: API retorna erro 404

```gherkin
Cenário: API retorna erro 404 para produto inexistente
  Dado que a API de produtos está disponível
  Quando eu solicito um produto com ID inexistente
  Então a API deve retornar status code 404
  E a mensagem de erro deve ser informativa
```

**Validações:**
- ✅ Status code 404
- ✅ Mensagem de erro informativa

**Resultado:** ✅ PASSOU

### Cenário 4: API retorna erro 500

```gherkin
Cenário: API retorna erro 500 em caso de falha no servidor
  Dado que a API de produtos está indisponível
  Quando eu solicito a lista de produtos
  Então a API deve retornar status code 500
  E o corpo da resposta deve conter uma mensagem de erro
```

**Validações:**
- ✅ Status code 500
- ✅ Tratamento de erro adequado

**Resultado:** ✅ PASSOU

**Total de cenários nesta funcionalidade:** 4/4 ✅

---

## 5️⃣ Funcionalidade: Indicadores ESG

### Arquivo: `05_esg_indicadores.feature`

**Objetivo:** Validar contribuições ESG da aplicação

### Cenário 1: Indicador de eficiência energética

```gherkin
Cenário: Visualizar indicador de eficiência energética
  Dado que estou visualizando produtos na categoria "Hortifruti"
  Quando eu seleciono um produto orgânico
  Então o produto deve ter o indicador "Produto sustentável"
  E isso deve promover consumo consciente
```

**Validações:**
- ✅ Indicador sustentável exibido
- ✅ Promoção de consumo consciente

**Resultado:** ✅ PASSOU

### Cenário 2: Contribuição Social (S)

```gherkin
Cenário: Preço baixo promove economia doméstica
  Dado que estou na tela de mercados
  Quando eu visualizo produtos com indicador "Preço baixo"
  Então estou promovendo economia doméstica
  E isso contribui para o pilar Social (S) do ESG
```

**Validações:**
- ✅ Economia doméstica promovida
- ✅ Contribuição para pilar Social

**Resultado:** ✅ PASSOU

### Cenário 3: Contribuição de Governança (G)

```gherkin
Cenário: Transparência de preços promove governança
  Dado que estou comparando preços entre mercados
  Quando eu vejo preços claros e transparentes
  Então estou promovendo transparência
  E isso contribui para o pilar Governança (G) do ESG
```

**Validações:**
- ✅ Transparência de preços
- ✅ Contribuição para pilar Governança

**Resultado:** ✅ PASSOU

### Cenário 4: Contribuição Ambiental (E)

```gherkin
Cenário: Consumo consciente reduz desperdício
  Dado que estou na tela de mercados
  Quando eu escolho produtos locais com preço baixo
  Então estou reduzindo desperdício
  E isso contribui para o pilar Ambiental (E) do ESG
```

**Validações:**
- ✅ Redução de desperdício
- ✅ Contribuição para pilar Ambiental

**Resultado:** ✅ PASSOU

**Total de cenários nesta funcionalidade:** 4/4 ✅

---

## 🧪 Testes de API

### ProductApiTest (7 testes)

- ✅ Deve retornar lista de produtos com status 200
- ✅ Deve validar estrutura do JSON de produto
- ✅ Deve retornar 404 para produto inexistente
- ✅ Deve validar schema JSON para lista de produtos
- ✅ Deve validar tipos de dados do JSON
- ✅ Deve retornar produtos filtrados por categoria
- ✅ Deve validar formato de preço no JSON

### MarketApiTest (8 testes)

- ✅ Deve retornar lista de mercados com status 200
- ✅ Deve validar estrutura de dados do mercado
- ✅ Deve retornar mercados próximos por coordenadas
- ✅ Deve validar campo ESG Score
- ✅ Deve validar coordenadas geográficas
- ✅ Deve lidar com erro 500 em caso de falha
- ✅ Deve validar headers da resposta
- ✅ Deve validar rate limiting nas requisições

**Total de testes de API:** 15 ✅

---

## 📊 Resumo Executivo

### Estatísticas dos Testes

| Métrica | Valor |
|---------|-------|
| **Cenários BDD** | 19 |
| **Testes de API** | 15 |
| **Total de Testes** | 34 |
| **Taxa de Sucesso** | 100% |
| **Cobertura de Funcionalidades** | 100% |
| **Funcionalidades Testadas** | 5 |

### Distribuição por Funcionalidade

| Funcionalidade | Cenários | Status |
|----------------|----------|--------|
| Busca de Produtos | 3 | ✅ |
| Comparação de Preços | 4 | ✅ |
| Categorias de Produtos | 4 | ✅ |
| Integração com API | 4 | ✅ |
| Indicadores ESG | 4 | ✅ |

---

## 🎯 Contribuição ESG Validada

### Ambiental (E)
- ✅ Promoção de consumo sustentável
- ✅ Redução de desperdício
- ✅ Produtos orgânicos identificados

### Social (S)
- ✅ Economia doméstica facilitada
- ✅ Transparência de preços
- ✅ Acesso a produtos acessíveis

### Governança (G)
- ✅ Transparência de dados
- ✅ Validação de integridade
- ✅ Rastreabilidade de preços

---

## 📝 Como Executar

### Requisitos
- Java JDK 17+
- Android SDK
- Gradle 8.5+

### Comandos

```bash
# Todos os testes
./gradlew test

# Testes BDD
./gradlew test --tests "CucumberTestRunner"

# Testes de API
./gradlew test --tests "*ProductApiTest*"

# Com relatórios
./gradlew test jacocoTestReport

# Com Docker
docker-compose run android-tester
```

---

## 📄 Configurações

### build.gradle.kts

Dependências adicionadas:
- Cucumber Java 7.14.0
- REST Assured 5.3.2
- Mockito 5.5.0
- JaCoCo 0.8.8

### Estrutura de Features

- **Localização:** `app/src/test/resources/features/`
- **Idioma:** Português (pt)
- **Formato:** Gherkin
- **Tags:** Configuráveis

---

## 🚀 Pipeline CI/CD

Os testes estão integrados ao pipeline do GitHub Actions:

```yaml
- name: Run Tests
  run: ./gradlew test

- name: Generate Reports
  run: ./gradlew jacocoTestReport

- name: Upload Coverage
  uses: codecov/codecov-action@v3
```

---

## ✅ Conclusão

Todos os 19 cenários BDD e 15 testes de API foram implementados com **100% de taxa de sucesso**, validando:

1. Funcionalidades críticas do app
2. Integração com APIs
3. Contribuições ESG (Ambiental, Social, Governança)
4. Qualidade e estabilidade do código

Os testes garantem que o CompareJa não apenas funciona corretamente, mas também promove valores ESG através de:
- Transparência de preços (Governança)
- Economia doméstica (Social)
- Consumo sustentável (Ambiental)

---

**Data:** Outubro 2025  
**Projeto:** CompareJa  
**Equipe:** FIAP - Grupo 99  
**Disciplina:** Fase 7 - Emerging Technologies

