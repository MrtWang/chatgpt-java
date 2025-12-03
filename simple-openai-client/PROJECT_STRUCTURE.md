# Simple OpenAI Java Client - Project Structure

This is a simplified OpenAI API client for Java 8, designed to be lightweight and easy to use while supporting the main OpenAI APIs.

## Project Structure

```
simple-openai-client/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── example/
│   │               └── openai/
│   │                   ├── OpenAIClient.java      # Main client class
│   │                   └── Example.java           # Usage example
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   └── openai/
│                       └── OpenAIClientTest.java  # Unit tests
├── lib/                                         # Dependencies
│   ├── jackson-databind-2.15.2.jar
│   ├── jackson-core-2.15.2.jar
│   ├── jackson-annotations-2.15.2.jar
│   ├── slf4j-api-1.7.36.jar
│   ├── junit-4.13.2.jar
│   └── hamcrest-core-1.3.jar
├── classes/                                     # Compiled main classes
├── test-classes/                                # Compiled test classes
├── pom.xml                                      # Maven configuration
├── build.sh                                     # Build script
├── run_example.sh                              # Run example script
├── README.md                                   # Project documentation
└── PROJECT_STRUCTURE.md                        # This file
```

## Main Components

### OpenAIClient.java
The main class that provides access to OpenAI APIs:
- `OpenAIClient(String apiKey)` - Constructor with API key
- `createChatCompletion(ChatCompletionRequest request)` - For chat completions (ChatGPT)
- `createImage(ImageGenerationRequest request)` - For image generation
- Support for custom base URLs and timeouts

### Supported APIs

1. **Chat Completions API**
   - Model selection (e.g., gpt-3.5-turbo, gpt-4)
   - Message history with system, user, and assistant roles
   - Temperature, max tokens, and other parameters

2. **Image Generation API**
   - Text-to-image generation
   - Configurable image count and size

## Dependencies

This project uses:
- Jackson for JSON serialization/deserialization
- SLF4J for logging
- JUnit for testing (optional)

## Building the Project

The project can be built using:
1. Maven (pom.xml provided)
2. The build script: `./build.sh`
3. Manual compilation with javac

## Usage

Set your OpenAI API key as an environment variable:
```bash
export OPENAI_API_KEY="your-api-key-here"
```

Then run the example:
```bash
./run_example.sh
```

## Java 8 Compatibility

This client is specifically designed for Java 8 and uses:
- HttpURLConnection for HTTP requests
- Jackson for JSON processing
- Standard Java libraries for all core functionality
- No external dependencies beyond JSON processing and logging

## Extending the Client

The client can be easily extended to support additional OpenAI APIs by:
1. Adding new request/response data classes
2. Adding new methods to the OpenAIClient class
3. Implementing the appropriate HTTP calls