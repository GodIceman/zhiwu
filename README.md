<div align="center">
  <img src="public/zhiwu-icon.png" width="96" height="96" alt="知物图标" />
  <h1>知物</h1>
  <p><strong>看见物品的时间，也看见消费的价值。</strong></p>
  <p>一款本地优先的个人物品与订阅价值管理工具。</p>
  <p>
    <a href="README.md">简体中文</a> ·
    <a href="README.en.md">English</a>
  </p>
  <p>
    <a href="https://godiceman.github.io/zhiwu/">在线体验 1.1.34</a> ·
    <a href="https://github.com/GodIceman/zhiwu/releases/latest/download/zhiwu-android.apk">下载安卓版（APK）</a> ·
    <a href="https://github.com/GodIceman/zhiwu/releases">版本发布</a> ·
    <a href="CHANGELOG.md">更新日志</a>
  </p>
</div>

> 无需账号，没有后端。你的物品、费用和备注保存在当前设备中，并可随时导出。

## 在线体验与安装

打开[知物网页版](https://godiceman.github.io/zhiwu/)即可开始，可以空白起步，也可以先看看示例。

- **iPhone / iPad**：用 Safari 打开，选择「分享 → 添加到主屏幕」。如果看到「作为网页 App 打开」选项，打开它再点「添加」。
- **Android**：下载并打开[安卓版 APK](https://github.com/GodIceman/zhiwu/releases/latest/download/zhiwu-android.apk)。如果系统提示，按提示允许当前来源安装应用。也可以用 Chrome 打开网页版，选择「⋮ → 添加到主屏幕」。
- **电脑**：直接在浏览器使用。Chrome 等支持安装网页应用的浏览器也可以从地址栏或菜单安装。

网页版（PWA）可直接在浏览器使用或添加到主屏幕。GitHub Release 提供安卓安装包、版本说明与源码。

## 为什么做知物

知物把物品和订阅放在同一个时间视角里。你可以查看物品陪伴了多久、单件日均花费多少，也可以留意各项服务的费用和续费日期。

<div align="center">
  <img src="docs/images/overview-items.png" width="31%" alt="物品价值总览" />
  <img src="docs/images/overview-services.png" width="31%" alt="订阅服务总览" />
  <img src="docs/images/dark-mode.png" width="31%" alt="知物深色模式" />
</div>

## 核心能力

- **物品价值**：记录购买金额和拥有日期，自动计算日均持有成本。
- **订阅管理**：统一管理月付、年付、一次购买和免费服务。
- **时间洞察**：通过拥有时长与续费日程，发现最值得关注的记录。
- **清晰分类**：把物品分为数码、家居、穿戴、运动、日用五类，常见种类有专属图标，也可以添加自定义种类。
- **本地优先**：数据保存在 IndexedDB，不上传个人消费记录。
- **数据自主**：支持 JSON 备份恢复和 CSV 导出，不锁定用户数据。

<div align="center">
  <img src="docs/images/add-item.png" width="31%" alt="新增物品" />
  <img src="docs/images/add-service.png" width="31%" alt="新增订阅服务" />
  <img src="docs/images/service-detail.png" width="31%" alt="服务详情" />
</div>

## 数据与隐私

知物不要求注册账号，也没有远程业务后端。应用数据默认仅存储在浏览器或 Android WebView 的本地数据库中。卸载应用、清除站点数据或更换设备前，请先导出 JSON 备份。

示例会计入统计，可在设置中清空。服务折合月均和年均是参考值。续费日期可以在应用内查看。

完整说明见[数据与隐私](docs/PRIVACY.md)。

## 本地运行

需要 Node.js 22 或更高版本。

```bash
npm ci
npm run dev
```

运行完整质量检查：

```bash
npm run check
```

构建 Web/PWA：

```bash
npm run build
```

同步 Android 工程：

```bash
npm run android:sync
```

iOS 原生工程可在 [iOS 验证分支](https://github.com/GodIceman/zhiwu/tree/verify/ios-1.1.34) 查看，目前处于模拟器验证阶段。

## 技术实现

- React、TypeScript、Vite
- IndexedDB + `idb`
- Vitest、Testing Library、Playwright
- Vite PWA
- Capacitor Android
- GitHub Actions 与 GitHub Pages

项目的设计决策、质量方法和人机协作过程记录在[《构建知物》](docs/BUILDING_WITH_AI.md)中。代码实现主要由 Codex 在明确的产品规格和验收反馈下完成；产品定义、UI、交互、验收与测试策略由项目发起者负责。

## 参与项目

欢迎提交问题、建议和改进。开始前请阅读[贡献指南](CONTRIBUTING.md)与[安全说明](SECURITY.md)。

## 许可证

知物使用 [MIT License](LICENSE) 开源。
