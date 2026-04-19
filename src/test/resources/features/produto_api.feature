Feature: Validacao da API de Produtos DummyJSON

  Scenario: 1. Criacao de produto com sucesso (POST)
    Given que configuro a URL base da API
    When envio uma requisicao POST para adicionar um novo produto
    Then o status code da resposta deve ser 201
    And valido que os campos obrigatorios "id" e "title" estao presentes

  Scenario: 2. Consulta de produto por ID (GET)
    Given que configuro a URL base da API
    When envio uma requisicao GET para consultar o produto de ID 1
    Then o status code da resposta deve ser 200
    And verifico se o campo title do json esta como esperado