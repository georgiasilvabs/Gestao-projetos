Sistema de Gestão de Projetos – MVC Spring Boot

Este projeto é um sistema simples para gestão de projetos e tarefas desenvolvido em java com Spring Boot, seguindo o padrão arquitetônico Model-View-Controller (MVC).  
O objetivo é oferecer um controle básico de projetos, tarefas e equipes, permitindo uma gestão mais eficaz.

---

Funcionalidades

- Cadastro de projetos  
- Atribuição de tarefas a projetos  
- Listagem e consulta de projetos e tarefas  
- Persistência dos dados em banco de dados H2 em memória  
- Arquitetura organizada em camadas: Model, Repository, Service e Controller  

---

Tecnologias Utilizadas

- Java 17 (ou versão compatível)
- Spring Boot 3.x
- Spring Data JPA
- H2 Database (banco em memória para testes)
- Maven para gerenciamento de dependências
- Git / GitHub para versionamento

---

Estrutura do Projeto
gestao-projetos/
└─ src/main/java/com/example/projetos
├─ controller/ # Controladores REST
├─ domain/ # Classes de domínio (Model)
├─ repository/ # Interfaces JPA
├─ service/ # Regras de negócio
└─ src/main/resources
└─ application.properties # Configurações da aplicação

Como Executar
1. Clonar o repositório:
   ```bash
git clone https://github.com/georgiasilvabs/gestao-projetos.git
cd gestao-projetos

2. rodar a classe principal GestaoProjetosApplication.java no seu IDE (VS Code, IntelliJ, Eclipse).

Acessar a aplicação:

Endpoints REST disponíveis na porta 8080, exemplo:

GET http://localhost:8080/projetos

POST http://localhost:8080/projetos

POST http://localhost:8080/projetos/{id}/tarefas

Banco de Dados H2:

Console: http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:gestaodb

User: sa

Password: (vazio)

Por:
Projeto desenvolvido por Georgia Bezerra como exemplo acadêmico para disciplina de desenvolvimento Java 
usando Spring Boot e arquitetura MVC.




