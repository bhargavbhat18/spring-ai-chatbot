# 🤖 Spring AI Chatbot

> **🚧 Project Status:** This project is currently under active development. New AI features and improvements are being added regularly.

## 📖 Overview

Spring AI Chatbot is a Java-based AI application built with **Spring Boot** and **Spring AI**. It provides an intelligent chatbot API capable of interacting with Large Language Models (LLMs) such as Ollama or OpenAI through a clean REST interface. Spring AI provides Spring-friendly abstractions for integrating AI models into Java applications. :contentReference[oaicite:0]{index=0}

---

## ✨ Current Features

- 💬 AI Chat API
- 🤖 Integration with Spring AI
- 🧠 LLM-based Conversational Responses
- ⚡ RESTful API
- 🏗️ Layered Architecture
- 🔧 Maven Build Support
- 📝 Configurable AI Model

---

## 🚧 Features Under Development

The following features are planned or currently being implemented:

- ✅ Chat History
- ✅ Conversation Memory
- ✅ Prompt Templates
- ✅ Streaming AI Responses
- ✅ Prompt Validation
- ✅ Prompt Injection Protection
- ✅ AI Tool Calling
- ✅ RAG (Retrieval-Augmented Generation)
- ✅ Vector Database Integration
- ✅ File & PDF Chat
- ✅ Image Understanding
- ✅ Multi-Model Support (OpenAI, Ollama, Gemini)
- ✅ Authentication & Authorization
- ✅ Swagger Documentation
- ✅ Docker Deployment
- ✅ Unit & Integration Testing

---

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Spring AI
- Maven
- REST API
- Ollama / OpenAI
- MySQL *(Optional)*

---

## 📂 Project Structure

```
src
├── controller
├── service
├── config
├── model
├── exception
└── resources
```

---

## ⚙️ Configuration

### Ollama

```properties
spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.options.model=llama3.2
```

### OpenAI

```properties
spring.ai.openai.api-key=YOUR_API_KEY
```

---

## ▶️ Getting Started

### Clone the Repository

```bash
git clone https://github.com/bhargavbhat18/spring-ai-chatbot.git
```

### Navigate to the Project

```bash
cd spring-ai-chatbot
```

### Run the Application

```bash
mvn spring-boot:run
```

---

## 📡 Sample API

### Chat with AI

**POST**

```
/api/chat
```

**Request**

```json
{
  "message": "Explain Spring AI in simple words."
}
```

**Response**

```json
{
  "response": "Spring AI is a framework that helps developers integrate AI models into Spring Boot applications."
}
```

---

## 🎯 Learning Objectives

This project demonstrates:

- Spring AI Integration
- AI Chat Applications
- REST API Development
- Prompt Engineering
- AI Security Concepts
- Modern Java Backend Development

---

## 🛣️ Roadmap

- [x] Basic Chat API
- [x] Spring AI Integration
- [ ] Conversation Memory
- [ ] Prompt Validation
- [ ] Prompt Injection Protection
- [ ] Streaming Responses
- [ ] RAG Implementation
- [ ] Vector Database
- [ ] File Chat
- [ ] Docker
- [ ] Swagger
- [ ] Authentication
- [ ] Unit Testing
- [ ] Deployment

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome.

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Open a Pull Request

---

## 👨‍💻 Author

**Bhargav Bhat**

---

## 
