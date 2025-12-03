<template>
  <div class="chat-container">
    <h1>OpenAI Chat</h1>
    
    <div class="api-key-section">
      <label for="api-key">OpenAI API Key:</label>
      <input 
        type="password" 
        id="api-key" 
        v-model="apiKey" 
        placeholder="Enter your OpenAI API key"
        class="api-key-input"
      />
    </div>
    
    <div class="chat-interface">
      <div class="messages" ref="messagesContainer">
        <div 
          v-for="(message, index) in messages" 
          :key="index" 
          :class="['message', message.role]"
        >
          <div class="message-content">{{ message.content }}</div>
        </div>
      </div>
      
      <div class="input-area">
        <textarea 
          v-model="inputMessage" 
          @keydown.enter="sendMessage" 
          :disabled="loading"
          placeholder="Type your message here..."
          class="message-input"
        ></textarea>
        <button 
          @click="sendMessage" 
          :disabled="loading || !inputMessage.trim()"
          class="send-button"
        >
          {{ loading ? 'Sending...' : 'Send' }}
        </button>
      </div>
    </div>
    
    <div class="settings">
      <div class="setting-item">
        <label for="model">Model:</label>
        <select v-model="model" id="model" class="model-select">
          <option value="gpt-3.5-turbo">GPT-3.5 Turbo</option>
          <option value="gpt-4">GPT-4</option>
        </select>
      </div>
      
      <div class="setting-item">
        <label for="temperature">Temperature:</label>
        <input 
          type="range" 
          id="temperature" 
          v-model.number="temperature" 
          min="0" 
          max="1" 
          step="0.1"
          class="slider"
        />
        <span>{{ temperature }}</span>
      </div>
    </div>
  </div>
</template>

<script>
import OpenAIService from '../components/OpenAIService.vue'

export default {
  name: 'ChatView',
  data() {
    return {
      apiKey: '',
      messages: [],
      inputMessage: '',
      loading: false,
      model: 'gpt-3.5-turbo',
      temperature: 0.7
    }
  },
  mounted() {
    // 检查本地存储中的API密钥
    const savedApiKey = localStorage.getItem('openai-api-key')
    if (savedApiKey) {
      this.apiKey = savedApiKey
    }
    
    // 添加初始消息
    this.messages.push({
      role: 'assistant',
      content: 'Hello! How can I assist you today?'
    })
  },
  watch: {
    messages: {
      handler() {
        this.$nextTick(() => {
          const container = this.$refs.messagesContainer
          if (container) {
            container.scrollTop = container.scrollHeight
          }
        })
      },
      deep: true
    }
  },
  methods: {
    async sendMessage() {
      if (!this.inputMessage.trim() || this.loading) return
      
      // 添加用户消息到聊天记录
      this.messages.push({
        role: 'user',
        content: this.inputMessage
      })
      
      const userMessage = this.inputMessage
      this.inputMessage = ''
      this.loading = true
      
      try {
        // 保存API密钥到本地存储
        if (this.apiKey) {
          localStorage.setItem('openai-api-key', this.apiKey)
        }
        
        // 使用OpenAIService调用API
        const response = await OpenAIService.chatCompletion(
          this.apiKey,
          [
            ...this.messages.filter(msg => msg.role !== 'assistant'),
            { role: 'user', content: userMessage }
          ],
          this.model,
          this.temperature
        )
        
        // 添加助手回复到聊天记录
        const assistantMessage = response.choices[0].message
        this.messages.push({
          role: 'assistant',
          content: assistantMessage.content
        })
      } catch (error) {
        console.error('Error calling OpenAI API:', error)
        this.messages.push({
          role: 'assistant',
          content: `Error: ${error.response?.data?.error?.message || error.message}`
        })
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
.chat-container {
  display: flex;
  flex-direction: column;
  height: 100%;
}

h1 {
  text-align: center;
  margin-bottom: 1.5rem;
  color: #2c3e50;
}

.api-key-section {
  margin-bottom: 1.5rem;
  padding: 1rem;
  background-color: #f8f9fa;
  border-radius: 8px;
}

.api-key-section label {
  display: block;
  margin-bottom: 0.5rem;
  font-weight: bold;
}

.api-key-input {
  width: 100%;
  padding: 0.75rem;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 1rem;
}

.chat-interface {
  flex: 1;
  display: flex;
  flex-direction: column;
  border: 1px solid #ddd;
  border-radius: 8px;
  overflow: hidden;
  height: 500px;
}

.messages {
  flex: 1;
  overflow-y: auto;
  padding: 1rem;
  background-color: #fafafa;
}

.message {
  margin-bottom: 1rem;
  max-width: 80%;
}

.message.user {
  margin-left: auto;
  text-align: right;
}

.message.assistant {
  margin-right: auto;
}

.message-content {
  display: inline-block;
  padding: 0.75rem 1rem;
  border-radius: 18px;
  word-wrap: break-word;
}

.message.user .message-content {
  background-color: #3498db;
  color: white;
}

.message.assistant .message-content {
  background-color: #e9ecef;
  color: #333;
}

.input-area {
  display: flex;
  padding: 1rem;
  background-color: white;
  border-top: 1px solid #eee;
}

.message-input {
  flex: 1;
  padding: 0.75rem;
  border: 1px solid #ddd;
  border-radius: 4px;
  resize: none;
  height: 60px;
  font-family: inherit;
  font-size: 1rem;
}

.send-button {
  margin-left: 1rem;
  padding: 0.75rem 1.5rem;
  background-color: #3498db;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 1rem;
}

.send-button:hover:not(:disabled) {
  background-color: #2980b9;
}

.send-button:disabled {
  background-color: #bdc3c7;
  cursor: not-allowed;
}

.settings {
  margin-top: 1.5rem;
  padding: 1rem;
  background-color: #f8f9fa;
  border-radius: 8px;
  display: flex;
  gap: 2rem;
  flex-wrap: wrap;
}

.setting-item {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.setting-item label {
  font-weight: bold;
}

.model-select {
  padding: 0.5rem;
  border: 1px solid #ddd;
  border-radius: 4px;
}

.slider {
  width: 150px;
}
</style>