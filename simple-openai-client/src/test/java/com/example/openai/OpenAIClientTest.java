package com.example.openai;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.List;

/**
 * Unit tests for OpenAIClient
 * Note: These tests require a valid OpenAI API key in the OPENAI_API_KEY environment variable
 */
public class OpenAIClientTest {

    @Test
    public void testClientInitialization() {
        String apiKey = System.getenv("OPENAI_API_KEY");
        if (apiKey != null && !apiKey.isEmpty()) {
            OpenAIClient client = new OpenAIClient(apiKey);
            assertNotNull(client);
        } else {
            // Skip test if no API key is provided
            System.out.println("Skipping test - no OPENAI_API_KEY environment variable set");
        }
    }

    @Test
    public void testChatCompletionRequestCreation() {
        // Test that we can create a request object
        List<OpenAIClient.Message> messages = Arrays.asList(
            new OpenAIClient.Message("system", "You are a helpful assistant."),
            new OpenAIClient.Message("user", "Hello")
        );
        
        OpenAIClient.ChatCompletionRequest request = 
            new OpenAIClient.ChatCompletionRequest("gpt-3.5-turbo", messages);
        
        assertEquals("gpt-3.5-turbo", request.getModel());
        assertEquals(2, request.getMessages().size());
        assertEquals("system", request.getMessages().get(0).getRole());
        assertEquals("Hello", request.getMessages().get(1).getContent());
    }

    @Test
    public void testImageGenerationRequestCreation() {
        // Test that we can create an image request object
        OpenAIClient.ImageGenerationRequest request = 
            new OpenAIClient.ImageGenerationRequest("A red apple");
        
        assertEquals("A red apple", request.getPrompt());
        
        // Test setters
        request.setN(2);
        request.setSize("512x512");
        request.setResponseFormat("url");
        
        assertEquals(Integer.valueOf(2), request.getN());
        assertEquals("512x512", request.getSize());
        assertEquals("url", request.getResponseFormat());
    }

    @Test
    public void testMessageCreation() {
        OpenAIClient.Message message = new OpenAIClient.Message("user", "Hello, world!");
        
        assertEquals("user", message.getRole());
        assertEquals("Hello, world!", message.getContent());
    }
}