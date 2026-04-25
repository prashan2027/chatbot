# WhatsApp Chatbot Backend (Spring Boot)

## Overview

This project is a simple backend simulation of a WhatsApp chatbot built using Java and Spring Boot. It demonstrates how a messaging webhook works by receiving incoming messages, processing them, and returning predefined responses.

---

## Features

* REST API endpoint (`/webhook`) to receive messages
* Accepts JSON input simulating WhatsApp messages
* Returns predefined responses (e.g., Hi → Hello, Bye → Goodbye)
* Logs all incoming messages to the console
* Clean layered architecture (Controller → Service → DTO)

---

## Tech Stack

* Java
* Spring Boot
* Maven
* REST API

---

## API Details

### Endpoint

```
POST /webhook
```

### Request Body

```json
{
  "message": "Hi"
}
```

### Response

```json
{
  "reply": "Hello"
}
```

---

## Project Structure

```
chatbot/
 ├── controller/
 │     └── ChatController.java
 ├── service/
 │     └── ChatService.java
 ├── dto/
 │     ├── MessageRequest.java
 │     └── MessageResponse.java
 ├── ChatbotApplication.java
 └── pom.xml
```

---

## How to Run Locally

1. Clone the repository:

```
git clone https://github.com/your-username/whatsapp-chatbot-springboot.git
```

2. Navigate to the project folder:

```
cd whatsapp-chatbot-springboot
```

3. Build the project:

```
mvn clean package
```

4. Run the application:

```
java -jar target/*.jar
```

---

## Testing the API

Use Postman or curl:

```
POST http://localhost:8080/webhook
```

Request:

```json
{
  "message": "Hi"
}
```

---

## Logging

All incoming messages are logged using Spring Boot logging:

```
Incoming message: Hi
```

---

## Deployment

The application can be deployed on:

* AWS EC2
* Render (free hosting)

---

## Future Improvements

* Add database for chat history
* Integrate real WhatsApp API
* Add NLP-based responses
* Authentication and user handling

---

## Author

Your Name
