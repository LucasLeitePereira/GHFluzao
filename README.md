# SCMFlusao - Sistema de Supply Chain

Projeto academico em Java para controle de cadeia de suprimentos, seguindo:
- Arquitetura MVC em camadas (controller, service, repository, model)
- TDD com JUnit 5 e Mockito
- Persistencia NoSQL com MongoDB
- Controle de acesso por tipo de conta

## Stack
- Java 17
- Spring Boot 3.3.5
- Spring Data MongoDB
- Spring Security (roles)
- Maven

## Tipos de Conta
- ADMIN: acesso total
- OPERADOR: leitura e operacoes de escrita (POST/PUT/PATCH)
- VISUALIZADOR: somente leitura (GET)

Usuarios in-memory para testes locais:
- admin / admin123
- operador / operador123
- viewer / viewer123

## Modulos Implementados
- Pais
- Cidade
- Armazem
- Empresa Parceira
- Agente
- Item
- Produto (com composicao por itens)
- Transporte (tipo ITEM ou PRODUCT)

## Regras de Negocio Cobertas
- Cidade precisa existir para cadastrar armazem e item
- Produto exige cidade de fabricacao valida e itens existentes na composicao
- Transporte exige:
  - armazem origem e destino validos e diferentes
  - empresa parceira valida
  - agente existente e pertencente a empresa informada
  - carga valida conforme tipo (ITEM ou PRODUCT)

## Endpoints Principais
- POST /api/countries
- GET /api/countries
- POST /api/cities
- GET /api/countries/{countryId}/cities
- POST /api/warehouses
- GET /api/cities/{cityId}/warehouses
- POST /api/partner-companies
- GET /api/partner-companies
- POST /api/agents
- GET /api/partner-companies/{companyId}/agents
- POST /api/items
- GET /api/cities/{cityId}/items
- POST /api/products
- GET /api/products
- POST /api/transports
- PUT /api/transports/{transportId}/status
- GET /api/transports

## Rodar Testes
Opcao 1 (direto no terminal com Java/Maven no PATH):
```powershell
mvn -B test
```

Opcao 2 (script local deste repositorio):
```powershell
./scripts/test.ps1
```

## Rodar Aplicacao
```powershell
mvn spring-boot:run
```

## Banco de Dados
Configure o MongoDB local no arquivo `src/main/resources/application.yml`:
- mongodb://localhost:27017/scmflusao

## Historico de Implementacao
O projeto foi evoluido em commits pequenos, com execucao de testes apos alteracoes importantes, conforme solicitado no trabalho.
