<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>SystemHelper</h1>
  <p>
    面向 Android 的系统辅助与自动化应用
  </p>

  <p><code>com.securitycenter.systemhelper</code></p>

  <p>
    <a href="https://github.com/JimsZack/systemhelper/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/JimsZack/systemhelper?label=Release"/></a>
    <a href="https://github.com/JimsZack/systemhelper/issues"><img alt="GitHub issues" src="https://img.shields.io/github/issues/JimsZack/systemhelper?color=A24232&label=Issues"/></a>
    <a href="https://github.com/JimsZack/systemhelper/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/JimsZack/systemhelper?color=534BAE&label=License"/></a>
    <br>
    <a href="https://developer.android.com/studio/archive"><img alt="Android Studio" src="https://img.shields.io/badge/Android%20Studio-2023.3+-B64FC8"/></a>
    <a href="https://www.jetbrains.com/idea/download/other.html"><img alt="IntelliJ IDEA" src="https://img.shields.io/badge/IntelliJ%20IDEA-2023.3+-EE4677"/></a>
  </p>
</div>

******

### 语言 (Languages)

******

当前自述文件 `README.md` 支持以下语言:

 - 简体中文 [zh-Hans] # 当前
 - [繁體中文 (香港) [zh-Hant-HK]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-HK.md)
 - [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-TW.md)
 - [English [en]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-en.md)
 - [Français [fr]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-fr.md)
 - [Español [es]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-es.md)
 - [日本語 [ja]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ja.md)
 - [한국어 [ko]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ko.md)
 - [Русский [ru]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ru.md)
 - [العربية [ar]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ar.md)

******

### 简介

******

SystemHelper 是一个独立维护的 Android 系统辅助与自动化应用。

本仓库是基于 AutoJs6 衍生并独立维护的下游项目, 不是 AutoJs6 官方项目或发行版。我们保留适用的上游许可证、版权和来源声明, 并逐步拆分应用身份、模块边界与本地审查后的插件实现。

* [上游项目历史与来源说明](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [归档的协议规范](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

******

### 功能

******

* 可用作 JavaScript IDE (代码补全/变量重命名/代码格式化)
* 支持基于 [无障碍服务](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService) 的自动化操作
* 支持浮动按钮快捷操作 (脚本录制及运行/查看包名及活动/布局分析)
* 支持选择器 API 并提供控件遍历/获取信息/控件操作 (类似 [UiAutomator](https://developer.android.com/training/testing/ui-automator))
* 支持布局界面分析 (类似 Android Studio 的 LayoutInspector)
* 支持录制功能及录制回放
* 支持屏幕截图/保存截图/图片找色/图片匹配
* 支持 [E4X](https://zh.wikipedia.org/wiki/E4X) (ECMAScript for XML) 编写界面
* 支持将脚本文件或项目打包为 APK 文件
* 支持利用 Root 权限扩展功能 (屏幕点击/滑动/录制/Shell)
* 支持作为 Tasker 插件使用
* 支持连接 VSCode 进行桌面开发（需要单独维护的上游 [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension)）

插件中心读取官方索引与已安装 manifest 中的原生页对齐信息，并在 16 KB 设备安装或启用不兼容版本前发出提示。[Android 16 KB 页面大小指南](https://developer.android.com/guide/practices/page-sizes)

插件中心列表是指向独立分发软件包的目录元数据，并非内置实现。索引条目或 APK 哈希不等于源码已验证；请参阅[插件来源清单与审查说明](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md#plugin-center-sources)。

******

### 环境

******

- Android 操作系统
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://zh.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] 及以上

SystemHelper 的 [发行页](https://github.com/JimsZack/systemhelper/releases) 目前提供 3 个 APK: arm64-v8a、armeabi-v7a 与 universal, 按内置原生库适用的 CPU 架构区分:

- `arm64-v8a`: 64 位 ARM 设备, 即近年的绝大多数手机与平板
- `armeabi-v7a`: 32 位 ARM 设备, 多为较旧的手机, 或只运行 32 位应用的系统
- `universal`: 包含以上全部 ABI, 可安装在任何设备上, 体积只略大于单一 ABI 版本 (以 6.8.0 为例约多 1.2 MB)

不确定下载哪个时, 选择文件名含 `universal` 的 APK; 各 APK 签名与版本号相同, 之后可以互相覆盖安装.

******

### 指南

******

当前手册仍指向上游 AutoJs6 文档，仅供兼容参考；SystemHelper 自己的应用文档将逐步建立。

* [应用文档](https://supermonster003.github.io/AutoJs6-Documentation)
* [疑难解答](https://supermonster003.github.io/AutoJs6-Documentation/#/qa)
* [项目编译构建](#project-compilation-and-build)

******

### 发行历史

******

# v6.9.1

###### 2026/12/10 - SystemHelper 6.9.1

* `新增` Plugin Center 设置新增 File Inspector 内置源码开关. 默认关闭; 启用后使用随 SystemHelper 提供的内置实现, 关闭时保留独立插件回退路径.
* `优化` File Inspector 仅以只读方式访问用户选择的内容 URI, 并使用有界流式读取; 其源码以 MPL-2.0 许可集成, 上游来源与通知保留在 NOTICE.
* `优化` 部分依赖或本地库版本调整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v691)_

# v6.9.0

###### 2026/12/10 - SystemHelper 6.9.0

* `提示` SystemHelper 6.9.0 延续 AutoJs6 6.8.1 源码, 并使用独立的应用身份.
* `新增` Plugin Center 设置新增 APK Builder Template 的内置源码开关. 默认关闭; 启用后使用 SystemHelper 随包提供的实现, 关闭时继续使用独立插件.
* `修复` 宿主发布 APK 现在会同时打包内置模板和默认签名密钥库, CI 也会检查这两个资源.
* `优化` APK Builder 实现由宿主和独立插件项目共用; 插件来源清单记录索引来源和逐项审核状态.
* `优化` 部分依赖或本地库版本调整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v690)_

# v6.8.1

###### 2026/12/05 - 最终版本, 项目已停止维护

* `提示` AutoJs6 已于 2026 年 12 月 2 日宣布永久停止维护, 6.8.1 是最后一个版本; 源码, 文档与历史讨论保留在 GitHub, 各仓库于 2026 年 12 月归档为只读
* `提示` 域名 autojs6.com 在 2027 年 3 月 23 日到期后不再属于本项目, 旧版本里的在线文档与短链届时失效, 请以 GitHub 上的地址为准, 文档的新地址是 https://supermonster003.github.io/AutoJs6-Documentation/
* `提示` Pinyin4j 插件 1.4.0 与 Java Libraries 插件 1.0.0 需要 AutoJs6 6.8.1, 升级后脚本可再次直接使用其中的 Java 类 (如 net.sourceforge.pinyin4j.PinyinHelper, org.apache.commons.lang3.StringUtils), 写法与 6.8.0 之前相同, 打包应用也可带入这些类
* `提示` 打包应用不再包含只供 AutoJs6 使用的功能, camera, gallery, terminal 等需要插件的模块在打包应用中不可用, 调用时报 PACKAGED_APP_UNAVAILABLE
* `新增` "需要安装插件" 对话框, 用于在脚本因缺少插件而失败时列出缺少的插件, 点 "去安装" 即打开插件安装向导并选中它们 (后台运行时改为发送通知, 并在日志中给出安装链接)
* `新增` 插件中心与主页插件标签页的插件列表支持按分类筛选, 列表上方的标签行列出各分类及插件数, 可与搜索, 筛选及排序同时使用 (AutoJs4 Runtime 改列入 "脚本运行时", Bundled Libraries 与 Java Libraries 改列入新增的 "脚本库")
* `新增` 插件中心, 主页插件标签页与插件安装向导的插件列表支持多列显示, 插件中心与插件标签页还支持分栏, 每栏有各自的分类, 筛选, 排序与搜索 (默认按列表宽度自动分列, 也可为竖屏与横屏分别设置; 列较窄时按钮收进 "更多" 菜单, 状态改由名称颜色与图标表示) (入口: 插件中心菜单 > 多栏显示)
* `新增` 插件中心支持一次更新全部可更新的插件: 列表上方显示可更新的插件数与合计大小, 点 "全部更新" 打开清单, 确认后依次下载并安装所勾选的插件 (可中途停止, 已下载的安装包保留; 已关闭的插件更新后仍保持关闭)
* `新增` 插件中心与主页插件标签页的插件列表支持长按多选, 可对所选插件批量启用, 禁用, 更新, 安装, 卸载与隐藏, 以及显示或隐藏启动器图标 (每项操作只作用于适用的插件, 完成后提示处理与跳过的个数)
* `新增` 插件中心全局设置页面增加 "预下载更新包" 开关与 "安装包缓存" 选项, 前者在不计流量的网络上随每天的更新检查预先下载插件新版本, 后者用于查看并清理下载的安装包 (预下载需要开启 "自动检查插件更新") (入口: 插件中心菜单 > 全局设置)
* `新增` 插件中心的插件设置页增加 "打开插件设置页", "发行历史" 与 "关于插件与开发者", 分别用于打开插件自身的设置页 (如 MCP Server 的端口与令牌), 查看各版本的更新内容, 以及查看开发者信息并打开项目页; 第三方插件可在清单中声明自己的设置页 (参阅 项目文档 > [插件设置页入口](https://supermonster003.github.io/AutoJs6-Documentation/#/plugins?id=%e6%8f%92%e4%bb%b6%e8%ae%be%e7%bd%ae%e9%a1%b5%e5%85%a5%e5%8f%a3))
* `新增` 插件详情对话框菜单增加 "选择 ABI 下载安装", 用于手动选择要下载的插件 ABI 版本 (不适用的项置灰并说明原因), 所选 ABI 按插件记住, 之后的更新沿用, 也可改回 "自动" (入口: 插件中心 > 插件详情 > 菜单 > 选择 ABI 下载安装)
* `新增` 脚本可再次直接使用官方插件导出的 Java 类, 写法与 6.8.0 之前相同 (目前为 Pinyin4j 插件 1.4.0 及以上版本中的 Pinyin4j, Java Libraries 插件 1.0.0 及以上版本中的 Apache Commons Lang3, Commons IO 与 Jackson); 插件未安装或未启用, 或用到 6.8.0 起不再内置的 Java 库时, 错误消息之后给出安装指引或替代模块
* `新增` 打包应用支持带入脚本用到的官方插件 Java 包 (目前为 Pinyin4j 与 Java Libraries 插件), 运行打包应用的设备无需再安装这些插件 (打包设备须已安装并启用对应插件; 未能带入时打包成功对话框说明原因)
* `新增` alarms 模块, 用于新建, 修改, 删除及查询闹钟, 控制正在响铃的闹钟, 使用计时器与秒表, 并可为闹钟绑定脚本或在脚本中监听闹钟事件 (需要 3-Chime Alarm 插件, 计时器与秒表需要 1.1.0 及以上版本)
* `新增` alarms 模块支持节假日与关闭挑战: alarms.holidays 用于查询节假日与补班日, 闹钟可在节假日跳过或只在工作日响; 新建闹钟时可要求先答对算术题, 摇晃手机或输入文字才能关闭 (节假日需要 3-Chime Alarm 1.2.0, 关闭挑战需要 1.3.0 及以上版本)
* `新增` alarms.system, 用于经系统时钟应用设置闹钟与计时器, 打开闹钟或计时器列表, 关闭或贪睡正在响铃的闹钟, 以及查询系统中的下一个闹钟 (不需要插件, 实际效果取决于系统时钟应用)
* `新增` camera 模块, 用于列出镜头, 在界面或悬浮窗中预览, 逐帧分析 (帧可直接交给 ocr, barcode 等模块识别), 拍照, 以及控制闪光灯, 变焦, 曝光与对焦 (需要 3-Prism Camera 插件) (参阅 示例代码 > 3-Prism Camera)
* `新增` video 与 audio 模块 (也可写作 $video / $audio), 用于视频与音频的剪辑, 拼接, 变速, 转码, 截取帧, 生成 GIF, 字幕与混音等加工, Node.js 及 Bun 脚本也可使用 (需要 3-Slate Studio 插件; Bun 脚本需在 Bun Runtime 插件设置中开启 "Bun 视频与音频") (参阅 示例代码 > 3-Slate Studio)
* `新增` video.record 与 audio.record, 用于录制屏幕 (可同时录入麦克风或设备播放的声音) 及录音, 停止后才把文件保存到目标位置, 取消或出错时不留下文件, Node.js 及 Bun 脚本的 recorder 模块同样如此 (不需要插件; 录制屏幕前需调用 images.requestScreenCapture)
* `新增` xlsx 模块 (也可写作 $xlsx), 用于读写, 转换, 合并, 拆分及加密 xlsx/xlsm/xls/csv/tsv/ods 表格文件, 按单元格编辑工作表, 按模板填入数据生成报表, 添加图表, 把表格渲染为图片及在查看器中显示表格 (需要 3-Tally Sheet 插件, 模板, 图表, 图片与 ods 需要 1.1.0 及以上版本) (参阅 示例代码 > 3-Tally Sheet)
* `新增` pdf 模块 (也可写作 $pdf), 用于读取 PDF 的信息, 文字与目录, 把页面渲染为图片, 合并, 拆分与重排页面, 由图片, 文字或 HTML 生成 PDF, 加密, 填写表单, 加水印与页码, 压缩, 修改文档属性, 以及把扫描件识别为可搜索的 PDF (需要 3-Paper PDF 插件, 表单, 水印, 压缩与可搜索 PDF 需要 1.1.0 及以上版本, 可搜索 PDF 还需要任一 OCR 插件) (参阅 示例代码 > 3-Paper PDF)
* `新增` 打包应用支持 xlsx 与 pdf 模块, 运行时需要 3-Tally Sheet 或 3-Paper PDF 插件 (打包时自动加入所需权限; Node.js 项目需声明 files 能力, Bun 项目需在 hostCapabilities 中声明 xlsx.control 或 pdf.control)
* `新增` "打包应用" 页面新增 "保留语言" 与 "系统服务" 选项, 可只保留部分界面语言以减小体积, 也可不声明无障碍服务或通知监听服务, 打包应用就不会出现在系统的对应列表中 (需要 APK Builder Template 插件 1.3.0 或更高版本)
* `新增` 项目配置页的菜单增加 "改用规范键名", 把 project.json 中的别名键 (如 package, version_code, splashText) 一次改为规范键名, 各项设置不变 (参阅 项目文档 > [改用规范键名](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e6%94%b9%e7%94%a8%e8%a7%84%e8%8c%83%e9%94%ae%e5%90%8d)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_
* `新增` 官方插件可把生成的代码在 AutoJs6 编辑器中打开为未保存的新脚本, 由用户确认后保存
* `新增` "管理 AutoJs6 设置" 页面的导出, 导入与周期备份支持官方插件的设置, 含密钥或令牌的插件默认不勾选并加密保存, settings.categories 与 settings.export 也可列出与导出插件设置 (需要插件支持, 首批为 3-Macaw Speech 1.5.0, MCP Server 1.3.0 及 3-Stove Agent 1.4.0 或更高版本) (参阅 项目文档 > [设置](https://supermonster003.github.io/AutoJs6-Documentation/#/settings))
* `新增` 伴生包 (.aj6pack 文件), 用于把官方插件, 设置, 权限配置与工作目录中的脚本打包成一个文件, 在新装 AutoJs6 的设备上一次完成插件安装, 设置导入, 权限申请与文件写入 (凭据加密保存, 应用前先校验并确认) (入口: 设置 > 管理 AutoJs6 设置 > 导出伴生包 / 应用伴生包) (参阅 项目文档 > [伴生包](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack))
* `新增` 伴生包支持从电脑经 adb 部署到一台或多台设备: 配合电脑端命令行 autojs6-companion (npm 包), 一条命令完成 AutoJs6 与插件的安装, 权限授予, 设置导入与文件写入, 设备上通常不需要点按 (需要开启 USB 调试) (参阅 项目文档 > [伴生包](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack?id=从电脑部署))
* `新增` 开发者选项页面增加 "清理插件中心缓存" 选项, 用于清理在线索引, 已安装插件信息, 下载的安装包与图标缓存 (入口: 设置 > 开发者 > 开发者选项 > 缓存与重置)
* `新增` 设置页面增加 "屏幕捕获范围" 选项, 用于在 Android 14 及以上版本的屏幕捕获授权窗口中选择单个应用或整个屏幕 (默认为整个屏幕; 只捕获单个应用时截图坐标可能与屏幕坐标不同) (入口: 设置 > 脚本运行) _[`issue #591`](https://github.com/SuperMonster003/AutoJs6/issues/591)_
* `新增` "屏幕捕获器前台服务" 的通知写明当前的捕获者 (脚本文件名, 网页标题, MCP 客户端名或插件名), 并增加 "停止" 按钮, 用于结束全部屏幕捕获会话 (适用于 HyperOS 等没有停止屏幕捕获入口的系统) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `新增` 设置页面增加 "无响应时自动重启" 选项, 用于在 AutoJs6 主线程持续无响应 (如脚本在 UI 线程中死循环) 达到所选时长后自动重启, 开发者选项增加 "无响应报告" 用于查看写入的报告 (默认 60 秒; 10 分钟内最多自动重启 2 次) (入口: 设置 > 脚本运行)
* `新增` 可经 3-Probe Debugger 插件用 VS Code 等支持调试适配器协议 (DAP) 的调试器调试 AutoJs6 脚本 (含 TypeScript) 与 Node.js 脚本, 支持断点, 日志点, 数据断点, 单步, 调用栈与变量查看, 脚本可用 debugging 模块得知自身是否正被调试 (数据断点需要插件 1.1.0 及以上版本; 用 VS Code 调试需要 VSCode 插件 1.3.0 及以上版本; 调试 Node.js 脚本还需要 Node.js Runtime 插件 2.2.0 及以上版本) (参阅 示例代码 > 3-Probe Debugger) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
* `新增` 主页抽屉增加 "调试服务" 开关, 用于开启 3-Probe Debugger 插件的调试服务供调试器连接, 文件管理器与编辑器增加 "调试运行", 让脚本先等待调试器连接再运行 (需要 3-Probe Debugger 插件)
* `新增` 代码编辑器调试时在底部显示调试面板, 分为 "变量", "监视", "调用栈", "断点" 四页, 支持条件断点, 日志点与数据断点 (值改变时暂停), 断点与监视表达式随文件保存, 子线程与定时器回调中的断点也能停下 (使用 Ace 引擎时长按行号设置断点需要 Ace Editor 插件 2.51.0 或更高版本)
* `新增` speech 模块支持预先加载并保留语音引擎 (speech.prepare 与 keepLoaded 选项), 后台唤醒会话, 读写常驻唤醒 (speech.resident) 并可把常驻唤醒词设为运行脚本, 识别结果还可带每个字词的时间戳, 用于制作字幕 (需要 3-Macaw Speech 1.6.0 及以上版本, 时间戳需要 1.7.0 及以上版本) (参阅 项目文档 > [语音](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `新增` speech.wake 方法支持 autoYield 选项参数, 用于在其他应用 (如录音机, 输入法的语音输入) 录音时自动让出麦克风, 对方停止录音后恢复; 唤醒会话的 pause/resume 方法及 speech.resident 对象的 pause/resume 方法与 paused 属性, 用于暂停唤醒词检测并释放麦克风; speech.resident.set 方法支持 autoYield, 用于设置常驻唤醒在其他应用录音时是否让出麦克风; 其他应用正在录音使插件打不开麦克风或收到静音时, 错误码为 MICROPHONE_BUSY (需要 3-Macaw Speech 1.7.0 及以上版本) (参阅 项目文档 > [语音](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `新增` 文件管理器增加收藏夹与最近访问, 用于固定常用的目录与文件及列出最近打开的文件与目录, 条目可拖动排序, 置顶与移除, 可设置点按条目时直接打开还是跳到文件位置 (最近访问的目录需打开 "记录文件夹") (入口: 路径菜单 > 收藏夹 / 最近访问, 设置 > 文件管理器)
* `新增` 文件管理器的文件列表支持多列显示, 主界面文件页还支持分栏, 每栏有各自的目录与前进后退记录, 可在栏之间直接复制与移动文件 (默认按列表宽度自动分列, 也可为竖屏与横屏分别设置列数与栏数) (入口: 路径菜单 > 多栏显示, 设置 > 文件管理器 > 多栏显示)
* `新增` 文件管理器主界面文件页, 插件中心与主页插件标签页的列表支持双指缩放: 捏合增加一列, 张开减少一列 (分栏时增减栏数), 缩放时底部的浮动条可切换显示模式并调整数字
* `新增` 文件管理器 "自定义菜单项" 页面, 用于调整文件菜单与目录菜单中各项的顺序, 显示与分组 (长按拖动排序, 可一键恢复默认) (入口: 文件 / 目录菜单 > 更多 > 自定义菜单项, 设置 > 文件管理器 > 自定义菜单项)
* `新增` 文件菜单与目录菜单为每个插件增加一级菜单, 插件的动作收在其中 (如 "AutoJs4" 菜单, 仅在安装了 AutoJs4 Runtime 插件时显示); "版本历史", "发送" 与 "用其他应用打开" 移入 "更多", 去掉 "安装 AutoJs4 Runtime" 菜单项 (可在插件中心安装)
* `新增` 文件管理器支持通过 3-Tally Sheet 插件打开 xlsx/xlsm/xls/csv/tsv/ods 表格文件, 并可对 ods 文件使用表格工具 (未安装插件时提示前往插件中心安装; ods 需要 3-Tally Sheet 插件 1.1.0 或更高版本)
* `新增` 文件管理器支持通过 3-Paper PDF 插件打开 PDF 文件, 并可在 PDF 文件的菜单中 "生成可搜索 PDF", 对扫描版 PDF 识别文字后在同一目录生成可搜索的副本 (未安装插件时提示前往插件中心安装; 生成可搜索 PDF 需要 3-Paper PDF 插件 1.1.0 或更高版本以及任一 OCR 插件)
* `修复` 部分对话框中的输入框显示错误提示时, 下划线仍为主题色, 与已变为错误色的标签不一致的问题
* `修复` 应用图标的快捷菜单中 "插件" 被 "快捷方式备份" 占位的问题, 恢复插件中心入口并统一图标与文字风格
* `修复` 亮色主题下工具栏菜单中不可用的选项与可用选项颜色相同, 难以分辨的问题
* `修复` 夜间模式设为 "跟随系统" 时, AutoJs6 未运行期间切换系统深浅主题后再打开, 插件中心等界面的部分图标与颜色仍按切换前的主题显示的问题
* `修复` 设置页等页面的分类标题在从右到左书写的布局中显示从左到右书写的文字时靠左显示, 与设置项的对齐方向相反的问题
* `修复` 使用不带 file:// 前缀的本地路径经 Intent 启动脚本时提示 "无法处理文件", 以及 app.startActivity / app.intent 的选项为运行时拼接的字符串时被忽略, 导致目标应用无法跳转到指定页面的问题 _[`issue #587`](https://github.com/SuperMonster003/AutoJs6/issues/587)_
* `修复` events 模块的按键, 触摸, 通知等事件监听器在 UI 线程执行, 导致其中调用 click 时应用无响应, 调用 findOne 等方法时报错的问题 _[`issue #590`](https://github.com/SuperMonster003/AutoJs6/issues/590)_
* `修复` 作为 Java 接口传入的 JS 函数 (如 view.setOnClickListener 的监听器) 在 UI 线程上抛出异常时 AutoJs6 崩溃, 无障碍服务也随之关闭的问题 (现在只结束出错的脚本)
* `修复` currentPackage / currentActivity / currentComponent 在返回桌面或从最近任务返回应用后一段时间内仍返回之前的应用, 以及 Shizuku 用户服务意外结束后抛出异常使脚本中断的问题 (参阅 项目文档 > [前台应用的判定](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=%e5%89%8d%e5%8f%b0%e5%ba%94%e7%94%a8%e7%9a%84%e5%88%a4%e5%ae%9a-foreground-app)) _[`issue #585`](https://github.com/SuperMonster003/AutoJs6/issues/585)_
* `修复` 监听器执行较慢时 (如 shell.spawn 进程持续输出时的 output 事件监听器), setTimeout / setInterval 定时器一直不执行的问题
* `修复` 多个脚本或引擎同时截屏时相互打断, 截图失败并反复弹出授权窗口, 其他投屏或录屏启动后 captureScreen 长时间等待后返回旧画面, 以及异步截屏偶发崩溃的问题 _[`issue #551`](https://github.com/SuperMonster003/AutoJs6/issues/551)_
* `修复` Shizuku 已运行并已授权时 shizuku.state 的 hasService 可能一直为 false, 以及 Shizuku 尚未连接时执行 shizuku 命令误报 "缺少 Shizuku 访问权限" 的问题 (现在先等待连接, 仍未连接时提示 "Shizuku 未运行或尚未连接")
* `修复` 通过 adb 命令授予 "查看使用情况权限" 后, 主页抽屉与权限申请向导仍显示未授予, auto.setFlags 启用 useUsageStats 时仍报缺少该权限的问题
* `修复` http 模块在系统代理开启, 关闭或更换后仍沿用原来的连接方式, 以及 client.proxy 设为 null 后不跟随系统代理的问题
* `修复` Rhino 引擎在 async 函数中读取 Error 对象的调用栈 (如 new Error().stack) 时可能抛出异常的问题
* `修复` Node.js 项目运行期间在编辑器中保存的源文件, 运行结束后被还原为运行开始时内容的问题
* `修复` 插件中心从插件图标开始滑动列表或切换主页标签页时误触发长按, 主页浮动按钮菜单在收起过程中再次展开时选项无法点按, 刚打开主页即切换到插件标签页可能导致崩溃, 以及浮动按钮菜单中 "插件中心" 图标偏小, 页面重建后在其他标签页长按浮动按钮仍打开插件中心的问题
* `修复` 插件列表加载完成后, 插件中心与主页插件标签页的空状态提示有时仍压在已显示的插件列表上的问题
* `修复` 主页显示欢迎提示期间界面持续重绘, 增加耗电的问题
* `修复` 插件中心新安装或刚打开开关的插件在 AutoJs6 随即被结束后启用状态未保存, 以及插件签名暂时无法读取时 (如覆盖安装期间) 已启用的插件被永久关闭的问题
* `修复` 插件中心一时无法连接插件后, 脚本调用该插件持续报 "未在插件中心启用" 或误报 "缺少插件" 的问题 (现在先重新连接插件, 仍无法连接时列表中该插件显示 "已暂时关闭" 及原因, 与手动关闭区分)
* `修复` 插件中心提示需要更高版本 AutoJs6 才能使用的插件更新, 更新后插件无法启用的问题 (现在 AutoJs6 版本满足要求之前不提示这类更新, 安装前先说明所需版本)
* `修复` 在支持 ARM 转译的 x86_64 模拟器 (如 MuMu 模拟器) 上, OpenCV, ImageQuant 与 3-Block Compose 等插件按设备而不是 AutoJs6 进程的 ABI 选择原生库而无法加载的问题 (普通手机不受影响)
* `修复` 插件安装向导在某个插件即将装完时点 "停止安装", 该插件实际已安装却在结果中记为已取消的问题
* `修复` 设备上另有应用登记为 APK 安装器 (如 MT 管理器) 时, 安装插件或 APK 前都先弹出应用选择的问题 (现在直接交给系统自带的安装器)
* `修复` 插件更新详情未按应用语言显示, 发行历史内容为空或遗漏版本的问题
* `修复` MCP 服务开关在启动完成前关闭后再次开启均失败, 以及 MCP Server 插件被系统强行停止后开关被关闭的问题 (现在自动唤醒并重新连接插件, 暂时无法恢复时显示原因与设置建议)
* `修复` 从未在插件中心切换过 MCP Server 的开关时, 从主页抽屉打开 MCP Server 设置进入的是插件中心的插件设置页而不是插件自身设置页的问题 _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `修复` 系统拦截 AutoJs6 与官方插件的连接 (如 vivo / ColorOS / Flyme 等系统的关联启动与后台限制) 时, MCP 服务开关与插件中心只给出笼统或英文的提示, 以及需要点两次 "激活" 的问题 (现在显示 "连接被系统拦截" 及需要在系统设置中允许的项目, 并可直接打开对应的设置页) _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `修复` 伴生无障碍插件 (如 3-Adapt A11y) 设为跟随 AutoJs6 时, 插件被系统强行停止后其无障碍服务被关闭, 需要手动重新开启的问题 (现在 AutoJs6 会用自身的 Root, "修改安全设置" 或 Shizuku 权限将其重新开启)
* `修复` 3-Stove Agent 在连接完成前断开, 浏览压缩包时提前返回, 中止打包或调用插件的操作恰在连接时被取消后, 宿主与插件的连接一直不释放的问题
* `修复` 3-Stove Agent 插件设置的脚本目录不符合要求时首次连接只提示超时而不说明原因, 以及调用 AI 插件的脚本与 3-Stove Agent 任务在插件连不上时要等满整个请求超时才失败的问题 (现在立即给出原因, ai.agent.status 也说明未能连接的原因) _[`issue #589`](https://github.com/SuperMonster003/AutoJs6/issues/589)_
* `修复` 打包应用时 APK Builder 插件进程被系统暂停后打包对话框一直停住且没有提示, 以及在签名步骤取消后按打包失败处理的问题 (需要 APK Builder Template 插件 1.3.0 或更高版本)
* `修复` 代码编辑器使用 Ace 引擎时, 引擎响应缓慢导致保存或运行的仍是修改前的文本, 以及运行期间更新 Ace Editor 插件后每次打开文件都加载两次引擎并闪现白屏的问题
* `修复` Android 7.x 上代码编辑器使用 JsDroidEditor 引擎时点按文本区不弹出软键盘, 以及保存脚本报 fchmod EPERM 且无法另存为到外部存储的问题
* `修复` 代码编辑器中有大段未保存的修改时, 切到后台或打开日志页等其他页面后应用崩溃的问题
* `修复` 代码编辑器使用 JsDroidEditor 引擎时 "格式化代码" 总是提示失败, 以及格式化会拆开数字分隔符, BigInt 字面量与类私有成员导致语法错误的问题 (现在格式化失败时说明原因, 代码保持原样)
* `修复` 日志页的 "复制" 在日志较多时界面卡顿, 部分设备上什么也没有复制的问题 (现在复制剪贴板能容纳的最近部分并提示条数, 也可改为分享或导出为文件)
* `修复` Android 17 及以上开启服务端模式时开关立即自行关闭, 局域网发现启动失败时服务端模式无法开启, 以及切换网络后显示的地址不更新的问题 (缺少 "本地网络" 权限时现在弹出说明, 无法开启时说明原因) _[`issue #600`](https://github.com/SuperMonster003/AutoJs6/issues/600)_
* `修复` 与 VSCode 或 JetBrains 插件之间传输较大的数据时误判对方失去响应而断开, 通过 VSCode 插件运行时未填写 packageName 等的项目无法运行, 以及运行结束后 runtime 不能被回收的问题 (解压项目失败的原因现在显示在 VSCode 的输出中) _[`issue #597`](https://github.com/SuperMonster003/AutoJs6/issues/597)_
* `修复` 多语言界面部分文案误译与缺少翻译的问题
* `修复` 文档源设为 "在线文档" 时, 打开首页以外的文档页面显示 404 的问题
* `修复` Android 7.0 上在线文档无法加载, 以及脚本访问 github.io 与 autojs6.com 的 HTTPS 地址时证书校验失败的问题
* `修复` project.json 中用 hideLogs, hideSplash 等写的启动选项在打包出的应用中与设置相反, 且每保存一次项目配置值就反转一次的问题; 已被反转的值不会自动改回, 请核对一次, 或改用 logsVisible 等写法 _[`issue #596`](https://github.com/SuperMonster003/AutoJs6/issues/596)_
* `修复` project.json 存在无法自动修复的格式错误时, 用部分键名, 单引号, 转义, 未加引号的值, 注释或多余逗号写的选项被忽略而按默认值处理, 以及 node, bun 或 agent 中的同名键被误当作项目配置读取的问题 (参阅 项目文档 > [键名与读取规则](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e9%94%ae%e5%90%8d%e4%b8%8e%e8%af%bb%e5%8f%96%e8%a7%84%e5%88%99))
* `修复` 在项目配置页保存后, 文件管理器回到项目的上级目录时, 该项目文件夹显示为未知类型的文件 (问号图标, 显示大小, 没有运行与编辑按钮) 的问题
* `修复` 切换界面语言后文件管理器菜单中插件提供的动作仍显示原来语言的名称, 以及插件列表刷新期间点按这些动作不执行的问题
* `修复` 文件管理器中用 "复制到" 把目录复制到它自身或其子目录中时会不断嵌套复制的问题 (现在会提示不能这样复制或移动)
* `修复` 文件管理器与插件中心多选期间, 从底部弹出的提示盖住多选工具栏而无法点按工具栏按钮的问题
* `修复` 文件管理器返回先前的目录, 进入或退出分屏或页面重建后列表滚动位置偏移, 以及收起的分类重新展开的问题
* `修复` 在文件管理器, 代码编辑器等处选择使用 Shizuku 后, 在授权对话框中拒绝时没有任何说明, 以及拒绝且不再询问后再次选择没有任何反应的问题
* `修复` 文件管理器以 Shizuku 或 Root 读取 Android/data 等受限目录失败时, 页面只建议改用 Shizuku 或 Root 而不显示失败原因的问题
* `修复` 一个输入框的光标与选择手柄按主题色着色后, 之后打开的其他输入框 (如脚本界面的输入框) 的光标与选择手柄也变为该颜色的问题 (Android 10 及以上)
* `修复` 打包应用的 project.json 未包含前台服务, 屏幕捕获或开机启动所需的权限时, 开启 "前台服务" 即崩溃, 截图授权同意后才失败, 或开机不运行且没有提示的问题 (现在打包时始终保留这些权限, 缺少时直接说明原因; 已打包的应用需用 APK Builder Template 插件 1.3.0 或更高版本重新打包) _[`issue #594`](https://github.com/SuperMonster003/AutoJs6/issues/594)_
* `修复` 打包应用在 Android 11 及以上看不到其他应用, app.launch / launchApp 对已安装的应用返回 false, 以及 app.launchApp 遇到同名的多个应用时不启动有启动入口的那个的问题 (已打包的应用需用 APK Builder Template 插件 1.3.0 或更高版本重新打包) (参阅 项目文档 > [app.launchApp](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=app-launchapp-appname))
* `修复` 打包应用的无障碍服务未开启时提示选择 AutoJs6 而不是打包应用自己, 不读取 useFeatures 导致无法使用 continuation, 以及开启 "启动需要共享存储访问" 时一弹出存储授权就闪退的问题 (已打包的应用需用 APK Builder Template 插件 1.3.0 或更高版本重新打包) (参阅 项目文档 > [auto.waitFor](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-waitfor))
* `优化` 运行时加载 dex / jar / aar 后首次访问 Java 包与类, 以及首次创建 JavaAdapter 等运行时生成的 Java 类对象的耗时明显降低
* `优化` 屏幕捕获会话在 AutoJs6 进程内共享: 脚本, 子脚本, Node.js 及 Bun 脚本, 网页与 MCP Server 等的截屏共用一次授权, 不再相互打断, images.getScreenCaptureOptions 可得知是否共用及参与者数 (可在设置中关闭) (入口: 设置 > 脚本运行 > 屏幕捕获会话共享)
* `优化` 多个脚本共用屏幕捕获会话时同一时刻只允许一个屏幕录制, 其他脚本开始录制时报错并注明正在录制的一方, 录制期间其他脚本的 captureScreen 返回录制中的画面
* `优化` images.captureScreen 更快: 画面静止时几乎立即返回最新一帧, 多个脚本同时截屏时不再排队, 取不到新画面时 (如屏幕关闭) 更快返回上一张截图; Node.js 及 Bun 脚本的截图同样适用
* `优化` images.captureScreen 自动申请屏幕捕获被拒绝或超时后, 同一次运行中不再反复弹出授权窗口, 而是抛出写明原因的异常 (显式调用 images.requestScreenCapture 可重新申请) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `优化` 项目主脚本不在项目根目录时, 主脚本中以相对路径 require 的模块先在项目根目录下查找, 找不到时再到主脚本所在目录下查找
* `优化` app.launch / launchPackage / launchApp 启动失败或可能被系统拦截时在控制台输出警告, 说明原因与处理办法 (如缺少 "显示在其他应用上层" 权限), 返回值不变 (参阅 项目文档 > [启动失败或界面未打开](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=%e5%90%af%e5%8a%a8%e5%a4%b1%e8%b4%a5%e6%88%96%e7%95%8c%e9%9d%a2%e6%9c%aa%e6%89%93%e5%bc%80-launch-failures))
* `优化` http 模块的 client.proxy 可写作 "host:port", "socks5://host:port", "direct" 等字符串, 请求选项增加仅对当前请求生效的 proxy, 取值有误时报错列出可用写法 (参阅 项目文档 > [HttpRequestBuilderOptions](https://supermonster003.github.io/AutoJs6-Documentation/#/httpRequestBuilderOptionsType?id=p-proxy))
* `优化` gallery.convert 的 targetBytes 与 quality 选项可用于 PNG 输出, 得到有损压缩的 PNG (需要 3-Maple Image 3.5.0 及以上版本)
* `优化` 插件下载更可靠: 无法连接 raw.githubusercontent.com 时改从 jsDelivr 镜像获取插件列表, 下载中断时自动重试并断点续传, 仍失败时显示失败详情, 可复制下载链接或改用浏览器, 系统下载管理器下载
* `优化` 插件中心安装与更新改为后台下载, 进度显示在列表项中, 可同时下载多个插件, 离开插件中心不中断; 安装前核对安装包的大小, 包名, 版本与签名, 安装包经校验后保留, 取消或失败后再次安装无需重新下载
* `优化` 插件中心列表项更紧凑: 右侧固定显示主操作 (安装按钮或启用开关) 与 "更多" 两个按钮, 插件标题以颜色表示新安装, 启用失败与已停用等状态, 点按列表项其他位置即可查看详情
* `优化` 插件中心中本机已安装但未被插件索引收录的旧 SDK 插件 (如 Auto.js Pro 时期的插件), 描述位置显示 "[ 旧 SDK 插件 ]", 不再显示 "[ 未知描述 ]"
* `优化` 插件中心的插件设置页调整: 没有启动器入口的插件不能开启 "显示启动器图标", "隐藏插件" 改为 "显示插件" 开关, 分组顺序调整, 3-Adapt A11y 的 "高级保护" 仅在 Android 17 及以上显示
* `优化` 插件使用说明页面可分别复制内容, Markdown 或所选代码块, 发行历史页面以插件名称为副标题, 离线时显示插件自带的发行历史
* `优化` TypeScript Engine 插件拒绝编译时 (如系统 WebView 版本过低), 控制台首行与 toast 显示插件给出的原因, 不再一律提示 TypeScript 编译插件不可用
* `优化` 插件安装向导的插件描述开关默认开启并记住选择, 任意预置配置下均可勾选其他插件, 手动调整后显示 "自定义"
* `优化` 插件中心菜单与插件安装向导增加 "从 6.7 升级到 6.8" 选项, 用于打开项目文档中的升级说明 (改由插件提供的功能与对应插件, 常见报错的含义, 插件安装失败的处理办法等)
* `优化` 代码生成模型与编辑器字体下载中断时自动重试并断点续传, 一个下载地址失败时改用下一个
* `优化` 对话框中没有专门指定颜色的按钮, 复选框, 单选按钮, 输入框与链接跟随主题色 (此前固定为蓝色), 并按对话框背景自动调整以保证看得清 (脚本用 dialogs 模块创建的对话框不变)
* `优化` 设置页面增加 "开发者" 分类, 显示原先隐藏的 "开发者选项" 入口; 开发者选项重新分类, "AI 服务设置" 与 "邮件设置" 改在 3-Stone AI 与 3-Stamp Mail 插件自身的界面中设置, "GitHub Token" 移至 插件中心设置 > 在线插件来源
* `优化` "关于" 页面的 "问题反馈" 按钮改为 "GitHub 项目" (打开项目主页); "关于应用与开发者" 设置的长按说明去掉 "加入群组" 按钮, 该说明与 "文档源" 设置的长按说明注明 AutoJs6 已停止维护
* `优化` "关于" 页面的 "许可信息" 列表补全 AutoJs6 实际使用的开源库及其许可 (原有 21 项, 新增 43 项)
* `优化` 无障碍受限设置可通过 Shizuku 或 Root 自动解除, 无障碍服务管理器只在确认受限时高亮显示, 无法解除时给出手动处理方法
* `优化` auto(mode) (如 auto("fast")) 与 auto() 一样确保无障碍服务已启用, 未启用且无法自动启用时打开无障碍设置并停止脚本 (参阅 项目文档 > [auto](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-mode))
* `优化` 日志页的日志在应用重启或被系统结束后仍可查看, 页面重建后保留滚动位置与文字大小, 长按日志条目可多选并复制或分享
* `优化` 日志中 "runtime 未被回收" 警告注明内存诊断页的位置, 点按即可打开
* `优化` 客户端模式与服务端模式识别 AutoJs6 JetBrains 插件 (用于 IntelliJ IDEA, WebStorm 等), 提示与管理器显示 IDE 名称与版本, 并向 IDE 报告脚本的开始与结束, 可用 IDE 的停止按钮停止脚本
* `优化` 打包应用的项目或输出位置在共享存储中而 AutoJs6 未获得 "所有文件访问权限" 时, 弹出说明对话框并可直接授权
* `优化` "打包应用" 页面的签名方案只选 "V1" 时, 打包失败对话框说明原因 (只有 V1 签名的应用在 Android 11 及以上无法安装) 并提示改选含 V2 的方案
* `优化` 打包应用不再声明 AutoJs6 自身的页面与入口 (主页, 设置, 编辑器, 插件中心, 桌面小组件, Tasker 插件等), app.startActivity 等只能打开打包应用自己的设置页与日志页, 布局分析不再提供 "生成代码"
* `优化` 打包应用不再自带 DEX 编译器, 项目内的 jar 与 aar 在打包时预先转换为 DEX; 运行时才得到的 jar 需在 "打包应用" 页面勾选 "运行时 DEX 编译" 选项
* `优化` 打包应用不再包含只供 AutoJs6 使用的界面, 伴生包, 文件管理器, 插件中心, 打包与编译代码及相关的库, 也不再包含 Python, Lua, QuickJS, AutoJs4, Java 与 Kotlin Runtime 插件的客户端代码, 连同不再自带 DEX 编译器合计约小 17 MB; 脚本用到这些功能或库时, 报错说明它们只在 AutoJs6 中可用 (参阅 项目文档 > [打包应用中没有的 AutoJs6 页面与类](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb)) (参阅 项目文档 > [打包应用不包含的库](https://supermonster003.github.io/AutoJs6-Documentation/#/scriptingJava?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%8d%e5%8c%85%e5%90%ab%e7%9a%84%e5%ba%93))
* `优化` 打包应用中 camera, gallery, terminal, yolo, installer, plugins.tools, 以及 alarms, video, audio, files.batchRename 与 ai.agent 需要插件的部分不可用: 状态查询返回不可用, 其余调用抛出代码为 PACKAGED_APP_UNAVAILABLE 的错误 (alarms.system, video.record 与 audio.record 照常可用) (参阅 项目文档 > [打包应用中没有的 AutoJs6 页面与类](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb))
* `优化` 项目配置页去掉不起作用的 "稳定模式" 复选框, 示例代码中 "布局" 下 3 个项目的 project.json 改用规范键名 (by [X-SCI-TECH](https://github.com/X-SCI-TECH)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_ _[`pr #599`](https://github.com/SuperMonster003/AutoJs6/pull/599)_
* `优化` 项目配置页增加更多可直接编辑的项 (项目类型, 运行配置, 启动页标语及默认折叠的 "打包选项"), 菜单增加 "编辑 project.json", 从编辑器返回时页面重新读取文件
* `优化` 项目配置页与打包页保存 project.json 时保留页面没有涉及的键及其原有位置, abis 中写 arm64 时识别为 arm64-v8a
* `优化` 默认脚本工作目录在已获得存储权限时自动创建, 不再显示 "目录不存在"; 未获得权限时文件管理器说明所需权限并提供 "授予权限" 按钮
* `优化` 文件管理器的 "目录访问权限" 对话框改为带图标的选项列表, 每项附用途说明与状态, 不可用的选项灰显并说明原因
* `优化` 文件管理器的路径菜单重新排布: 按钮分两排并精简文字, Android/data 等收入默认收起的 "更多", 打开对话框或设置页时菜单保持打开, 在宽屏设备上显示在路径栏末端
* `优化` 文件管理器顶部路径栏长按任意一段即可复制从根目录到该段的完整路径
* `优化` 文件管理器的 "编辑备份" 更名为 "特权编辑备份" 并说明用途 (用 Shizuku / Root 编辑前自动保存的副本), 未获得授权时该项灰显并注明原因
* `优化` 文件管理器的行内按钮调整: 点按安装包, 图片与音视频文件时显示信息, 查看与播放改用行内按钮, 图片行增加 "编辑", 项目文件夹行增加 "运行" 与 "编辑", 文件行不再显示插件图标
* `优化` 文件管理器中插件提供的动作或压缩包操作失败时, 提示改用界面语言并说明原因与处理办法, 不再显示英文的内部错误信息; 压缩包中的文件夹无法读取时可直接重新打开压缩包
* `优化` 部分依赖或本地库版本调整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v681)_

##### 更多发行历史可参阅

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-zh-Hans.md)

******

### <a id="project-compilation-and-build"></a>项目编译构建

******

在 Android Studio 中打开本仓库，并按 version.properties 配置 Android SDK/NDK；GitHub Actions 使用 JDK 21。

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

本地 Release 签名可通过仓库根目录的 sign.properties 配置（该文件已被 Git 忽略）；缺少该文件时本地 Release 构建不会签名。请勿提交签名密钥或密码。

Android CI 会运行应用与模块测试、构建检查及 API 35 模拟器 URI/Intent 测试。发布前请确认 [GitHub Actions](https://github.com/JimsZack/systemhelper/actions) 全部通过。

******

### 贡献参与

******

贡献列表仅统计本仓库。请在 [GitHub Contributors](https://github.com/JimsZack/systemhelper/graphs/contributors) 或 [Pull Requests](https://github.com/JimsZack/systemhelper/pulls) 查看。