# LAB 10 : Spring AI & Ollama Integration

This project integrates **Spring AI with Ollama** to provide an AI-powered customer assistant.

### Features
- Uses Ollama to run a local Large Language Model (LLM).
- Integrates Spring AI for communication with the AI model.
- Retrieves customer and order information from the existing microservices.
- Answers user questions using relevant customer and order data.

### How It Works
1. The user sends a question along with a customer ID.
2. The AI service retrieves the relevant customer and order information from the respective microservices.
3. Spring AI sends the contextual information to Ollama.
4. Ollama generates a response based on the provided information.

### Technologies
- Java & Spring Boot
- Spring AI
- Ollama
- REST APIs
- Customer Service & Order Service

**Note:** Ollama must be running locally with the configured language model before using the AI assistant.
