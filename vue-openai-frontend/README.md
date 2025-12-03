# Vue OpenAI Frontend

这是一个使用Vue 3构建的前端应用，用于与OpenAI API进行交互。该应用支持聊天功能（使用GPT模型）和图像生成功能。

## 功能特性

- 聊天界面：与GPT-3.5 Turbo或GPT-4模型进行对话
- 图像生成：根据文本描述生成图像
- API密钥管理：安全地存储和使用API密钥
- 响应式设计：适配不同屏幕尺寸

## 技术栈

- Vue 3
- Vue Router
- Axios
- OpenAI API

## 安装和运行

1. 确保你已安装Node.js（版本>=12.0.0）

2. 安装依赖：
   ```bash
   npm install
   ```

3. 启动开发服务器：
   ```bash
   npm run serve
   ```

4. 在浏览器中打开 `http://localhost:8080` 访问应用

## 配置

### API密钥

应用会自动保存您输入的API密钥到浏览器的本地存储中，下次访问时会自动填充。

## 使用说明

### 聊天功能

1. 在API密钥输入框中输入您的OpenAI API密钥
2. 选择要使用的模型（GPT-3.5 Turbo或GPT-4）
3. 调整温度参数以控制输出的随机性
4. 在输入框中输入您的消息并点击"Send"或按Enter键发送

### 图像生成功能

1. 在API密钥输入框中输入您的OpenAI API密钥
2. 在文本框中描述您想要生成的图像
3. 选择图像尺寸（256x256, 512x512, 或 1024x1024）
4. 选择要生成的图像数量
5. 点击"Generate Image"按钮生成图像

## 项目结构

```
src/
├── components/          # 可复用的组件
│   └── OpenAIService.vue # OpenAI API服务
├── views/              # 页面组件
│   ├── ChatView.vue    # 聊天页面
│   └── ImageView.vue   # 图像生成页面
├── router/             # 路由配置
├── App.vue             # 根组件
└── main.js             # 应用入口
```

## 生产构建

要构建生产版本，请运行：

```bash
npm run build
```

这将在 `dist/` 目录中生成优化后的静态文件。

## 注意事项

- 请妥善保管您的API密钥，不要在公共场合泄露
- 使用API时请注意OpenAI的使用限制和费用
- 本应用仅在客户端存储API密钥，刷新页面后密钥不会丢失

## 许可证

MIT