# OrderMS

Microserviço de pedidos desenvolvido com **Java 21**, **Spring Boot 3.5.7**, **MongoDB** e **RabbitMQ**.

## 🧾 Descrição

O **OrderMS** é um microsserviço responsável pelo gerenciamento de pedidos.

* O sistema integra-se com RabbitMQ para o recebimento de pedidos de forma assíncrona.
* E utiliza MongoDB como banco de dados NoSQL.
* Ele expõe APIs REST para consultas de pedidos.

---

## 🚀 Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 3.5.7**
    * spring-boot-starter-web
    * spring-boot-starter-data-mongodb
    * spring-boot-starter-amqp
* **MongoDB**
* **RabbitMQ**
* **Maven**

---

## 📦 Dependências do Projeto (POM)

As principais dependências utilizadas no projeto são:

* Web para criação de APIs REST
* AMQP para integração com RabbitMQ
* Spring Data MongoDB

---

## ▶️ Como Executar o Projeto

### 1. Pré-requisitos

Certifique-se de ter instalado:

* Java 21+
* Maven 3.9+
* MongoDB em execução
* RabbitMQ em execução

### 2. Clonar o repositório

```bash
git clone https://github.com/maycklima/orderms.git
cd orderms
```

## 📨 Mensageria (RabbitMQ)

O projeto utiliza **spring-boot-starter-amqp** para:

* Produzir mensagens de eventos de pedidos
* Consumir mensagens de outros serviços

---

## 📘 Exemplo da mensagem a ser enviada para consumo

```json
{
    "requestId": 1001,
    "codigoPedido": 1001,
    "codigoCliente":1,
    "itens": [
        {
        "produto": "lápis",
        "quantidade": 100,
        "preco": 1.10
        },
        {
        "produto": "caderno",
        "quantidade": 10,
        "preco": 1.00
        }
        ]
}
```

## 📊 Banco de Dados (MongoDB)

* O Spring Data MongoDB é usado para realizar operações CRUD.
* Certifique-se de definir a URL do MongoDB nas configurações do projeto.

---

## 📘 Exemplo de Endpoint De Busca de Pedidos

```java

@GetMapping("/customers/{customerId}/orders")
public ResponseEntity<ApiResponse<OrderResponse>> getAllOrders(@PathVariable("customerId") Long customerId,
                                                               @RequestParam(name = "page", defaultValue = "0") Integer page,
                                                               @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize) {

    var pageResponse = orderService.findAllByCustomId(customerId, PageRequest.of(page, pageSize));
    var totalOnOrders = orderService.findTotalOnOrdersByCustomerID(customerId);

    return ResponseEntity.ok(new ApiResponse<>(
            Map.of("totalOnOrders", totalOnOrders),
            pageResponse.getContent(),
            PaginationResponse.fromPage(pageResponse)
    ));
}
```

---

## 🐳 Subindo MongoDB e RabbitMQ (Docker Compose)

```yaml
services:
  mongodb:
    image: mongo
    ports:
      - 27017:27017
    environment:
      - MONGO_INITDB_ROOT_USERNAME=username
      - MONGO_INITDB_ROOT_PASSWORD=password

  rabbitmq:
    image: rabbitmq:3.13-management
    ports:
      - 15672:15672
      - 5672:5672
```

---

## ✨ Autor

**Mayck Lima**

---
