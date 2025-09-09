# OmniAssist 🚀

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
![Status](https://img.shields.io/badge/status-in%20development-orange)

**English** | [**中文**](#omniassist---中文版)

**OmniAssist — A cross-platform local AI assistant.**

## About the Name

*   **Name**: OmniAssist
*   **Pronunciation**: `OM-nee uh-SIST` (/ˈɒmni əˈsɪst/)
*   **Meaning**: A combination of "Omni" (all/every) and "Assist", reflecting its nature as a cross-platform assistant.
*   **Origin**: The name was suggested by ChatGPT.

## ✨ Core Technologies

*   **UI Framework**: A unified UI for **iOS / Android / Windows / macOS / Linux** built with Jetpack Compose Multiplatform.
*   **Inference Engine**: Integrates `llama.cpp` to automatically detect hardware and select the optimal inference backend (Metal / Vulkan / CUDA / CPU, etc.).
*   **Library Management**:
    *   **Mobile**: Directly uses official pre-built dynamic libraries.
    *   **Desktop**: Dynamically loads corresponding runtimes for different hardware.

## 📸 Screenshots

*(Screenshots will be added as the UI develops)*

| Android | iOS | Windows | macOS |
| :---: | :---: | :---: | :---: |
| *Coming Soon* | *Coming Soon* | *Coming Soon* | *Coming Soon* |

## 🎯 Roadmap

*   [ ] **Phase 1: Core Functionality**
    *   [ ] Basic chat UI.
    *   [ ] Integrate `llama.cpp` and implement the native bridge.
    *   [ ] Basic model loading and text generation.
*   [ ] **Phase 2: Platform Expansion**
    *   [ ] Finalize Android & iOS builds.
    *   [ ] Implement automatic hardware backend detection.
*   [ ] **Phase 3: Feature Enrichment**
    *   [ ] UI for model management.
    *   [ ] Conversation history.
    *   [ ] Settings panel for model parameters.
*   [ ] **Phase 4: Advanced Features**
    *   [ ] Support for vision models (LLaVA).
    *   [ ] RAG (Retrieval-Augmented Generation) integration.

## 🛠️ Development Environment

*   JDK 21

## 📄 License

This project is licensed under the **[MIT License](LICENSE)**.

---

<br>

# OmniAssist - 中文版

[**English**](#omniassist-) | **中文**

**OmniAssist —— 跨平台本地 AI 助手。**

## 关于名字

*   **名称**: OmniAssist
*   **读音**: `OM-nee uh-SIST` (/ˈɒmni əˈsɪst/)
*   **寓意**: "Omni" (前缀，意为“全方位、所有”) + "Assist" (辅助)，代表它是一个旨在全平台运行的助手。
*   **来源**: 该名称由 ChatGPT 提供。

## ✨ 核心技术

*   **UI 框架**: 使用 Jetpack Compose Multiplatform 构建统一 UI，支持 **iOS / Android / Windows / macOS / Linux**。
*   **推理引擎**: 集成 `llama.cpp`，自动检测硬件条件并选择最优推理后端（Metal / Vulkan / CUDA / CPU 等）。
*   **库管理**:
    *   **移动端**: 直接调用官方预编译的动态库。
    *   **桌面端**: 动态加载对应硬件的运行库。

## 📸 应用截图

*(截图将在 UI 开发过程中陆续添加)*

| Android | iOS | Windows | macOS |
| :---: | :---: | :---: | :---: |
| *敬请期待* | *敬请期待* | *敬请期待* | *敬请期待* |

## 🎯 发展路线图

*   [ ] **第一阶段: 核心功能**
    *   [ ] 基础聊天界面。
    *   [ ] 集成 `llama.cpp` 并实现原生桥接。
    *   [ ] 实现模型加载和文本生成。
*   [ ] **第二阶段: 平台扩展**
    *   [ ] 完成 Android 和 iOS 构建。
    *   [ ] 实现硬件后端自动检测。
*   [ ] **第三阶段: 功能丰富化**
    *   [ ] 模型管理 UI。
    *   [ ] 对话历史记录。
    *   [ ] 模型参数设置面板。
*   [ ] **第四阶段: 高级功能**
    *   [ ] 支持视觉模型 (LLaVA)。
    *   [ ] 集成 RAG (检索增强生成)。

## 🛠️ 开发环境

*   JDK 21

## 📄 开源许可

本项目采用 **[MIT 许可证](LICENSE)**。
