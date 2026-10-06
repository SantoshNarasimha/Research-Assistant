# Research Assistant

A Spring Boot application that helps you with research tasks using AI. It accepts text content and provides summaries or topic suggestions using Google Gemini AI.

## Features

- **Summarize**: Get a clean summary of any text
- **Suggest**: Get related topics and further reading suggestions
- **REST API**: Simple JSON-based API
- **AI Powered**: Uses Google Gemini AI for intelligent responses

## Tech Stack

- Java 17
- Spring Boot 4.1.1
- Maven
- Google Gemini AI API
- Spring WebFlux (for non-blocking HTTP calls)
- Lombok (for reducing boilerplate code)

## Prerequisites

- Java 17 or higher
- Google Gemini API Key (get one from [Google AI Studio](https://makersuite.google.com/))

## Setup

1. Clone the repository
2. Add your Gemini API key in `src/main/resources/application.properties`:
   ```properties
   gemini.api.key=YOUR_ACTUAL_API_KEY_HERE
   ```
3. Run the application:
   - Windows: `mvnw.cmd spring-boot:run`
   - Linux/Mac: `./mvnw spring-boot:run`

## API Usage

### Endpoint
```
POST http://localhost:8080/api/research/process
Content-Type: application/json
```

### Request Example (Summarize)
```json
{
  "content": "Artificial intelligence is transforming industries worldwide...",
  "operation": "summarize"
}
```

### Request Example (Suggest Topics)
```json
{
  "content": "Machine learning algorithms can detect patterns in data...",
  "operation": "suggest"
}
```

### Test with cURL
```bash
curl -X POST http://localhost:8080/api/research/process \
  -H "Content-Type: application/json" \
  -d '{"content": "Your text here...", "operation": "summarize"}'
```

## Supported Operations

| Operation | Description |
|----------|-------------|
| `summarize` | Returns a concise summary of the provided text |
| `suggest` | Returns related topics and further reading suggestions |

## Project Structure

```
Research-Assistant/
├── src/main/java/com/Research/Assistant/
│   ├── config/          # Configuration classes (WebClient, Jackson)
│   ├── ResearchAssistantApplication.java  # Main application
│   ├── ResearchController.java            # REST API controller
│   ├── ResearchService.java               # Business logic & AI integration
│   ├── ResearchRequest.java               # Request DTO
│   └── GeminiResponse.java                # Response DTO
├── src/main/resources/
│   └── application.properties             # Configuration file
└── pom.xml                                # Maven dependencies
```

## How It Works

1. User sends a POST request with text and operation type
2. `ResearchController` receives the request
3. `ResearchService` builds a prompt based on the operation
4. WebClient sends the prompt to Google Gemini API
5. Response is parsed and the main text is extracted
6. Result is returned to the user

## License

This project is open source and available for educational purposes.
