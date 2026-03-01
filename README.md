# User Email Microservice

Este é um microsserviço desenvolvido para gerenciar e automatizar o envio de e-mails dentro de um ecossistema de aplicações. Ele foi construído utilizando **Java** com o framework **Spring Boot**, seguindo práticas de arquitetura de microsserviços.

## 🚀 Tecnologias Utilizadas

* **Java 17+**
* **Spring Boot 3**
* **Spring Data JPA** (Persistência de dados)
* **Spring Boot Starter Mail** (Integração com SMTP)
* **PostgreSQL** (Banco de dados relacional)
* **RabbitMQ** (Opcional: para processamento assíncrono via mensageria)
* **Maven** (Gerenciador de dependências)

## 📋 Funcionalidades

* **Envio de E-mail:** Recebe solicitações e dispara e-mails via protocolo SMTP.
* **Histórico de Envios:** Armazena o status de cada e-mail enviado (SENT ou ERROR) no banco de dados.
* **Processamento Assíncrono:** Consumo de mensagens de filas (caso utilize RabbitMQ) para garantir que o serviço de origem não fique travado aguardando o envio.

## ⚙️ Configuração

Para rodar o projeto localmente, você precisará configurar as variáveis de ambiente no `application.properties` ou `application.yml`:

### Banco de Dados (PostgreSQL)

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/nome_do_banco
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

```

### Servidor de E-mail (SMTP)

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=seu-email@gmail.com
spring.mail.password=sua-senha-de-app
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

```

## 🛠️ Como Executar

1. Clone o repositório:
```bash
git clone https://github.com/JzBreno/microsservi-o-user-email.git

```


2. Navegue até o diretório:
```bash
cd microsservi-o-user-email

```


3. Compile o projeto:
```bash
mvn clean install

```


4. Execute a aplicação:
```bash
mvn spring-boot:run

```



## 📬 Endpoints (Exemplo)

* `POST /sending-email`: Envia um novo e-mail.
* **Payload:**
```json
{
  "ownerRef": "Breno",
  "emailFrom": "suporte@empresa.com",
  "emailTo": "cliente@gmail.com",
  "subject": "Bem-vindo!",
  "text": "Olá, sua conta foi criada com sucesso."
}

```
