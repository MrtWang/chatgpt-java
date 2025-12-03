# Simple OpenAI Java Client

A lightweight OpenAI API client for Java 8 that supports major OpenAI APIs including ChatGPT, image generation, and more.

## Features

- Simple implementation using Java 8, HttpURLConnection, and Jackson
- Support for Chat Completions API (ChatGPT)
- Support for Image Generation API
- Easy to use and extend
- No external dependencies beyond Jackson and SLF4J

## Requirements

- Java 8 or higher
- OpenAI API key

## Installation

1. Clone or download this project
2. Build with Maven:

```bash
cd simple-openai-client
mvn clean package
```

## Usage

### Chat Completions

```java
import com.example.openai.OpenAIClient;

// Initialize the client with your API key
String apiKey = "your-openai-api-key";
OpenAIClient client = new OpenAIClient(apiKey);

// Create a chat completion request
List<OpenAIClient.Message> messages = Arrays.asList(
    new OpenAIClient.Message("system", "You are a helpful assistant."),
    new OpenAIClient.Message("user", "Hello, how are you?")
);

OpenAIClient.ChatCompletionRequest request = 
    new OpenAIClient.ChatCompletionRequest("gpt-3.5-turbo", messages);
request.setTemperature(0.7);
request.setMaxTokens(150);

// Send the request
OpenAIClient.ChatCompletionResponse response = 
    client.createChatCompletion(request);

// Process the response
String responseText = response.getChoices().get(0).getMessage().getContent();
System.out.println("Response: " + responseText);
```

### Image Generation

```java
// Create an image generation request
OpenAIClient.ImageGenerationRequest imageRequest = 
    new OpenAIClient.ImageGenerationRequest("A painting of a cat playing with yarn");
imageRequest.setN(1);
imageRequest.setSize("256x256");

// Send the request
OpenAIClient.ImageGenerationResponse imageResponse = 
    client.createImage(imageRequest);

// Process the response
String imageUrl = imageResponse.getData().get(0).getUrl();
System.out.println("Image URL: " + imageUrl);
```

## Configuration

You can customize the client with different parameters:

```java
// Custom base URL and timeout
OpenAIClient client = new OpenAIClient(apiKey, "https://api.openai.com/v1", 60000);
```

## Dependencies

This project uses:

- Jackson for JSON processing
- SLF4J for logging
- JUnit for testing

All dependencies are managed through Maven.

## License

This project is released under the MIT license.