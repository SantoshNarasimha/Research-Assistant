# AI-Powered Research Assistant

### Intelligent Research Analysis & Topic Discovery Using Google Gemini AI

\<p align="center">   \<img src="[https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white](https://img.shields.io/badge/Java-17-orange?logo=openjdk\&logoColor=white)" alt="Java 17" />   \<img src="[https://img.shields.io/badge/Spring_Boot-4.1.1-6DB33F?logo=springboot&logoColor=white](https://img.shields.io/badge/Spring_Boot-4.1.1-6DB33F?logo=springboot\&logoColor=white)" alt="Spring Boot" />   \<img src="[https://img.shields.io/badge/Google-Gemini_AI-4285F4?logo=google&logoColor=white](https://img.shields.io/badge/Google-Gemini_AI-4285F4?logo=google\&logoColor=white)" alt="Google Gemini AI" />   \<img src="[https://img.shields.io/badge/API-REST-blue](https://img.shields.io/badge/API-REST-blue)" alt="REST API" />   \<img src="[https://img.shields.io/badge/HTTP-WebFlux-green](https://img.shields.io/badge/HTTP-WebFlux-green)" alt="WebFlux" />   \<img src="[https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven\&logoColor=white)" alt="Maven" /> \</p>


## Overview

**AI-Powered Research Assistant** is an intelligent text-processing application developed using Java and Spring Boot, integrating Google's Gemini AI to simplify research-oriented tasks through generative artificial intelligence.

The application provides an API-driven approach to analyzing textual content, generating concise summaries, and identifying relevant research topics for further exploration.

By leveraging Large Language Model (LLM) capabilities, the system transforms lengthy or unstructured text into meaningful insights, helping users understand information efficiently and discover related areas of research.

The application follows a modular backend architecture, separating API handling, business logic, external AI integration, and data transfer objects to maintain clean code organization and extensibility.

## Key Capabilities

### 1. Intelligent Text Summarization

Processes lengthy textual content and generates concise, meaningful summaries while preserving the essential information.

**Capabilities:**

- Condenses lengthy research material.
- Extracts important information.
- Generates readable summaries.
- Reduces the effort required for initial content review.

### 2. AI-Powered Research Topic Suggestions

Analyzes the submitted content and generates related topics for further research and exploration.

**Capabilities:**

- Identifies related research areas.
- Suggests relevant topics based on input content.
- Helps discover additional directions for investigation.
- Supports further reading and knowledge exploration.

### 3. RESTful API Integration

Exposes a JSON-based REST endpoint that allows external applications and API clients to interact with the AI processing functionality.

**Capabilities:**

- Structured JSON request handling.
- Operation-based request processing.
- Integration with external AI services.
- Consistent API-driven application workflow.

## System Architecture

The application follows a layered backend architecture that separates request handling, business processing, external AI communication, and response handling.

```mermaid
flowchart TD
    A["Client / API Consumer"]
    B["ResearchController"]
    C["ResearchRequest DTO"]
    D["ResearchService"]
    E["Prompt Construction"]
    F["WebClient"]
    G["Google Gemini AI API"]
    H["GeminiResponse DTO"]
    I["JSON API Response"]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F <--> G
    G --> H
    H --> D
    D --> I
    I --> A
```

### Request Processing Workflow

1. The client submits textual content and an operation type through the REST API.
2. `ResearchController` receives and processes the incoming HTTP request.
3. `ResearchRequest` transfers the request data to the service layer.
4. `ResearchService` determines the requested operation and constructs an appropriate AI prompt.
5. `WebClient` communicates with Google's Gemini AI API.
6. Gemini processes the prompt and returns an AI-generated response.
7. The response is handled using the response DTO.
8. The processed result is returned to the client through the REST API.

## Technology Stack

| Component             | Technology               |
| --------------------- | ------------------------ |
| Programming Language  | Java 17                  |
| Backend Framework     | Spring Boot 4.1.1        |
| AI Integration        | Google Gemini AI API     |
| HTTP Client           | Spring WebFlux WebClient |
| Build Tool            | Apache Maven             |
| Data Transfer         | Java DTOs                |
| API Architecture      | RESTful Services         |
| Boilerplate Reduction | Lombok                   |
| Data Format           | JSON                     |

## Application Architecture & Components

| Component                    | Responsibility                                          |
| ---------------------------- | ------------------------------------------------------- |
| ResearchAssistantApplication | Application entry point and Spring Boot initialization. |
| ResearchController           | Handles incoming REST API requests.                     |
| ResearchService              | Implements business logic and AI integration.           |
| ResearchRequest              | Represents incoming request data.                       |
| GeminiResponse               | Handles the Gemini API response structure.              |
| Configuration Classes        | Configure WebClient and JSON processing.                |

## API Documentation

### Base URL

```text
http://localhost:8080
```

### Research Processing Endpoint

| Property        | Value                   |
| --------------- | ----------------------- |
| Endpoint        | `/api/research/process` |
| HTTP Method     | POST                    |
| Content-Type    | application/json        |
| Response Format | JSON                    |

### Supported Operations

| Operation   | Description                                                        |
| ----------- | ------------------------------------------------------------------ |
| `summarize` | Generates a concise summary of the provided content.               |
| `suggest`   | Generates related research topics and further reading suggestions. |

### Request Example – Summarization

**POST** `/api/research/process`

```json
{
  "content": "Artificial intelligence is transforming industries worldwide through machine learning, automation, and intelligent decision-making systems.",
  "operation": "summarize"
}
```

### Request Example – Topic Suggestions

**POST** `/api/research/process`

```json
{
  "content": "Machine learning algorithms are increasingly being used to analyze large datasets and identify meaningful patterns.",
  "operation": "suggest"
}
```

### API Testing Using cURL

```bash
curl -X POST http://localhost:8080/api/research/process \
-H "Content-Type: application/json" \
-d '{
  "content": "Artificial intelligence is transforming modern technology.",
  "operation": "summarize"
}'
```

## Project Structure

```text
Research-Assistant/
│
├── .mvn/
│   └── wrapper/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── Research/
│       │           └── Assistant/
│       │               │
│       │               ├── config/
│       │               │   ├── WebClient Configuration
│       │               │   └── Jackson Configuration
│       │               │
│       │               ├── ResearchAssistantApplication.java
│       │               ├── ResearchController.java
│       │               ├── ResearchService.java
│       │               ├── ResearchRequest.java
│       │               └── GeminiResponse.java
│       │
│       └── resources/
│           └── application.properties
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitignore
└── README.md
```

## Getting Started

### Prerequisites

Ensure the following tools and configurations are available:

- Java Development Kit (JDK 17 or compatible version).
- Apache Maven or Maven Wrapper.
- Google Gemini API Key.
- IntelliJ IDEA / Eclipse / VS Code.
- Postman or cURL for API testing.

### 1. Clone the Repository

```bash
git clone https://github.com/SantoshNarasimha/Research-Assistant.git
```

### 2. Navigate to the Project

```bash
cd Research-Assistant
```

### 3. Configure Gemini API Credentials

Obtain an API key through Google AI Studio:

[https://aistudio.google.com/](https://aistudio.google.com/)

Configure the API key using your application's configuration.

For improved credential management, use an environment variable rather than committing sensitive credentials to Git:

```properties
gemini.api.key=${GEMINI_API_KEY}
```

Set the environment variable before starting the application.

**Windows PowerShell:**

```powershell
$env:GEMINI_API_KEY="your_api_key"
```

**Linux / macOS:**

```bash
export GEMINI_API_KEY="your_api_key"
```

Ensure that the configuration property name matches the one used by the application.

### 4. Build the Application

Using Maven Wrapper:

**Windows:**

```bash
mvnw.cmd clean package
```

**Linux / macOS:**

```bash
./mvnw clean package
```

### 5. Run the Application

**Windows:**

```bash
mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

The application will start on the configured server port, which is `8080` by default.

### 6. Test the API

Use Postman or cURL to send POST requests to:

```text
http://localhost:8080/api/research/process
```

Provide the required JSON payload with the content and operation fields.

## Engineering Concepts Demonstrated

- **Generative AI Integration:** Integrating Google's Gemini AI capabilities into a Java backend application.
- **Prompt Engineering:** Constructing operation-specific prompts to guide AI-generated responses.
- **REST API Development:** Designing HTTP endpoints for structured client-server communication.
- **Layered Architecture:** Separating controller, service, configuration, and DTO responsibilities.
- **Reactive HTTP Communication:** Using Spring WebFlux WebClient for external HTTP communication.
- **Data Transfer Objects:** Structuring incoming requests and external AI responses.
- **External API Integration:** Connecting backend applications with third-party AI services.
- **Configuration Management:** Separating application configuration and API credentials from business logic.

## Potential Enhancements

The application can be extended with additional enterprise-oriented capabilities:

| Enhancement                | Expected Benefit                                         |
| -------------------------- | -------------------------------------------------------- |
| User Authentication        | Secure access to research operations.                    |
| Research History           | Maintain previously generated summaries and suggestions. |
| Database Integration       | Persist research requests and AI-generated results.      |
| Document Upload            | Support PDF and document-based research workflows.       |
| Streaming Responses        | Display AI-generated content progressively.              |
| API Rate Limiting          | Control request volume and protect API resources.        |
| Exception Handling         | Improve reliability and API error management.            |
| Docker Integration         | Simplify application deployment.                         |
| Unit & Integration Testing | Improve application quality and maintainability.         |

## Project Objective

The primary objective of this project is to explore how generative AI can be integrated into modern Java backend applications to simplify information processing and research discovery.

It demonstrates the practical application of Spring Boot, RESTful API development, asynchronous-capable HTTP communication, and external AI service integration in building an intelligent backend solution.
