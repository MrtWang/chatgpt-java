<!-- 这是一个用于导出API调用方法的组件，实际使用时会将这些方法导入到需要的组件中 -->
<script>
import axios from 'axios'

// 定义API调用方法
const OpenAIService = {
  // 聊天完成API
  async chatCompletion(apiKey, messages, model = 'gpt-3.5-turbo', temperature = 0.7) {
    try {
      const response = await axios.post(
        'https://api.openai.com/v1/chat/completions',
        {
          model,
          messages,
          temperature
        },
        {
          headers: {
            'Authorization': `Bearer ${apiKey}`,
            'Content-Type': 'application/json'
          }
        }
      )
      return response.data
    } catch (error) {
      throw error
    }
  },

  // 图像生成API
  async imageGeneration(apiKey, prompt, n = 1, size = '512x512') {
    try {
      const response = await axios.post(
        'https://api.openai.com/v1/images/generations',
        {
          prompt,
          n: parseInt(n),
          size
        },
        {
          headers: {
            'Authorization': `Bearer ${apiKey}`,
            'Content-Type': 'application/json'
          }
        }
      )
      return response.data
    } catch (error) {
      throw error
    }
  }
}

export default OpenAIService
</script>