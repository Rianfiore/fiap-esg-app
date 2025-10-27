#!/bin/bash

set -e

echo "🧪 Executando testes do CompareJa"
echo "=================================="
echo ""

# Cores
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Função para exibir mensagens
info() {
    echo -e "${GREEN}✓${NC} $1"
}

error() {
    echo -e "${RED}✗${NC} $1"
}

warning() {
    echo -e "${YELLOW}⚠${NC} $1"
}

# Verificar se está no diretório correto
if [ ! -f "build.gradle.kts" ]; then
    error "Execute este script na raiz do projeto"
    exit 1
fi

info "Limpando build anterior..."
./gradlew clean

info "Executando testes unitários e BDD..."
./gradlew test --info

if [ $? -eq 0 ]; then
    info "Testes executados com sucesso!"
else
    error "Alguns testes falharam"
    exit 1
fi

info "Gerando relatórios de cobertura..."
./gradlew jacocoTestReport

if [ $? -eq 0 ]; then
    info "Relatórios gerados com sucesso!"
    echo ""
    echo "📊 Relatórios disponíveis em:"
    echo "   - Testes: build/reports/tests/test/index.html"
    echo "   - Cobertura: build/reports/jacoco/test/html/index.html"
fi

info "Executando testes de API..."
./gradlew test --tests "*ApiTest*" --info

info "✅ Todos os testes foram executados!"
echo ""
echo "Para visualizar os relatórios:"
echo "   open build/reports/tests/test/index.html"
echo "   open build/reports/jacoco/test/html/index.html"

