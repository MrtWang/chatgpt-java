package com.example.openai;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

/**
 * A simplified OpenAI Java client for Java 8
 * Supports chat completions, image generation, and other OpenAI APIs
 */
public class OpenAIClient {
    private final String apiKey;
    private final String baseUrl;
    private final ObjectMapper objectMapper;
    private final int timeout;

    public OpenAIClient(String apiKey) {
        this(apiKey, "https://api.openai.com/v1", 30000);
    }

    public OpenAIClient(String apiKey, String baseUrl) {
        this(apiKey, baseUrl, 30000);
    }

    public OpenAIClient(String apiKey, String baseUrl, int timeout) {
        this.apiKey = apiKey;
        this.baseUrl = baseUrl;
        this.timeout = timeout;
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Create a chat completion
     */
    public ChatCompletionResponse createChatCompletion(ChatCompletionRequest request) throws Exception {
        String endpoint = baseUrl + "/chat/completions";
        String json = objectMapper.writeValueAsString(request);
        String response = sendPostRequest(endpoint, json);
        return objectMapper.readValue(response, ChatCompletionResponse.class);
    }

    /**
     * Create an image
     */
    public ImageGenerationResponse createImage(ImageGenerationRequest request) throws Exception {
        String endpoint = baseUrl + "/images/generations";
        String json = objectMapper.writeValueAsString(request);
        String response = sendPostRequest(endpoint, json);
        return objectMapper.readValue(response, ImageGenerationResponse.class);
    }

    /**
     * Send a POST request to the API
     */
    private String sendPostRequest(String endpoint, String json) throws Exception {
        URL url = new URL(endpoint);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        conn.setRequestProperty("Authorization", "Bearer " + apiKey);
        conn.setRequestProperty("User-Agent", "SimpleOpenAIClient/1.0");
        conn.setDoOutput(true);
        conn.setConnectTimeout(timeout);
        conn.setReadTimeout(timeout);

        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = json.getBytes("utf-8");
            os.write(input, 0, input.length);
        }

        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            throw new RuntimeException("HTTP error code: " + responseCode + " - " + conn.getResponseMessage());
        }

        StringBuilder response = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"))) {
            String responseLine;
            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine.trim());
            }
        }

        conn.disconnect();
        return response.toString();
    }

    // Data classes for API requests and responses
    public static class ChatCompletionRequest {
        private String model;
        private List<Message> messages;
        private Double temperature;
        private Integer maxTokens;
        private Double topP;
        private Double frequencyPenalty;
        private Double presencePenalty;

        public ChatCompletionRequest(String model, List<Message> messages) {
            this.model = model;
            this.messages = messages;
        }

        // Getters and setters
        public String getModel() { return model; }
        public void setModel(String model) { this.model = model; }
        
        public List<Message> getMessages() { return messages; }
        public void setMessages(List<Message> messages) { this.messages = messages; }
        
        public Double getTemperature() { return temperature; }
        public void setTemperature(Double temperature) { this.temperature = temperature; }
        
        public Integer getMaxTokens() { return maxTokens; }
        public void setMaxTokens(Integer maxTokens) { this.maxTokens = maxTokens; }
        
        public Double getTopP() { return topP; }
        public void setTopP(Double topP) { this.topP = topP; }
        
        public Double getFrequencyPenalty() { return frequencyPenalty; }
        public void setFrequencyPenalty(Double frequencyPenalty) { this.frequencyPenalty = frequencyPenalty; }
        
        public Double getPresencePenalty() { return presencePenalty; }
        public void setPresencePenalty(Double presencePenalty) { this.presencePenalty = presencePenalty; }
    }

    public static class Message {
        private String role;
        private String content;

        public Message(String role, String content) {
            this.role = role;
            this.content = content;
        }

        // Getters and setters
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
        
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
    }

    public static class ChatCompletionResponse {
        private String id;
        private String object;
        private long created;
        private String model;
        private List<Choice> choices;
        private Usage usage;

        // Getters and setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        
        public String getObject() { return object; }
        public void setObject(String object) { this.object = object; }
        
        public long getCreated() { return created; }
        public void setCreated(long created) { this.created = created; }
        
        public String getModel() { return model; }
        public void setModel(String model) { this.model = model; }
        
        public List<Choice> getChoices() { return choices; }
        public void setChoices(List<Choice> choices) { this.choices = choices; }
        
        public Usage getUsage() { return usage; }
        public void setUsage(Usage usage) { this.usage = usage; }

        public static class Choice {
            private int index;
            private Message message;
            private String finishReason;

            // Getters and setters
            public int getIndex() { return index; }
            public void setIndex(int index) { this.index = index; }
            
            public Message getMessage() { return message; }
            public void setMessage(Message message) { this.message = message; }
            
            public String getFinishReason() { return finishReason; }
            public void setFinishReason(String finishReason) { this.finishReason = finishReason; }
        }

        public static class Usage {
            @JsonProperty("prompt_tokens")
            private int promptTokens;
            
            @JsonProperty("completion_tokens")
            private int completionTokens;
            
            @JsonProperty("total_tokens")
            private int totalTokens;

            // Getters and setters
            public int getPromptTokens() { return promptTokens; }
            public void setPromptTokens(int promptTokens) { this.promptTokens = promptTokens; }
            
            public int getCompletionTokens() { return completionTokens; }
            public void setCompletionTokens(int completionTokens) { this.completionTokens = completionTokens; }
            
            public int getTotalTokens() { return totalTokens; }
            public void setTotalTokens(int totalTokens) { this.totalTokens = totalTokens; }
        }
    }

    public static class ImageGenerationRequest {
        private String prompt;
        private Integer n;
        private String size;
        private String responseFormat;

        public ImageGenerationRequest(String prompt) {
            this.prompt = prompt;
        }

        // Getters and setters
        public String getPrompt() { return prompt; }
        public void setPrompt(String prompt) { this.prompt = prompt; }
        
        public Integer getN() { return n; }
        public void setN(Integer n) { this.n = n; }
        
        public String getSize() { return size; }
        public void setSize(String size) { this.size = size; }
        
        public String getResponseFormat() { return responseFormat; }
        public void setResponseFormat(String responseFormat) { this.responseFormat = responseFormat; }
    }

    public static class ImageGenerationResponse {
        private List<ImageData> data;

        // Getters and setters
        public List<ImageData> getData() { return data; }
        public void setData(List<ImageData> data) { this.data = data; }

        public static class ImageData {
            private String url;

            // Getters and setters
            public String getUrl() { return url; }
            public void setUrl(String url) { this.url = url; }
        }
    }
}