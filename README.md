# IP信息查询 Android应用

一个用于查看手机IP地址及相关网络信息的Android应用。

## 功能特性

### 本地网络信息
- **网络类型**: 显示当前连接的网络类型（WiFi/移动数据/以太网/VPN）
- **WiFi名称**: 显示当前连接的WiFi SSID
- **本地IP**: 显示设备在局域网中的IP地址
- **MAC地址**: 显示设备MAC地址（Android 6.0+受系统限制）

### 公网IP信息
- **公网IP地址**: 显示当前设备的公网IP
- **地理位置**: 国家、省份、城市信息
- **运营商**: ISP和运营商信息
- **时区**: 所在时区
- **经纬度**: 大致的地理坐标

### 技术信息
- **IP版本**: IPv4或IPv6
- **ASN**: 自治系统号
- **查询时间**: 信息获取时间

## 技术架构

- **最低SDK**: Android 7.0 (API 24)
- **目标SDK**: Android 14 (API 34)
- **开发语言**: Java
- **架构**: 原生Android + Material Design 3

### 主要依赖
- **AndroidX AppCompat**: 兼容性支持库
- **Material Components**: Material Design组件
- **OkHttp**: 网络请求库
- **Gson**: JSON解析库

## 项目结构

```
IPInfoApp/
├── app/
│   ├── build.gradle              # 应用构建配置
│   ├── proguard-rules.pro        # ProGuard规则
│   └── src/main/
│       ├── AndroidManifest.xml   # 清单文件
│       ├── java/com/example/ipinfoapp/
│       │   ├── MainActivity.java     # 主界面
│       │   ├── NetworkUtils.java     # 网络工具类
│       │   ├── IPInfo.java          # IP信息数据模型
│       │   └── IPInfoService.java   # IP信息服务
│       └── res/
│           ├── layout/
│           │   └── activity_main.xml # 主界面布局
│           ├── values/
│           │   ├── colors.xml        # 颜色资源
│           │   ├── strings.xml       # 字符串资源
│           │   └── themes.xml        # 主题资源
│           ├── drawable/
│           │   └── ic_launcher_foreground.xml # 应用图标前景
│           ├── mipmap-*/              # 应用图标资源
│           └── xml/
│               ├── backup_rules.xml
│               └── data_extraction_rules.xml
├── build.gradle               # 项目构建配置
├── settings.gradle           # 项目设置
├── gradle.properties         # Gradle属性
└── gradle/wrapper/
    └── gradle-wrapper.properties
```

## 构建方法

### 环境要求
- JDK 8 或更高版本
- Android SDK (API 34)
- Gradle 8.2

### 使用Android Studio构建
1. 用Android Studio打开项目目录
2. 等待Gradle同步完成
3. 点击 Build > Build Bundle(s) / APK(s) > Build APK(s)
4. APK文件位于 `app/build/outputs/apk/debug/`

### 使用命令行构建
```bash
# Linux/macOS
./gradlew assembleDebug

# Windows
gradlew.bat assembleDebug
```

## 权限说明

应用需要以下权限：
- `INTERNET`: 用于获取公网IP信息
- `ACCESS_NETWORK_STATE`: 用于获取网络连接状态
- `ACCESS_WIFI_STATE`: 用于获取WiFi相关信息

## API说明

应用使用 [ip-api.com](http://ip-api.com) 免费API获取公网IP信息：
- 免费使用
- 无需API密钥
- 支持中文返回
- 请求频率限制：45次/分钟

## 注意事项

1. **MAC地址获取**: Android 6.0及以上版本，系统限制应用获取真实MAC地址
2. **WiFi名称**: Android 9.0及以上版本，需要位置权限才能获取WiFi SSID
3. **网络权限**: 需要网络权限才能获取公网IP信息
4. **后台运行**: 本应用不支持后台运行，每次打开都会刷新信息

## 截图预览

应用界面包含：
- 蓝色主题的顶部工具栏
- 白色卡片式信息展示区域
- Material Design风格的刷新按钮
- 清晰的信息层级布局

## ☕ 打赏开发者

如果这个项目对你有帮助，欢迎打赏支持开发者继续维护。

**微信扫码打赏：**

![微信收款码](app/src/main/res/drawable/wechat_pay.jpg)

## 开源协议

本项目采用 [MIT License](LICENSE) 开源协议。

```
MIT License

Copyright (c) 2025 IPInfoApp

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.
```

## 版本历史

### v1.1.0
- 添加打赏功能
- 优化界面交互体验

### v1.0.0
- 初始版本
- 支持本地网络信息显示
- 支持公网IP信息查询
- Material Design 3 界面设计
- 点击复制信息功能
- MIT开源协议
