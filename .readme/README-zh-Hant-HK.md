<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>SystemHelper</h1>
  <p>
    面向 Android 的系統輔助與自動化應用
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

### 語言 (Languages)

******

當前自述文件 `README.md` 支持以下語言:

 - [简体中文 [zh-Hans]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hans.md)
 - 繁體中文 (香港) [zh-Hant-HK] # 當前
 - [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-TW.md)
 - [English [en]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-en.md)
 - [Français [fr]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-fr.md)
 - [Español [es]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-es.md)
 - [日本語 [ja]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ja.md)
 - [한국어 [ko]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ko.md)
 - [Русский [ru]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ru.md)
 - [العربية [ar]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ar.md)

******

### 簡介

******

SystemHelper 是一個獨立維護的 Android 系統輔助與自動化應用。

本倉庫是基於 AutoJs6 衍生並獨立維護的下游項目, 並非 AutoJs6 官方項目或發行版。我們保留適用的上游許可證、版權及來源聲明, 並逐步拆分應用身份、模塊邊界與經本地審核的插件實現。

* [上游項目歷史與來源說明](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [歸檔的協議規範](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

******

### 功能

******

* 可用作 JavaScript IDE (代碼補全/變量重命名/代碼格式化)
* 支持基於 [無障礙服務](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService) 的自動化操作
* 支持浮動按鈕快捷操作 (腳本錄製及運行/查看包名及活動/佈局分析)
* 支持選擇器 API 並提供控件遍歷/獲取信息/控件操作 (類似 [UiAutomator](https://developer.android.com/training/testing/ui-automator))
* 支持佈局界面分析 (類似 Android Studio 的 LayoutInspector)
* 支持錄製功能及錄製回放
* 支持屏幕截圖/保存截圖/圖片找色/圖片匹配
* 支持 [E4X](https://zh.wikipedia.org/wiki/E4X) (ECMAScript for XML) 編寫界面
* 支持將腳本文件或項目打包為 APK 文件
* 支持利用 Root 權限擴展功能 (屏幕點擊/滑動/錄製/Shell)
* 支持作為 Tasker 插件使用
* 支援連接 VSCode 進行桌面開發（需要獨立維護的上游 [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension)）

外掛程式中心讀取官方索引與已安裝 manifest 中的原生頁面對齊資訊，並在 16 KB 裝置安裝或啟用不相容版本前提示。[Android 16 KB 頁面大小指南](https://developer.android.com/guide/practices/page-sizes)

外掛程式中心列表是指向獨立分發套件的目錄中繼資料，並非內置實作。索引項目或 APK 雜湊不代表原始碼已驗證；請參閱[外掛程式來源清單與審查說明](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md#plugin-center-sources)。

******

### 環境

******

- Android 操作系統
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://zh.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] 及以上

SystemHelper 的 [發行頁](https://github.com/JimsZack/systemhelper/releases) 目前提供 3 個 APK: arm64-v8a、armeabi-v7a 與 universal, 按內置原生庫適用的 CPU 架構區分:

- `arm64-v8a`: 64 位 ARM 設備, 即近年的絕大多數手機與平板
- `armeabi-v7a`: 32 位 ARM 設備, 多為較舊的手機, 或只運行 32 位應用的系統
- `universal`: 包含以上全部 ABI, 可安裝在任何設備上, 體積只略大於單一 ABI 版本 (以 6.8.0 為例約多 1.2 MB)

不確定下載哪個時, 選擇文件名含 `universal` 的 APK; 各 APK 簽名與版本號相同, 之後可以互相覆蓋安裝.

******

### 指南

******

目前手冊仍連結至上游 AutoJs6 文件，僅供兼容參考；SystemHelper 自己的應用文件會逐步建立。

* [應用文檔](https://supermonster003.github.io/AutoJs6-Documentation)
* [疑難解答](https://supermonster003.github.io/AutoJs6-Documentation/#/qa)
* [項目編譯構建](#project-compilation-and-build)

******

### 發行歷史

******

# v6.9.1

###### 2026/12/10 - SystemHelper 6.9.1

* `新增` Plugin Center 設定新增 File Inspector 內置來源開關. 預設關閉; 啟用後使用隨 SystemHelper 提供的內置實作, 關閉時保留獨立插件回退路徑.
* `優化` File Inspector 只以唯讀方式存取用戶選取的內容 URI, 並使用有界串流讀取; 其源碼以 MPL-2.0 授權整合, 上游來源與通知保留於 NOTICE.
* `優化` 部分依賴或本地庫版本調整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v691)_

# v6.9.0

###### 2026/12/10 - SystemHelper 6.9.0

* `提示` SystemHelper 6.9.0 延續 AutoJs6 6.8.1 源碼, 並使用獨立的應用身份.
* `新增` Plugin Center 設定新增 APK Builder Template 的內置源碼開關. 預設關閉; 啟用後使用 SystemHelper 隨包提供的實作, 關閉時繼續使用獨立插件.
* `修復` 宿主發行 APK 現在會同時打包內置模板和預設簽署金鑰庫, CI 亦會檢查這兩項資源.
* `優化` APK Builder 實作由宿主和獨立插件專案共用; 插件來源清單記錄索引來源和逐項審核狀態.
* `優化` 部分依賴或本地庫版本調整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v690)_

# v6.8.1

###### 2026/12/05 - 最終版本, 項目已停止維護

* `提示` AutoJs6 已於 2026 年 12 月 2 日宣佈永久停止維護, 6.8.1 是最後一個版本; 源代碼, 文檔與歷史討論保留在 GitHub, 各倉庫於 2026 年 12 月歸檔為唯讀
* `提示` 域名 autojs6.com 在 2027 年 3 月 23 日到期後不再屬於本項目, 舊版本中的在線文檔與短鏈接屆時失效, 請以 GitHub 上的地址為準, 文檔的新地址是 https://supermonster003.github.io/AutoJs6-Documentation/
* `提示` Pinyin4j 插件 1.4.0 與 Java Libraries 插件 1.0.0 需要 AutoJs6 6.8.1, 升級後腳本可再次直接使用其中的 Java 類 (如 net.sourceforge.pinyin4j.PinyinHelper, org.apache.commons.lang3.StringUtils), 寫法與 6.8.0 之前相同, 打包應用也可帶入這些類
* `提示` 打包應用不再包含只供 AutoJs6 使用的功能, camera, gallery, terminal 等需要插件的模塊在打包應用中不可用, 調用時報 PACKAGED_APP_UNAVAILABLE
* `新增` "需要插件" 對話框, 用於在腳本因缺少插件而失敗時列出缺少的插件, 點 "安裝" 即開啟插件安裝精靈並選中這些插件 (後台運行時改為發送通知, 並在日誌中給出安裝連結)
* `新增` 插件中心與主頁插件標籤頁的插件列表支持按分類篩選, 列表上方的標籤行列出各分類及插件數, 可與搜尋, 篩選及排序同時使用 (AutoJs4 Runtime 改列入 "指令碼執行環境", Bundled Libraries 與 Java Libraries 改列入新增的 "指令碼庫")
* `新增` 插件中心, 主頁插件標籤頁與插件安裝精靈的插件列表支持多欄顯示, 插件中心與插件標籤頁還支持分割窗格, 每個窗格有各自的分類, 篩選, 排序與搜索 (預設按列表寬度自動分欄, 也可分別為豎屏與橫屏設置; 欄較窄時按鈕收進 "更多" 菜單, 狀態改由名稱顏色與圖標表示) (入口: 插件中心菜單 > 多欄顯示)
* `新增` 插件中心支持一次更新全部可更新的插件: 列表上方顯示可更新的插件數與合計大小, 點 "全部更新" 打開清單, 確認後依次下載並安裝所勾選的插件 (可中途停止, 已下載的安裝包保留; 已關閉的插件更新後仍保持關閉)
* `新增` 插件中心與主頁插件標籤頁的插件列表支持長按多選, 可對所選插件批量啟用, 禁用, 更新, 安裝, 卸載與隱藏, 以及顯示或隱藏啟動器圖示 (每項操作只作用於適用的插件, 完成後提示處理與跳過的個數)
* `新增` 插件中心全局設置頁面增加 "預下載更新包" 開關與 "安裝包緩存" 選項, 前者在不計流量的網絡上隨每天的更新檢查預先下載插件新版本, 後者用於查看並清理下載的安裝包 (預下載需要開啟 "自動檢查插件更新") (入口: 插件中心菜單 > 全局設置)
* `新增` 插件中心的插件設定頁增加 "開啟插件設定頁", "發行歷史" 與 "關於插件與開發者", 分別用於開啟插件本身的設定頁 (如 MCP Server 的連接埠與權杖), 查看各版本的更新內容, 以及查看開發者信息並開啟項目頁; 第三方插件可在清單中聲明自己的設定頁 (參閲 項目文檔 > [插件設定頁入口](https://supermonster003.github.io/AutoJs6-Documentation/#/plugins?id=%e6%8f%92%e4%bb%b6%e8%ae%be%e7%bd%ae%e9%a1%b5%e5%85%a5%e5%8f%a3))
* `新增` 插件詳情對話框菜單增加 "選擇 ABI 下載安裝", 用於手動選擇要下載的插件 ABI 版本 (不適用的項目變灰並說明原因), 所選 ABI 按插件記住, 之後的更新沿用, 也可改回 "自動" (入口: 插件中心 > 插件詳情 > 菜單 > 選擇 ABI 下載安裝)
* `新增` 腳本可再次直接使用由官方插件匯出的 Java 類, 寫法與 6.8.0 之前相同 (目前為 Pinyin4j 插件 1.4.0 或以上版本中的 Pinyin4j, Java Libraries 插件 1.0.0 或以上版本中的 Apache Commons Lang3, Commons IO 與 Jackson); 插件未安裝或未啟用, 或用到 6.8.0 起不再內置的 Java 程式庫時, 錯誤訊息之後給出安裝指引或替代模組
* `新增` 打包應用支持帶入腳本用到的官方插件 Java 套件 (目前為 Pinyin4j 與 Java Libraries 插件), 運行打包應用的設備無需再安裝這些插件 (打包設備須已安裝並啟用對應插件; 未能帶入時打包成功對話框說明原因)
* `新增` alarms 模塊, 用於新建, 修改, 刪除及查詢鬧鐘, 控制正在響鈴的鬧鐘, 使用計時器與秒錶, 並可為鬧鐘綁定腳本或在腳本中監聽鬧鐘事件 (需要 3-Chime Alarm 插件, 計時器與秒錶需要 1.1.0 或以上版本)
* `新增` alarms 模塊支持節假日與關閉挑戰: alarms.holidays 用於查詢節假日與補班日, 鬧鐘可在節假日跳過或只在工作日響; 新建鬧鐘時可要求先答對算術題, 搖晃手機或輸入文字才能關閉 (節假日需要 3-Chime Alarm 1.2.0, 關閉挑戰需要 1.3.0 或以上版本)
* `新增` alarms.system, 用於經系統時鐘應用設置鬧鐘與計時器, 打開鬧鐘或計時器列表, 關閉或貪睡正在響鈴的鬧鐘, 以及查詢系統中的下一個鬧鐘 (不需要插件, 實際效果取決於系統時鐘應用)
* `新增` camera 模塊, 用於列出鏡頭, 在界面或懸浮窗中預覽, 逐幀分析 (幀可直接交給 ocr, barcode 等模塊識別), 拍照, 以及控制閃光燈, 變焦, 曝光與對焦 (需要 3-Prism Camera 插件) (參閲 示例代碼 > 3-Prism Camera)
* `新增` video 與 audio 模塊 (也可寫作 $video / $audio), 用於視頻與音頻的剪輯, 拼接, 變速, 轉碼, 截取幀, 生成 GIF, 字幕與混音等加工, Node.js 及 Bun 腳本也可使用 (需要 3-Slate Studio 插件; Bun 腳本需在 Bun Runtime 插件設置中開啟 "Bun 影片與音訊") (參閲 示例代碼 > 3-Slate Studio)
* `新增` video.record 與 audio.record, 用於錄製屏幕 (可同時錄入麥克風或設備播放的聲音) 及錄音, 停止後才把文件保存到目標位置, 取消或出錯時不留下文件, Node.js 及 Bun 腳本的 recorder 模塊同樣如此 (不需要插件; 錄製屏幕前需調用 images.requestScreenCapture)
* `新增` xlsx 模塊 (也可寫作 $xlsx), 用於讀寫, 轉換, 合併, 拆分及加密 xlsx/xlsm/xls/csv/tsv/ods 表格文件, 按儲存格編輯工作表, 按模板填入數據生成報表, 添加圖表, 把表格渲染為圖片及在查看器中顯示表格 (需要 3-Tally Sheet 插件, 模板, 圖表, 圖片與 ods 需要 1.1.0 或以上版本) (參閲 示例代碼 > 3-Tally Sheet)
* `新增` pdf 模塊 (也可寫作 $pdf), 用於讀取 PDF 的信息, 文字與目錄, 把頁面渲染為圖片, 合併, 拆分與重排頁面, 由圖片, 文字或 HTML 生成 PDF, 加密, 填寫表單, 加水印與頁碼, 壓縮, 修改文檔屬性, 以及把掃描件識別為可搜索的 PDF (需要 3-Paper PDF 插件, 表單, 水印, 壓縮與可搜索 PDF 需要 1.1.0 或以上版本, 可搜索 PDF 還需要任一 OCR 插件) (參閲 示例代碼 > 3-Paper PDF)
* `新增` 打包應用支持 xlsx 與 pdf 模塊, 運行時需要 3-Tally Sheet 或 3-Paper PDF 插件 (打包時自動加入所需權限; Node.js 項目需聲明 files 能力, Bun 項目需在 hostCapabilities 中聲明 xlsx.control 或 pdf.control)
* `新增` "打包應用" 頁面新增 "保留語言" 與 "系統服務" 選項, 可只保留部分界面語言以減小體積, 也可不聲明無障礙服務或通知監聽服務, 打包應用就不會出現在系統的對應列表中 (需要 APK Builder Template 插件 1.3.0 或更高版本)
* `新增` 項目配置頁的菜單增加 "改用規範鍵名", 把 project.json 中的別名鍵 (如 package, version_code, splashText) 一次改為規範鍵名, 各項設置不變 (參閲 項目文檔 > [改用規範鍵名](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e6%94%b9%e7%94%a8%e8%a7%84%e8%8c%83%e9%94%ae%e5%90%8d)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_
* `新增` 官方插件可把生成的代碼在 AutoJs6 編輯器中打開為未保存的新腳本, 由用戶確認後保存
* `新增` "管理 AutoJs6 設定" 頁面的導出, 導入與週期備份支持官方插件的設置, 含密鑰或令牌的插件默認不勾選並加密保存, settings.categories 與 settings.export 也可列出與導出插件設置 (需要插件支持, 首批為 3-Macaw Speech 1.5.0, MCP Server 1.3.0 及 3-Stove Agent 1.4.0 或更高版本) (參閲 項目文檔 > [設置](https://supermonster003.github.io/AutoJs6-Documentation/#/settings))
* `新增` 伴生包 (.aj6pack 檔案), 用於把官方插件, 設置, 權限配置與工作目錄中的腳本打包成一個檔案, 在新裝 AutoJs6 的裝置上一次完成插件安裝, 設置匯入, 權限申請與檔案寫入 (憑據加密保存, 應用前先校驗並確認) (入口: 設定 > 管理 AutoJs6 設定 > 匯出伴生包 / 應用伴生包) (參閲 項目文檔 > [伴生包](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack))
* `新增` 伴生包支持從電腦經 adb 部署到一部或多部裝置: 配合電腦端命令行 autojs6-companion (npm 包), 一條命令完成 AutoJs6 與插件的安裝, 權限授予, 設置匯入與檔案寫入, 裝置上通常不需要點按 (需要開啟 USB 偵錯) (參閲 項目文檔 > [伴生包](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack?id=从电脑部署))
* `新增` 開發者選項頁面增加 "清理插件中心緩存" 選項, 用於清理在線索引, 已安裝插件信息, 下載的安裝包與圖標緩存 (入口: 設置 > 開發者 > 開發者選項 > 緩存與重置)
* `新增` 設置頁面增加 "屏幕捕獲範圍" 選項, 用於在 Android 14 及以上版本的屏幕捕獲授權窗口中選擇單個應用或整個屏幕 (默認為整個屏幕; 只捕獲單個應用時截圖座標可能與屏幕座標不同) (入口: 設置 > 腳本運行) _[`issue #591`](https://github.com/SuperMonster003/AutoJs6/issues/591)_
* `新增` "屏幕捕獲器前台服務" 的通知寫明當前的捕獲者 (腳本文件名, 網頁標題, MCP 客戶端名稱或插件名稱), 並增加 "停止" 按鈕, 用於結束全部屏幕捕獲會話 (適用於 HyperOS 等沒有停止屏幕捕獲入口的系統) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `新增` 設置頁面增加 "無響應時自動重啓" 選項, 用於在 AutoJs6 主線程持續無響應 (如腳本在 UI 線程中死循環) 達到所選時長後自動重啓, 開發者選項增加 "無響應報告" 用於查看寫入的報告 (默認 60 秒; 10 分鐘內最多自動重啓 2 次) (入口: 設置 > 腳本運行)
* `新增` 可經 3-Probe Debugger 插件用 VS Code 等支持調試適配器協議 (DAP) 的調試器調試 AutoJs6 腳本 (含 TypeScript) 與 Node.js 腳本, 支持斷點, 日誌點, 數據斷點, 單步, 調用棧與變量查看, 腳本可用 debugging 模塊得知自身是否正被調試 (數據斷點需要插件 1.1.0 及以上版本; 用 VS Code 調試需要 VSCode 插件 1.3.0 及以上版本; 調試 Node.js 腳本還需要 Node.js Runtime 插件 2.2.0 及以上版本) (參閲 示例代碼 > 3-Probe Debugger) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
* `新增` 主頁抽屜增加 "調試服務" 開關, 用於開啓 3-Probe Debugger 插件的調試服務供調試器連線, 文件管理器與編輯器增加 "調試運行", 讓腳本先等待調試器連線再運行 (需要 3-Probe Debugger 插件)
* `新增` 代碼編輯器調試時在底部顯示調試面板, 分為 "變量", "監視", "調用棧", "斷點" 四頁, 支持條件斷點, 日誌點與數據斷點 (值改變時暫停), 斷點與監視表達式隨文件保存, 子線程與定時器回調中的斷點也能停下 (使用 Ace 引擎時長按行號設置斷點需要 Ace Editor 插件 2.51.0 或更高版本)
* `新增` speech 模塊支援預先載入並保留語音引擎 (speech.prepare 與 keepLoaded 選項), 背景喚醒工作階段, 讀寫常駐喚醒 (speech.resident) 並可把常駐喚醒詞設為執行腳本, 識別結果還可帶每個字詞的時間戳, 用於製作字幕 (需要 3-Macaw Speech 1.6.0 或以上版本, 時間戳需要 1.7.0 或以上版本) (參閲 項目文檔 > [語音](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `新增` speech.wake 方法支援 autoYield 選項參數, 用於在其他應用 (如錄音機, 輸入法的語音輸入) 錄音時自動讓出麥克風, 對方停止錄音後恢復; 喚醒工作階段的 pause/resume 方法及 speech.resident 對象的 pause/resume 方法與 paused 屬性, 用於暫停喚醒詞偵測並釋放麥克風; speech.resident.set 方法支援 autoYield, 用於設定常駐喚醒在其他應用錄音時是否讓出麥克風; 其他應用正在錄音令插件無法開啟麥克風或收到靜音時, 錯誤碼為 MICROPHONE_BUSY (需要 3-Macaw Speech 1.7.0 或以上版本) (參閲 項目文檔 > [語音](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `新增` 文件管理器增加收藏夾與最近瀏覽, 用於固定常用的目錄與文件及列出最近開啟的文件與目錄, 項目可拖動排序, 置頂與移除, 可設置點按項目時直接開啟還是跳至文件位置 (最近瀏覽的目錄需開啟 "記錄資料夾") (入口: 路徑菜單 > 收藏夾 / 最近瀏覽, 設置 > 文件管理器)
* `新增` 文件管理器的文件列表支持多欄顯示, 主介面文件頁還支持分割窗格, 每個窗格有各自的目錄與前進後退記錄, 可在窗格之間直接複製與移動文件 (預設按列表寬度自動分欄, 也可分別為豎屏與橫屏設置欄數與窗格數) (入口: 路徑菜單 > 多欄顯示, 設置 > 文件管理器 > 多欄顯示)
* `新增` 文件管理器主介面文件頁, 插件中心與主頁插件標籤頁的列表支持雙指縮放: 捏合增加一欄, 張開減少一欄 (分割窗格時增減窗格數), 縮放時底部的浮動條可切換顯示模式並調整數字
* `新增` 文件管理器 "自定義菜單項目" 頁面, 用於調整文件菜單與目錄菜單中各項目的順序, 顯示與分組 (長按拖動排序, 可一鍵恢復默認) (入口: 文件 / 目錄菜單 > 更多 > 自定義菜單項目, 設置 > 文件管理器 > 自定義菜單項目)
* `新增` 文件菜單與目錄菜單為每個插件增加一級菜單, 插件的動作收在其中 (如 "AutoJs4" 菜單, 僅在已安裝 AutoJs4 Runtime 插件時顯示); "版本歷史", "發送" 與 "用其他應用打開" 移入 "更多", 移除 "安裝 AutoJs4 Runtime" 菜單項目 (可在插件中心安裝)
* `新增` 文件管理器支持通過 3-Tally Sheet 插件打開 xlsx/xlsm/xls/csv/tsv/ods 表格文件, 並可對 ods 文件使用表格工具 (未安裝插件時提示前往插件中心安裝; ods 需要 3-Tally Sheet 插件 1.1.0 或更高版本)
* `新增` 文件管理器支持通過 3-Paper PDF 插件打開 PDF 文件, 並可在 PDF 文件的菜單中 "生成可搜索 PDF", 對掃描版 PDF 識別文字後在同一目錄生成可搜索的副本 (未安裝插件時提示前往插件中心安裝; 生成可搜索 PDF 需要 3-Paper PDF 插件 1.1.0 或更高版本以及任一 OCR 插件)
* `修復` 部分對話框中的輸入框顯示錯誤提示時, 底線仍為主題色, 與已變為錯誤色的標籤不一致的問題
* `修復` 應用圖標的快捷菜單中 "插件" 被 "捷徑備份" 佔位的問題, 恢復插件中心入口並統一圖標與文字風格
* `修復` 淺色主題下工具欄菜單中不可用的選項與可用選項顏色相同, 難以分辨的問題
* `修復` 夜間模式設為 "跟隨系統" 時, 在 AutoJs6 未運行期間切換系統深淺主題後再打開, 插件中心等界面的部分圖標與顏色仍按切換前的主題顯示的問題
* `修復` 設置頁等頁面的分類標題在從右到左書寫的佈局中顯示從左到右書寫的文字時靠左顯示, 與設置項的對齊方向相反的問題
* `修復` 使用不帶 file:// 前綴的本機路徑經 Intent 啟動腳本時提示 "無法處理文件", 以及 app.startActivity / app.intent 的選項為運行時拼接的字符串時被忽略, 導致目標應用無法跳轉到指定頁面的問題 _[`issue #587`](https://github.com/SuperMonster003/AutoJs6/issues/587)_
* `修復` events 模塊的按鍵, 觸摸, 通知等事件監聽器在 UI 線程執行, 導致其中調用 click 時應用無響應, 調用 findOne 等方法時報錯的問題 _[`issue #590`](https://github.com/SuperMonster003/AutoJs6/issues/590)_
* `修復` 作為 Java 接口傳入的 JS 函數 (如 view.setOnClickListener 的監聽器) 在 UI 線程上拋出異常時 AutoJs6 崩潰, 無障礙服務也隨之關閉的問題 (現在只結束出錯的腳本)
* `修復` currentPackage / currentActivity / currentComponent 在返回桌面或從最近任務返回應用後一段時間內仍返回之前的應用, 以及 Shizuku 用戶服務意外結束後拋出異常使腳本中斷的問題 (參閲 項目文檔 > [前台應用的判定](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=%e5%89%8d%e5%8f%b0%e5%ba%94%e7%94%a8%e7%9a%84%e5%88%a4%e5%ae%9a-foreground-app)) _[`issue #585`](https://github.com/SuperMonster003/AutoJs6/issues/585)_
* `修復` 監聽器執行較慢時 (如 shell.spawn 進程持續輸出時的 output 事件監聽器), setTimeout / setInterval 定時器一直不執行的問題
* `修復` 多個腳本或引擎同時截屏時相互打斷, 截圖失敗並反覆彈出授權窗口, 其他投屏或錄屏啓動後 captureScreen 長時間等待後返回舊畫面, 以及異步截屏偶發崩潰的問題 _[`issue #551`](https://github.com/SuperMonster003/AutoJs6/issues/551)_
* `修復` Shizuku 已運行並已授權時 shizuku.state 的 hasService 可能一直為 false, 以及 Shizuku 尚未連接時執行 shizuku 命令誤報 "缺少 Shizuku 訪問權限" 的問題 (現在先等待連接, 仍未連接時提示 "Shizuku 未運行或尚未連接")
* `修復` 透過 adb 命令授予 "查看使用情況權限" 後, 主頁抽屜與權限申請精靈仍顯示未授予, auto.setFlags 啟用 useUsageStats 時仍報缺少該權限的問題
* `修復` http 模塊在系統代理開啟, 關閉或更換後仍沿用原來的連接方式, 以及 client.proxy 設為 null 後不跟隨系統代理的問題
* `修復` Rhino 引擎在 async 函數中讀取 Error 對象的調用棧 (如 new Error().stack) 時可能拋出異常的問題
* `修復` Node.js 項目運行期間在編輯器中保存的源文件, 運行結束後被還原為運行開始時內容的問題
* `修復` 插件中心從插件圖標開始滑動列表或切換主頁標籤頁時誤觸發長按, 主頁浮動按鈕菜單在收起過程中再次展開時選項無法點按, 剛打開主頁即切換到插件標籤頁可能導致崩潰, 以及浮動按鈕菜單中 "插件中心" 圖標偏小, 頁面重建後在其他標籤頁長按浮動按鈕仍打開插件中心的問題
* `修復` 插件列表載入完成後, 插件中心與主頁插件標籤頁的空狀態提示有時仍壓在已顯示的插件列表上的問題
* `修復` 主頁顯示歡迎提示期間界面持續重繪, 增加耗電的問題
* `修復` 插件中心新安裝或剛開啟開關的插件在 AutoJs6 隨即被結束後啟用狀態未被保存, 以及插件簽名暫時無法讀取時 (如覆蓋安裝期間) 已啟用的插件被永久關閉的問題
* `修復` 插件中心一時無法連接插件後, 腳本調用該插件持續報 "未在插件中心啓用" 或誤報 "缺少插件" 的問題 (現在先重新連接插件, 仍無法連接時列表中該插件顯示 "已暫時關閉" 及原因, 與手動關閉區分)
* `修復` 插件中心提示需要更高版本 AutoJs6 才能使用的插件更新, 更新後插件無法啟用的問題 (現在 AutoJs6 版本滿足要求之前不提示這類更新, 安裝前先說明所需版本)
* `修復` 在支援 ARM 轉譯的 x86_64 模擬器 (如 MuMu 模擬器) 上, OpenCV, ImageQuant 與 3-Block Compose 等插件按裝置而不是 AutoJs6 進程的 ABI 選擇原生庫而無法載入的問題 (普通手機不受影響)
* `修復` 插件安裝精靈在某個插件即將裝完時點 "停止安裝", 該插件實際已安裝卻在結果中記為已取消的問題
* `修復` 裝置上另有應用程式登記為 APK 安裝器 (如 MT 管理器) 時, 安裝插件或 APK 前都先彈出應用程式選擇的問題 (現在直接交給系統內建的安裝器)
* `修復` 插件更新詳情未按應用程式語言顯示, 發行歷史內容為空或遺漏版本的問題
* `修復` MCP 伺服器開關在啟動完成前關閉後再次開啟均失敗, 以及 MCP Server 插件被系統強行停止後開關被關閉的問題 (現在自動喚醒並重新連接插件, 暫時無法恢復時顯示原因與設定建議)
* `修復` 從未在插件中心切換過 MCP Server 的開關時, 從主頁抽屜開啟 MCP Server 設定進入的是插件中心的插件設定頁而不是插件本身設定頁的問題 _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `修復` 系統攔截 AutoJs6 與官方插件的連接 (如 vivo / ColorOS / Flyme 等系統的關聯啟動與後台限制) 時, MCP 伺服器開關與插件中心只給出籠統或英文的提示, 以及需要點兩次 "激活" 的問題 (現在顯示 "連線被系統攔截" 及需要在系統設定中允許的項目, 並可直接開啟對應的設定頁) _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `修復` 伴生無障礙插件 (如 3-Adapt A11y) 設為跟隨 AutoJs6 時, 插件被系統強行停止後其無障礙服務被關閉, 需要手動重新開啟的問題 (現在 AutoJs6 會用自身的 Root, "修改安全設置" 或 Shizuku 權限將其重新開啟)
* `修復` 3-Stove Agent 在連接完成前斷開, 瀏覽壓縮檔時提前返回, 中止打包或調用插件的操作恰在連接時被取消後, 宿主與插件的連接一直不釋放的問題
* `修復` 3-Stove Agent 插件設定的腳本目錄不符合要求時首次連接只提示超時而不說明原因, 以及調用 AI 插件的腳本與 3-Stove Agent 任務在插件連不上時要等滿整個請求超時才失敗的問題 (現在立即給出原因, ai.agent.status 也說明未能連接的原因) _[`issue #589`](https://github.com/SuperMonster003/AutoJs6/issues/589)_
* `修復` 打包應用時 APK Builder 插件進程被系統暫停後打包對話框一直停住且沒有提示, 以及在簽名步驟取消後按打包失敗處理的問題 (需要 APK Builder Template 插件 1.3.0 或更高版本)
* `修復` 代碼編輯器使用 Ace 引擎時, 引擎響應緩慢導致保存或運行的仍是修改前的文本, 以及運行期間更新 Ace Editor 插件後每次打開文件都加載兩次引擎並閃現白屏的問題
* `修復` Android 7.x 上代碼編輯器使用 JsDroidEditor 引擎時點按文本區不彈出軟鍵盤, 以及保存腳本報 fchmod EPERM 且無法另存為至外部儲存空間的問題
* `修復` 代碼編輯器中有大段未保存的修改時, 切換到後台或開啟日誌頁等其他頁面後應用程式崩潰的問題
* `修復` 代碼編輯器使用 JsDroidEditor 引擎時 "格式化代碼" 總是提示失敗, 以及格式化會拆開數字分隔符, BigInt 字面量與類私有成員導致語法錯誤的問題 (現在格式化失敗時說明原因, 代碼保持原樣)
* `修復` 日誌頁的 "複製" 在日誌較多時界面卡頓, 部分設備上甚麼也沒有複製的問題 (現在複製剪貼板能容納的最近部分並提示條數, 也可改為分享或導出為文件)
* `修復` Android 17 及以上開啟服務端模式時開關立即自行關閉, 局域網發現啟動失敗時服務端模式無法開啟, 以及切換網絡後顯示的地址不更新的問題 (缺少 "本地網絡" 權限時現在彈出說明, 無法開啟時說明原因) _[`issue #600`](https://github.com/SuperMonster003/AutoJs6/issues/600)_
* `修復` 與 VSCode 或 JetBrains 插件之間傳輸較大的數據時誤判對方失去回應而斷開, 通過 VSCode 插件運行時未填寫 packageName 等的項目無法運行, 以及運行結束後 runtime 不能被回收的問題 (解壓項目失敗的原因現在顯示在 VSCode 的輸出中) _[`issue #597`](https://github.com/SuperMonster003/AutoJs6/issues/597)_
* `修復` 多語言界面部分文案誤譯與缺少翻譯的問題
* `修復` 文檔源設為 "在線文檔" 時, 打開首頁以外的文檔頁面顯示 404 的問題
* `修復` Android 7.0 上在線文檔無法加載, 以及腳本訪問 github.io 與 autojs6.com 的 HTTPS 地址時證書校驗失敗的問題
* `修復` project.json 中用 hideLogs, hideSplash 等寫的啓動選項在打包出的應用中與設置相反, 且每保存一次項目配置值就反轉一次的問題; 已被反轉的值不會自動改回, 請核對一次, 或改用 logsVisible 等寫法 _[`issue #596`](https://github.com/SuperMonster003/AutoJs6/issues/596)_
* `修復` project.json 存在無法自動修復的格式錯誤時, 用部分鍵名, 單引號, 轉義, 未加引號的值, 註釋或多餘逗號寫的選項被忽略而按默認值處理, 以及 node, bun 或 agent 中的同名鍵被誤當作項目配置讀取的問題 (參閲 項目文檔 > [鍵名與讀取規則](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e9%94%ae%e5%90%8d%e4%b8%8e%e8%af%bb%e5%8f%96%e8%a7%84%e5%88%99))
* `修復` 在項目配置頁保存後, 文件管理器回到項目的上級目錄時, 該項目文件夾顯示為未知類型的文件 (問號圖標, 顯示大小, 沒有運行與編輯按鈕) 的問題
* `修復` 切換界面語言後文件管理器菜單中插件提供的動作仍顯示原來語言的名稱, 以及插件列表刷新期間點按這些動作不執行的問題
* `修復` 文件管理器中用 "複製到" 把目錄複製到它本身或其子目錄中時會不斷嵌套複製的問題 (現在會提示不能這樣複製或移動)
* `修復` 文件管理器與插件中心多選期間, 從底部彈出的提示蓋住多選工具欄而無法點按工具欄按鈕的問題
* `修復` 文件管理器返回先前的目錄, 進入或退出分屏或頁面重建後列表捲動位置偏移, 以及收起的分類重新展開的問題
* `修復` 在文件管理器, 代碼編輯器等處選擇使用 Shizuku 後, 在授權對話框中拒絕時沒有任何說明, 以及拒絕且不再詢問後再次選擇沒有任何反應的問題
* `修復` 文件管理器以 Shizuku 或 Root 讀取 Android/data 等受限目錄失敗時, 頁面只建議改用 Shizuku 或 Root 而不顯示失敗原因的問題
* `修復` 一個輸入框的光標與選取控點按主題色著色後, 之後打開的其他輸入框 (如腳本界面的輸入框) 的光標與選取控點也變為該顏色的問題 (Android 10 及以上)
* `修復` 打包應用的 project.json 未包含前台服務, 屏幕捕獲或開機啓動所需的權限時, 開啓 "前台服務" 即崩潰, 截圖授權同意後才失敗, 或開機不運行且沒有提示的問題 (現在打包時始終保留這些權限, 缺少時直接說明原因; 已打包的應用需用 APK Builder Template 插件 1.3.0 或更高版本重新打包) _[`issue #594`](https://github.com/SuperMonster003/AutoJs6/issues/594)_
* `修復` 打包應用在 Android 11 及以上看不到其他應用, app.launch / launchApp 對已安裝的應用返回 false, 以及 app.launchApp 遇到同名的多個應用時不啓動有啓動入口的那個的問題 (已打包的應用需用 APK Builder Template 插件 1.3.0 或更高版本重新打包) (參閲 項目文檔 > [app.launchApp](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=app-launchapp-appname))
* `修復` 打包應用的無障礙服務未開啓時提示選擇 AutoJs6 而不是打包應用自己, 不讀取 useFeatures 導致無法使用 continuation, 以及開啓 "啟動需要共用儲存空間存取" 時一彈出儲存授權就閃退的問題 (已打包的應用需用 APK Builder Template 插件 1.3.0 或更高版本重新打包) (參閲 項目文檔 > [auto.waitFor](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-waitfor))
* `優化` 運行時載入 dex / jar / aar 後首次存取 Java 套件與類, 以及首次創建 JavaAdapter 等運行時生成的 Java 類對象的耗時明顯降低
* `優化` 屏幕捕獲會話在 AutoJs6 進程內共享: 腳本, 子腳本, Node.js 及 Bun 腳本, 網頁與 MCP Server 等的截屏共用一次授權, 不再相互打斷, images.getScreenCaptureOptions 可得知是否共用及參與者數 (可在設置中關閉) (入口: 設置 > 腳本運行 > 屏幕捕獲會話共享)
* `優化` 多個腳本共用屏幕捕獲會話時同一時刻只允許一個屏幕錄製, 其他腳本開始錄製時報錯並註明正在錄製的一方, 錄製期間其他腳本的 captureScreen 返回錄製中的畫面
* `優化` images.captureScreen 更快: 畫面靜止時幾乎立即返回最新一幀, 多個腳本同時截屏時不再排隊, 取不到新畫面時 (如屏幕關閉) 更快返回上一張截圖; Node.js 及 Bun 腳本的截圖同樣適用
* `優化` images.captureScreen 自動申請屏幕捕獲被拒絕或超時後, 同一次運行中不再反覆彈出授權窗口, 而是拋出寫明原因的異常 (顯式調用 images.requestScreenCapture 可重新申請) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `優化` 項目主腳本不在項目根目錄時, 主腳本中以相對路徑 require 的模塊先在項目根目錄下查找, 找不到時再到主腳本所在目錄下查找
* `優化` app.launch / launchPackage / launchApp 啓動失敗或可能被系統攔截時在控制台輸出警告, 說明原因與處理辦法 (如缺少 "顯示在其他應用上層" 權限), 返回值不變 (參閲 項目文檔 > [啓動失敗或界面未打開](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=%e5%90%af%e5%8a%a8%e5%a4%b1%e8%b4%a5%e6%88%96%e7%95%8c%e9%9d%a2%e6%9c%aa%e6%89%93%e5%bc%80-launch-failures))
* `優化` http 模塊的 client.proxy 可寫作 "host:port", "socks5://host:port", "direct" 等字符串, 請求選項增加僅對當前請求生效的 proxy, 取值有誤時報錯列出可用寫法 (參閲 項目文檔 > [HttpRequestBuilderOptions](https://supermonster003.github.io/AutoJs6-Documentation/#/httpRequestBuilderOptionsType?id=p-proxy))
* `優化` gallery.convert 的 targetBytes 與 quality 選項可用於 PNG 輸出, 得到有損壓縮的 PNG (需要 3-Maple Image 3.5.0 或以上版本)
* `優化` 插件下載更可靠: 無法連接 raw.githubusercontent.com 時改從 jsDelivr 鏡像獲取插件列表, 下載中斷時自動重試並斷點續傳, 仍失敗時顯示失敗詳情, 可複製下載連結或改用瀏覽器, 系統下載管理器下載
* `優化` 插件中心安裝與更新改為後台下載, 進度顯示在列表項中, 可同時下載多個插件, 離開插件中心不中斷; 安裝前核對安裝包的大小, 包名, 版本與簽名, 安裝包經校驗後保留, 取消或失敗後再次安裝無需重新下載
* `優化` 插件中心列表項更緊湊: 右側固定顯示主操作 (安裝按鈕或啟用開關) 與 "更多" 兩個按鈕, 插件標題以顏色表示新安裝, 啟用失敗與已停用等狀態, 點按列表項其他位置即可查看詳情
* `優化` 插件中心中本機已安裝但未被插件索引收錄的舊版 SDK 插件 (如 Auto.js Pro 時期的插件), 描述位置顯示 "[ 舊版 SDK 插件 ]", 不再顯示 "[ 未知描述 ]"
* `優化` 插件中心的插件設定頁調整: 沒有啟動器入口的插件不能開啟 "顯示啟動器圖示", "隱藏插件" 改為 "顯示插件" 開關, 分組順序調整, 3-Adapt A11y 的 "進階保護" 僅在 Android 17 及以上顯示
* `優化` 插件使用說明頁面可分別複製內容, Markdown 或所選代碼塊, 發行歷史頁面以插件名稱為副標題, 離線時顯示插件自帶的發行歷史
* `優化` TypeScript Engine 插件拒絕編譯時 (如系統 WebView 版本過低), 控制台首行與 toast 顯示插件給出的原因, 不再一律提示 TypeScript 編譯插件不可用
* `優化` 插件安裝精靈的插件描述開關預設開啟並記住選擇, 任何預設配置下均可勾選其他插件, 手動調整後顯示 "自訂"
* `優化` 插件中心選單與插件安裝精靈增加 "從 6.7 升級至 6.8" 選項, 用於開啟項目文檔中的升級說明 (改由插件提供的功能與對應插件, 常見報錯的含義, 插件安裝失敗的處理方法等)
* `優化` 代碼生成模型與編輯器字體下載中斷時自動重試並斷點續傳, 一個下載網址失敗時改用下一個
* `優化` 對話框中沒有專門指定顏色的按鈕, 複選框, 單選按鈕, 輸入框與連結跟隨主題色 (此前固定為藍色), 並按對話框背景自動調整以確保看得清楚 (腳本以 dialogs 模塊建立的對話框不變)
* `優化` 設置頁面增加 "開發者" 分類, 顯示原先隱藏的 "開發者選項" 入口; 開發者選項重新分類, "AI 服務設置" 與 "郵件設置" 改在 3-Stone AI 與 3-Stamp Mail 插件自身的界面中設置, "GitHub Token" 移至 插件中心設置 > 在線插件來源
* `優化` "關於" 頁面的 "問題反饋" 按鈕改為 "GitHub 項目" (打開項目主頁); "關於應用與開發者" 設置的長按說明去掉 "加入羣組" 按鈕, 該說明與 "文檔源" 設置的長按說明註明 AutoJs6 已停止維護
* `優化` "關於" 頁面的 "許可信息" 列表補全 AutoJs6 實際使用的開源庫及其許可 (原有 21 項, 新增 43 項)
* `優化` 無障礙受限制設定可透過 Shizuku 或 Root 自動解除, 無障礙服務管理器只在確認受限制時突出顯示, 無法解除時給出手動處理方法
* `優化` auto(mode) (如 auto("fast")) 與 auto() 一樣確保無障礙服務已啓用, 未啓用且無法自動啓用時打開無障礙設置並停止腳本 (參閲 項目文檔 > [auto](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-mode))
* `優化` 日誌頁的日誌在應用程式重啟或被系統結束後仍可查看, 頁面重建後保留捲動位置與文字大小, 長按日誌條目可多選並複製或分享
* `優化` 日誌中 "runtime 未被回收" 警告註明記憶體診斷頁的位置, 點按即可開啟
* `優化` 客戶端模式與服務端模式識別 AutoJs6 JetBrains 插件 (用於 IntelliJ IDEA, WebStorm 等), 提示與管理器顯示 IDE 名稱與版本, 並向 IDE 報告腳本的開始與結束, 可用 IDE 的停止按鈕停止腳本
* `優化` 打包應用的項目或輸出位置在共用儲存空間中而 AutoJs6 未獲得 "所有檔案存取權" 時, 彈出說明對話框並可直接授權
* `優化` "打包應用" 頁面的簽名方案只選 "V1" 時, 打包失敗對話框說明原因 (只有 V1 簽名的應用在 Android 11 及以上無法安裝) 並提示改選含 V2 的方案
* `優化` 打包應用不再聲明 AutoJs6 自身的頁面與入口 (主頁, 設置, 編輯器, 插件中心, 桌面小工具, Tasker 插件等), app.startActivity 等只能打開打包應用自己的設置頁與日誌頁, 佈局分析不再提供 "生成代碼"
* `優化` 打包應用不再自帶 DEX 編譯器, 項目內的 jar 與 aar 在打包時預先轉換為 DEX; 運行時才得到的 jar 需在 "打包應用" 頁面勾選 "運行時 DEX 編譯" 選項
* `優化` 打包應用不再包含只供 AutoJs6 使用的界面, 伴生包, 文件管理器, 插件中心, 打包與編譯代碼及相關的程式庫, 也不再包含 Python, Lua, QuickJS, AutoJs4, Java 與 Kotlin Runtime 插件的客戶端代碼, 連同不再自帶 DEX 編譯器合計約小 17 MB; 腳本用到這些功能或程式庫時, 報錯說明它們只在 AutoJs6 中可用 (參閲 項目文檔 > [打包應用中沒有的 AutoJs6 頁面與類](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb)) (參閲 項目文檔 > [打包應用不包含的程式庫](https://supermonster003.github.io/AutoJs6-Documentation/#/scriptingJava?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%8d%e5%8c%85%e5%90%ab%e7%9a%84%e5%ba%93))
* `優化` 打包應用中 camera, gallery, terminal, yolo, installer, plugins.tools, 以及 alarms, video, audio, files.batchRename 與 ai.agent 需要插件的部分不可用: 狀態查詢返回不可用, 其餘調用拋出代碼為 PACKAGED_APP_UNAVAILABLE 的錯誤 (alarms.system, video.record 與 audio.record 照常可用) (參閲 項目文檔 > [打包應用中沒有的 AutoJs6 頁面與類](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb))
* `優化` 項目配置頁去掉不起作用的 "穩定模式" 複選框, 示例代碼中 "布局" 下 3 個項目的 project.json 改用規範鍵名 (by [X-SCI-TECH](https://github.com/X-SCI-TECH)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_ _[`pr #599`](https://github.com/SuperMonster003/AutoJs6/pull/599)_
* `優化` 項目配置頁增加更多可直接編輯的項 (項目類型, 運行配置, 啓動頁標語及預設摺疊的 "打包選項"), 菜單增加 "編輯 project.json", 從編輯器返回時頁面重新讀取文件
* `優化` 項目配置頁與打包頁保存 project.json 時保留頁面沒有涉及的鍵及其原有位置, abis 中寫 arm64 時識別為 arm64-v8a
* `優化` 預設腳本工作目錄在已獲得存儲權限時自動建立, 不再顯示 "目錄不存在"; 未獲得權限時文件管理器說明所需權限並提供 "授予權限" 按鈕
* `優化` 文件管理器的 "目錄存取權限" 對話框改為帶圖示的選項列表, 每項附用途說明與狀態, 不可用的選項以灰色顯示並說明原因
* `優化` 文件管理器的路徑菜單重新編排: 按鈕分兩排並精簡文字, Android/data 等收入預設收起的 "更多", 開啟對話框或設置頁時菜單保持開啟, 在寬屏裝置上顯示在路徑欄末端
* `優化` 文件管理器頂部路徑欄長按任何一段即可複製從根目錄到該段的完整路徑
* `優化` 文件管理器的 "編輯備份" 更名為 "特權編輯備份" 並說明用途 (用 Shizuku / Root 編輯前自動儲存的副本), 未獲得授權時該項以灰色顯示並註明原因
* `優化` 文件管理器的行內按鈕調整: 點按安裝包, 圖片與音視頻文件時顯示信息, 查看與播放改用行內按鈕, 圖片行增加 "編輯", 項目文件夾行增加 "運行" 與 "編輯", 文件行不再顯示插件圖標
* `優化` 文件管理器中插件提供的動作或壓縮檔操作失敗時, 提示改用界面語言並說明原因與處理辦法, 不再顯示英文的內部錯誤信息; 壓縮檔中的文件夾無法讀取時可直接重新開啟壓縮檔
* `優化` 部分依賴或本地庫版本調整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v681)_

##### 更多發行歷史可參閲

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-zh-Hant-HK.md)

******

### <a id="project-compilation-and-build"></a>項目編譯構建

******

在 Android Studio 中開啟本倉庫，並按 version.properties 配置 Android SDK/NDK；GitHub Actions 使用 JDK 21。

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

本地 Release 簽名可透過倉庫根目錄的 sign.properties 配置（此檔案已被 Git 忽略）；缺少此檔案時本地 Release 構建不會簽名。請勿提交簽名金鑰或密碼。

Android CI 會執行應用程式與模組測試、構建檢查及 API 35 模擬器 URI/Intent 測試。發佈前請確認 [GitHub Actions](https://github.com/JimsZack/systemhelper/actions) 全部通過。

******

### 貢獻參與

******

貢獻者列表只統計本倉庫。請在 [GitHub Contributors](https://github.com/JimsZack/systemhelper/graphs/contributors) 或 [Pull Requests](https://github.com/JimsZack/systemhelper/pulls) 查看。