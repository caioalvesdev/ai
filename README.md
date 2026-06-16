# Spring AI + OpenAI Integration

Este é um projeto simples que demonstra a integração do **Spring AI** com o **OpenAI GPT**. O projeto expõe endpoints REST para interagir com o modelo de linguagem da OpenAI, fornecendo informações sobre livros e resumos.

## 🚀 Tecnologias

- **Java 21**
- **Spring Boot**
- **Spring AI** (utilizando o starter do OpenAI)
- **Maven**

## 🛠️ Configuração

Para que o projeto funcione, você precisará de uma chave de API da OpenAI.

1. Obtenha sua chave em [OpenAI Platform](https://platform.openai.com/).
2. O projeto está configurado para ler a chave de uma variável de ambiente chamada `OPENAI_API_KEY`.

Você pode configurar a variável de ambiente no seu sistema ou passar diretamente ao executar a aplicação:

```properties
# src/main/resources/application.properties
spring.ai.openai.api-key=${OPENAI_API_KEY}
```

## 📋 Endpoints

O projeto possui os seguintes endpoints baseados em `/bookstore`:

| Método | Endpoint | Descrição | Parâmetros |
| :--- | :--- | :--- | :--- |
| `GET` | `/bookstore/informations` | Retorna informações gerais sobre livros. | `message` (opcional) |
| `GET` | `/bookstore/reviews` | Retorna um resumo do livro e a biografia do autor. | `book` (opcional) |
| `GET` | `/bookstore/stream/informations` | Versão em streaming (Server-Sent Events) do endpoint de informações. | `message` (opcional) |

## 🏃 Como Rodar

1. Certifique-se de ter o Java 21 e o Maven instalados.
2. Clone o repositório.
3. Configure a variável de ambiente `OPENAI_API_KEY`.
4. Execute o comando:

```bash
./mvnw spring-boot:run
```

## 🧪 Exemplos de Uso

**Informações sobre Best Sellers:**
```bash
curl "http://localhost:8080/bookstore/informations?message=Quais+são+os+livros+mais+vendidos?"
```

**Resumo de um livro específico:**
```bash
curl "http://localhost:8080/bookstore/reviews?book=O+Alquimista"
```
