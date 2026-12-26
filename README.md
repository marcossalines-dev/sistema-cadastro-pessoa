# Sistema de Cadastro de Pessoas

API RESTful desenvolvida em **Java 25 com Spring Boot e MySQL**, para gerenciamento de cadastros de pessoas.

O projeto tem como objetivo aplicar conceitos de Programação Orientada a Objetos, arquitetura em camadas, persistência de dados, validação de informações e desenvolvimento de APIs REST.

## Tecnologias utilizadas

- Java 25
- Spring Boot 4.1.1
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Jakarta Validation
- JUnit 5
- Mockito
- Git e GitHub
- Postman

## Funcionalidades

- Cadastro de pessoas.
- Listagem de pessoas cadastradas.
- Busca de pessoas por ID.
- Atualização de cadastros.
- Exclusão de registros.
- Validação dos dados recebidos.
- Tratamento centralizado de exceções.
- Testes unitários da camada de serviço com JUnit 5 e Mockito.

## Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/pessoas` | Cadastrar pessoa |
| GET | `/api/pessoas` | Listar pessoas |
| GET | `/api/pessoas/{id}` | Buscar pessoa por ID |
| PUT | `/api/pessoas/{id}` | Atualizar pessoa |
| DELETE | `/api/pessoas/{id}` | Excluir pessoa |
| GET | `/api/status` | Verificar disponibilidade da API |

## Exemplo de requisição

**POST `/api/pessoas`**

```json
{
  "nome": "Marcos",
  "idade": 20,
  "sexo": "M",
  "peso": 70.50,
  "altura": 1.75,
  "nacionalidade": "Brasileira"
}
```

Os dados apresentados são apenas um exemplo de utilização da API.

## Arquitetura do projeto

O backend utiliza arquitetura em camadas, separando as responsabilidades para facilitar a organização, manutenção e evolução do código.

- **Entity:** representação das entidades e mapeamento com o banco de dados.
- **Repository:** acesso e persistência dos dados utilizando Spring Data JPA.
- **Service:** implementação das regras de negócio e processamento das operações.
- **Controller:** gerenciamento das requisições HTTP e comunicação com a camada de serviço.
- **Exception:** tratamento centralizado de exceções e padronização das respostas de erro.

## Banco de dados

O projeto utiliza MySQL para armazenamento dos dados.

- Banco de dados: `cadastro_pessoas`.
- Persistência realizada com Spring Data JPA e Hibernate.
- Criação e atualização da estrutura gerenciadas pelo Hibernate durante o desenvolvimento.

## Como executar o projeto

1. Instale o JDK 25 e o MySQL.
2. Clone este repositório.
3. Crie o banco de dados `cadastro_pessoas`.
4. Configure as credenciais de acesso ao banco no arquivo `application.properties`.
5. Abra o projeto no IntelliJ IDEA ou em outra IDE compatível com Maven.
6. Aguarde o carregamento das dependências.
7. Certifique-se de que o MySQL esteja em execução.
8. Execute a classe `CadastroApplication`.
9. Utilize o Postman para testar os endpoints.

## Testes

O projeto possui **8 testes unitários** para a camada de serviço, utilizando JUnit 5 e Mockito.

Os testes verificam cenários de:

- Cadastro de pessoas.
- Listagem de registros.
- Busca por ID.
- Atualização de cadastros.
- Exclusão de registros.
- Comportamentos quando uma pessoa não é encontrada.

Para executar os testes, utilize:

```bash
mvn test
```

## Próximos passos

- Desenvolver uma interface utilizando HTML, CSS e JavaScript.
- Integrar o frontend à API REST.
- Aprimorar a experiência de utilização do sistema.

## Autor

**Marcos Vinicius de Souza Vack Salines**

- GitHub: [@marcossalines-dev](https://github.com/marcossalines-dev)
- LinkedIn: [Marcos Vinicius de Souza](https://www.linkedin.com/in/marcos-vinicius-de-souza-92728037b/)

---

Projeto desenvolvido para fins de aprendizado e evolução prática em Desenvolvimento de Software, com foco em Java e Backend.
