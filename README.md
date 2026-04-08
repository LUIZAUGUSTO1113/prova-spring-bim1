# Prova CRUD Spring
Esse repositório se trata da prova prática da disciplina Programação Avançada na UniCesumar.

## Exemplos de requisições (usando o Postman)
#### POST: `/api/produtos`

Payload (exemplo):
```
{
    "nome": "Xbox Series S",
    "descricao": "Console video-game da Microsoft",
    "preco": 4500.00,
    "status": "DISPONIVEL"
}
```
Response:
201 Created
```
{
    "id": 1,
    "nome": "Xbox Series S",
    "descricao": "Console video-game da Microsoft",
    "preco": 4500.0,
    "status": "DISPONIVEL"
}
```

#### GET: `/api/produtos`

Response:
200 OK
```
[
    {
        "id": 1,
        "nome": "Xbox Series S",
        "descricao": "Console video-game da Microsoft",
        "preco": 4500.0,
        "status": "DISPONIVEL"
    },
    {
        "id": 2,
        "nome": "Xbox Series X",
        "descricao": "Console video-game da Microsoft",
        "preco": 5500.0,
        "status": "DISPONIVEL"
    }
]
```

#### GET: `/api/produtos/{id}`

Response:
200 OK
```
{
    "id": 1,
    "nome": "Xbox Series S",
    "descricao": "Console video-game da Microsoft",
    "preco": 4500.0,
    "status": "DISPONIVEL"
}
```

#### PUT: `/api/produtos/{id}`

Payload (exemplo):
```
{
    "nome": "Xbox Series X",
    "descricao": "Console video-game da Microsoft",
    "preco": 5500.00,
    "status": "DISPONIVEL"
}
```
Response:
201 Created
```
{
    "id": 1,
    "nome": "Xbox Series X",
    "descricao": "Console video-game da Microsoft",
    "preco": 5500.0,
    "status": "DISPONIVEL"
}
```

#### DEL: `/api/produtos/{id}`

Response: 204 No Content

**OBS:** 
- Lembre se de usar a URL em que está rodando o projeto, por padrão `localhost:8080`.
- Além disso substitua os `{id}` por IDs reais dos seus produtos!
