<template>
  <div class="image-container">
    <h1>OpenAI Image Generator</h1>
    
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
    
    <div class="generator-section">
      <div class="input-area">
        <textarea 
          v-model="prompt" 
          placeholder="Describe the image you want to generate..."
          class="prompt-input"
        ></textarea>
        
        <div class="settings">
          <div class="setting-item">
            <label for="size">Image Size:</label>
            <select v-model="size" id="size" class="size-select">
              <option value="256x256">256x256</option>
              <option value="512x512">512x512</option>
              <option value="1024x1024">1024x1024</option>
            </select>
          </div>
          
          <div class="setting-item">
            <label for="num-images">Number of Images:</label>
            <select v-model="numImages" id="num-images" class="num-images-select">
              <option value="1">1</option>
              <option value="2">2</option>
              <option value="3">3</option>
              <option value="4">4</option>
            </select>
          </div>
        </div>
        
        <button 
          @click="generateImage" 
          :disabled="loading || !prompt.trim()"
          class="generate-button"
        >
          {{ loading ? 'Generating...' : 'Generate Image' }}
        </button>
      </div>
      
      <div class="results" v-if="generatedImages.length > 0">
        <h3>Generated Images:</h3>
        <div class="image-grid">
          <div 
            v-for="(image, index) in generatedImages" 
            :key="index" 
            class="image-item"
          >
            <img :src="image.url" :alt="`Generated image ${index + 1}`" />
            <a :href="image.url" target="_blank" class="download-link">Download</a>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import OpenAIService from '../components/OpenAIService.vue'

export default {
  name: 'ImageView',
  data() {
    return {
      apiKey: '',
      prompt: '',
      size: '512x512',
      numImages: 1,
      loading: false,
      generatedImages: []
    }
  },
  mounted() {
    // 检查本地存储中的API密钥
    const savedApiKey = localStorage.getItem('openai-image-api-key')
    if (savedApiKey) {
      this.apiKey = savedApiKey
    }
  },
  methods: {
    async generateImage() {
      if (!this.prompt.trim() || this.loading) return
      
      this.loading = true
      this.generatedImages = []
      
      try {
        // 保存API密钥到本地存储
        if (this.apiKey) {
          localStorage.setItem('openai-image-api-key', this.apiKey)
        }
        
        // 使用OpenAIService调用API
        const response = await OpenAIService.imageGeneration(
          this.apiKey,
          this.prompt,
          this.numImages,
          this.size
        )
        
        // 处理返回的图像URL
        this.generatedImages = response.data.map(img => ({
          url: img.url
        }))
      } catch (error) {
        console.error('Error calling OpenAI Image API:', error)
        alert(`Error: ${error.response?.data?.error?.message || error.message}`)
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
.image-container {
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

.generator-section {
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
}

.input-area {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.prompt-input {
  width: 100%;
  padding: 1rem;
  border: 1px solid #ddd;
  border-radius: 4px;
  resize: vertical;
  height: 120px;
  font-family: inherit;
  font-size: 1rem;
}

.settings {
  display: flex;
  gap: 2rem;
  flex-wrap: wrap;
}

.setting-item {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
  flex: 1;
  min-width: 200px;
}

.setting-item label {
  font-weight: bold;
}

.size-select, .num-images-select {
  padding: 0.5rem;
  border: 1px solid #ddd;
  border-radius: 4px;
}

.generate-button {
  align-self: flex-start;
  padding: 0.75rem 1.5rem;
  background-color: #27ae60;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 1rem;
  width: 200px;
}

.generate-button:hover:not(:disabled) {
  background-color: #219653;
}

.generate-button:disabled {
  background-color: #bdc3c7;
  cursor: not-allowed;
}

.results {
  margin-top: 2rem;
}

.image-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 1.5rem;
  margin-top: 1rem;
}

.image-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 0.5rem;
}

.image-item img {
  max-width: 100%;
  border-radius: 8px;
  box-shadow: 0 4px 8px rgba(0,0,0,0.1);
}

.download-link {
  padding: 0.5rem 1rem;
  background-color: #3498db;
  color: white;
  text-decoration: none;
  border-radius: 4px;
  font-size: 0.9rem;
}

.download-link:hover {
  background-color: #2980b9;
}
</style>