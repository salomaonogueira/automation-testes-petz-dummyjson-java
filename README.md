# Automação de Testes - Petz e DummyJSON

Este projeto consolida a automação de testes para interface Web (E-commerce Petz) e serviços de API (DummyJSON). O objetivo é garantir a qualidade funcional de fluxos críticos de negócio e a integridade de contratos de API.

## Escopo dos Testes

### Web (Front-end)
* Acesso ao portal oficial da Petz.
* Pesquisa dinâmica de produtos via barra de busca.
* Gestão de modais assíncronos e adição de itens ao carrinho.
* Validação de integridade de preços entre a página de detalhes e o checkout final.

### API (Back-end)
* POST: Criação de novos produtos com validação de payload JSON.
* GET: Consulta de produtos por identificador único (ID).
* Validação de campos obrigatórios (id e title) no retorno das chamadas.
* Verificação estrita de Status Codes: 201 para criação e 200 para consultas.

## Stack Tecnológica
* Linguagem: Java 24
* Gestão de Dependências: Maven
* Automação Web: Selenium WebDriver
* Automação de API: Rest-Assured
* BDD (Behavior-Driven Development): Cucumber
* Framework de Testes: JUnit
* CI/CD: GitHub Actions

## Arquitetura do Projeto
O projeto utiliza o padrão Map-Page-Step, garantindo alta manutenibilidade:
* Maps: Centraliza todos os localizadores (Id/XPath/CSS) para facilitar ajustes de layout.
* Pages: Implementa a lógica de interação, esperas inteligentes (Smart Waits) e comandos JavaScript.
* Steps: Traduz os cenários Gherkin para chamadas de código e executa as asserções finais (Assertions).

## Estratégias de Resiliência e Anti-Bot
Para viabilizar a execução em ambientes de nuvem e contornar bloqueios de segurança:
* User-Agent Spoofing: Simulação de navegadores em ambiente Windows.
* WebDriver Bypass: Desativação de flags de automação (navigator.webdriver) no motor do Chrome.
* Smart Waits: Implementação de loops de verificação para elementos com carregamento dinâmico.

## Guia de Execução

### Pré-requisitos
* Java JDK 24 instalado e configurado.
* Maven configurado no Path do sistema operacional.
* Google Chrome instalado.

### Execução via Terminal
1. Clone o repositório:
   git clone https://github.com/salomaonogueira/automation-testes-petz-dummyjson-java.git

2. Acesse o diretório raiz:
   cd automation-testes-petz-dummyjson-java

3. Execute todos os testes (Web e API):
   mvn clean test

##  Integração Contínua (GitHub Actions)
O repositório conta com uma pipeline de CI/CD nativa e funcional.
* **Trigger:** Acionada automaticamente a cada `push` para a branch `main`.
* **Ambiente:** Servidor Ubuntu executando os testes nativamente em background (Modo Headless).
* **Evidências em Nuvem:** O relatório gerado pela esteira CI fica disponível para download na aba **Actions** > selecionando a última execução > seção **Artifacts**.

---
*Desenvolvido por Salomão Nogueira - Analista de Testes / QA Automation*
```

