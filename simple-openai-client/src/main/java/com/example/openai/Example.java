package com.example.openai;

import java.util.Arrays;
import java.util.List;

/**
 * Example usage of the OpenAI Java client
 */
public class Example {
    public static void main(String[] args) {
        // Replace with your actual OpenAI API key
        String apiKey = System.getenv("OPENAI_API_KEY");
        if (apiKey == null || apiKey.isEmpty()) {
            System.out.println("Please set OPENAI_API_KEY environment variable");
            return;
        }

        OpenAIClient client = new OpenAIClient(apiKey);

        try {
            // Example 1: Chat completion
            System.out.println("=== Chat Completion Example ===");
            List<OpenAIClient.Message> messages = Arrays.asList(
                new OpenAIClient.Message("system", "You are a helpful assistant."),
                new OpenAIClient.Message("user", "Hello, how are you?")
            );
            
            OpenAIClient.ChatCompletionRequest chatRequest = 
                new OpenAIClient.ChatCompletionRequest("gpt-3.5-turbo", messages);
            chatRequest.setTemperature(0.7);
            chatRequest.setMaxTokens(150);
            
            OpenAIClient.ChatCompletionResponse chatResponse = 
                client.createChatCompletion(chatRequest);
            
            if (chatResponse.getChoices() != null && !chatResponse.getChoices().isEmpty()) {
                String responseText = chatResponse.getChoices().get(0).getMessage().getContent();
                System.out.println("Chat Response: " + responseText);
            } else {
                System.out.println("No choices returned from API");
            }

            // Example 2: Image generation (uncomment to test)
            /*
            System.out.println("\n=== Image Generation Example ===");
            OpenAIClient.ImageGenerationRequest imageRequest = 
                new OpenAIClient.ImageGenerationRequest("A painting of a cat playing with yarn");
            imageRequest.setN(1);
            imageRequest.setSize("256x256");
            
            OpenAIClient.ImageGenerationResponse imageResponse = 
                client.createImage(imageRequest);
            
            if (imageResponse.getData() != null && !imageResponse.getData().isEmpty()) {
                String imageUrl = imageResponse.getData().get(0).getUrl();
                System.out.println("Image URL: " + imageUrl);
            } else {
                System.out.println("No images returned from API");
            }
            */

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}