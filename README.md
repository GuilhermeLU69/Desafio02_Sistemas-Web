# API para Agencia de Viagem

API RESTful desenvolvida em Java com Spring Boot para gerenciar destinos de viagem, reservas e avaliacoes.

## Requisitos

- Java 17
- Maven nao e obrigatorio, pois o projeto inclui Maven Wrapper (`mvnw.cmd`)

## Como executar

No Windows:

```bash
mvnw.cmd spring-boot:run
```

A API ficara disponivel em:

```text
http://localhost:8080/api/destinos
```

Tambem e possivel executar pelo arquivo:

```bash
iniciar_api.bat
```

## Como testar

```bash
mvnw.cmd test
```

## Endpoints

| Metodo | Endpoint | Descricao |
| --- | --- | --- |
| POST | `/api/destinos` | Cadastra um destino |
| GET | `/api/destinos` | Lista todos os destinos |
| GET | `/api/destinos?busca=gramado` | Pesquisa por nome ou localizacao |
| GET | `/api/destinos/{id}` | Detalha um destino especifico |
| PUT | `/api/destinos/{id}` | Atualiza todos os dados de um destino |
| PATCH | `/api/destinos/{id}` | Atualiza parcialmente um destino |
| PATCH | `/api/destinos/{id}/avaliacoes` | Envia nota de 1 a 10 e recalcula a media |
| POST | `/api/destinos/{id}/reservas` | Reserva vagas no pacote do destino |
| DELETE | `/api/destinos/{id}` | Exclui um destino |

## Exemplos de requisicoes

### Cadastrar destino

```bash
curl -X POST http://localhost:8080/api/destinos \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Paris",
    "localizacao": "Franca",
    "descricao": "Pacote romantico com hotel e passeios guiados.",
    "precoPacote": 6500.00,
    "diasPacote": 6,
    "vagasDisponiveis": 12
  }'
```

### Avaliar destino

```bash
curl -X PATCH http://localhost:8080/api/destinos/1/avaliacoes \
  -H "Content-Type: application/json" \
  -d '{"nota": 9}'
```

### Reservar pacote

```bash
curl -X POST http://localhost:8080/api/destinos/1/reservas \
  -H "Content-Type: application/json" \
  -d '{
    "nomeCliente": "Maria Silva",
    "quantidadePessoas": 2
  }'
```
