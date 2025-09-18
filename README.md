# User Processing API

Sistema de processamento de usuários desenvolvido em Spring Boot que permite o upload e processamento de arquivos de usuários em múltiplos formatos (CSV, JSON, XML).

## 🐳 Executando com Docker

### Pré-requisitos
- Docker
- Docker Compose

### Passos para execução

1. Clone o repositório:
```bash
git clone https://github.com/tiagoromano/user-processing-api.git
cd user-processing-api
```

2. Execute o projeto com Docker Compose:
```bash
docker-compose up --build
```

Isso irá:
- Construir a imagem da aplicação
- Iniciar o banco MySQL
- Executar a aplicação na porta 8080

### Aguardar inicialização
O banco de dados possui um health check configurado, então a aplicação só iniciará após o MySQL estar pronto.

## 📚 Documentação da API

Após iniciar a aplicação, acesse:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## 🔍 Endpoints da API

### Upload de Arquivo
```http
POST /api/upload
Content-Type: multipart/form-data

Parâmetros:
- file: arquivo a ser processado
- type: tipo do arquivo (csv, json, xml)
```

### Listar Usuários
```http
GET /api/users?format={format}

Parâmetros opcionais:
- format: formato de saída (json, csv, xml)
```

## 📄 Formatos de Arquivo Suportados

### CSV
```csv
name,e-mail
João Silva,joao@email.com
Maria Santos,maria@email.com
```

### JSON
```json
[
  {"name": "João Silva", "email": "joao@email.com"},
  {"name": "Maria Santos", "email": "maria@email.com"}
]
```

### XML
```xml
<users>
  <user>
    <name>João Silva</name>
    <email>joao@email.com</email>
  </user>
  <user>
    <name>Maria Santos</name>
    <email>maria@email.com</email>
  </user>
</users>
```

## 🧪 Testando a API

### Exemplos com cURL

1. **Upload de arquivo CSV:**
```bash
curl -X POST "http://localhost:8080/api/upload" \
  -F "file=@teste.csv" \
  -F "type=csv"
```

2. **Upload de arquivo JSON:**
```bash
curl -X POST "http://localhost:8080/api/upload" \
  -F "file=@teste.json" \
  -F "type=json"
```

3. **Upload de arquivo XML:**
```bash
curl -X POST "http://localhost:8080/api/upload" \
  -F "file=@teste.xml" \
  -F "type=xml"
```

4**Listar usuários:**
```bash
curl "http://localhost:8080/api/users"
```

5**Exportar usuários em CSV:**
```bash
curl "http://localhost:8080/api/users?format=csv"
```

## 📝 Arquivos de Teste

O projeto inclui arquivos de exemplo para teste:
- `teste.csv`: Exemplo de arquivo CSV
- `teste.json`: Exemplo de arquivo JSON  
- `teste.xml`: Exemplo de arquivo XML
