# Onboarding Antifraude

API que recebe um cadastro, calcula um score de risco e explica a decisão.
Java 25, Spring Boot, MySQL, Docker. Projeto de estudo: use só dados fictícios.

## Rodar (precisa só do Docker)

    docker compose up --build

API em http://localhost:8080. Exemplos em `pessoa.http`.
Testes (JDK 25 e Maven): `mvn test`

## Regras

| Regra | Pontos |
|---|---|
| CPF inválido | 100 |
| CPF já cadastrado | 80 |
| E-mail descartável | 40 |
| Telefone já usado em 2 ou mais cadastros | 30 |
| 2 ou mais tentativas do mesmo e-mail em 10 min | 30 |
| Menor de 18 anos | 30 |

0 a 29: APROVADO. 30 a 69: EM_ANALISE. 70 ou mais: REPROVADO.

## Endpoints

- `POST /api/pessoas`
- `GET /api/pessoas?status=&pagina=`
- `GET`, `PUT`, `DELETE /api/pessoas/{id}`
- `PATCH /api/pessoas/{id}/decisao?status=APROVADO`
- `GET /api/status`

Sem autenticação: não publique com dados reais.

## Exercícios para estudar

1. Testar as regras de telefone, tentativas e idade.
2. Transformar cada regra em uma classe (interface `RegraRisco`).
3. Testes de controller com MockMvc.
4. Swagger.
5. Tela da fila de análise em HTML e JavaScript.
6. Login com Spring Security e deploy.

## Autor

Marcos Vinicius de Souza Vack Salines ([@marcossalines-dev](https://github.com/marcossalines-dev))
