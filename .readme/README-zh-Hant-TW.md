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

當前自述檔案 `README.md` 支援以下語言:

 - [简体中文 [zh-Hans]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hans.md)
 - [繁體中文 (香港) [zh-Hant-HK]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-HK.md)
 - 繁體中文 (台灣) [zh-Hant-TW] # 當前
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

本儲存庫是基於 AutoJs6 衍生並獨立維護的下游專案, 並非 AutoJs6 官方專案或發行版。我們保留適用的上游授權條款、著作權與來源聲明, 並逐步拆分應用程式身分、模組邊界與經本地審查的外掛實作。

* [上游專案歷史與來源說明](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [封存的協定規範](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

******

### 功能

******

* 可用作 JavaScript IDE (程式碼補全/變數重新命名/程式碼格式化)
* 支援基於 [無障礙服務](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService) 的自動化操作
* 支援浮動按鈕快捷操作 (指令碼錄製及執行/檢視包名及活動/佈局分析)
* 支援選擇器 API 並提供控制元件遍歷/獲取資訊/控制元件操作 (類似 [UiAutomator](https://developer.android.com/training/testing/ui-automator))
* 支援佈局介面分析 (類似 Android Studio 的 LayoutInspector)
* 支援錄製功能及錄製回放
* 支援螢幕截圖/儲存截圖/圖片找色/圖片匹配
* 支援 [E4X](https://zh.wikipedia.org/wiki/E4X) (ECMAScript for XML) 編寫介面
* 支援將指令碼檔案或專案打包為 APK 檔案
* 支援利用 Root 許可權擴充套件功能 (螢幕點選/滑動/錄製/Shell)
* 支援作為 Tasker 外掛使用
* 支援連線 VSCode 進行桌面開發（需要獨立維護的上游 [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension)）

外掛程式中心讀取官方索引與已安裝 manifest 中的原生頁面對齊資訊，並在 16 KB 裝置安裝或啟用不相容版本前提示。[Android 16 KB 頁面大小指南](https://developer.android.com/guide/practices/page-sizes)

外掛程式中心清單是指向獨立發行套件的目錄中繼資料，並非內建實作。索引項目或 APK 雜湊不代表原始碼已驗證；請參閱[外掛程式來源清單與審查說明](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md#plugin-center-sources)。

******

### 環境

******

- Android 作業系統
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://zh.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] 及以上

SystemHelper 的 [發行頁](https://github.com/JimsZack/systemhelper/releases) 目前提供 3 個 APK: arm64-v8a、armeabi-v7a 與 universal, 依內建原生函式庫適用的 CPU 架構區分:

- `arm64-v8a`: 64 位元 ARM 裝置, 即近年的絕大多數手機與平板
- `armeabi-v7a`: 32 位元 ARM 裝置, 多為較舊的手機, 或只執行 32 位元應用程式的系統
- `universal`: 包含以上全部 ABI, 可安裝在任何裝置上, 體積只略大於單一 ABI 版本 (以 6.8.0 為例約多 1.2 MB)

不確定下載哪個時, 選擇檔案名稱含 `universal` 的 APK; 各 APK 簽章與版本號相同, 之後可以互相覆蓋安裝.

******

### 指南

******

目前手冊仍連結至上游 AutoJs6 文件，僅供相容參考；SystemHelper 自己的應用程式文件會逐步建立。

* [應用文件](https://supermonster003.github.io/AutoJs6-Documentation)
* [疑難解答](https://supermonster003.github.io/AutoJs6-Documentation/#/qa)
* [專案編譯構建](#project-compilation-and-build)

******

### 發行歷史

******

# v6.9.1

###### 2026/12/10 - SystemHelper 6.9.1

* `新增` Plugin Center 設定新增 File Inspector 內建來源開關. 預設關閉; 啟用後使用隨 SystemHelper 提供的內建實作, 關閉時保留獨立外掛回退路徑.
* `最佳化` File Inspector 僅以唯讀方式存取使用者選取的內容 URI, 並使用有界串流讀取; 其原始碼以 MPL-2.0 授權整合, 上游來源與通知保留於 NOTICE.
* `最佳化` 部分依賴或本地庫版本調整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v691)_

# v6.9.0

###### 2026/12/10 - SystemHelper 6.9.0

* `提示` SystemHelper 6.9.0 延續 AutoJs6 6.8.1 原始碼, 並使用獨立的應用程式識別.
* `新增` Plugin Center 設定新增 APK Builder Template 的內建原始碼開關. 預設關閉; 啟用後使用 SystemHelper 隨附的實作, 關閉時繼續使用獨立外掛.
* `修復` 宿主發行 APK 現在會同時打包內建範本和預設簽署金鑰庫, CI 也會檢查這兩項資源.
* `最佳化` APK Builder 實作由宿主和獨立外掛專案共用; 外掛來源清單記錄索引來源和逐項審核狀態.
* `最佳化` 部分依賴或本地庫版本調整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v690)_

# v6.8.1

###### 2026/12/05 - 最終版本, 專案已停止維護

* `提示` AutoJs6 已於 2026 年 12 月 2 日宣布永久停止維護, 6.8.1 是最後一個版本; 原始碼, 文件與歷史討論保留在 GitHub, 各倉庫於 2026 年 12 月封存為唯讀
* `提示` 網域 autojs6.com 在 2027 年 3 月 23 日到期後不再屬於本專案, 舊版本中的線上文件與短網址屆時失效, 請以 GitHub 上的網址為準, 文件的新網址是 https://supermonster003.github.io/AutoJs6-Documentation/
* `提示` Pinyin4j 外掛 1.4.0 與 Java Libraries 外掛 1.0.0 需要 AutoJs6 6.8.1, 升級後指令碼可再次直接使用其中的 Java 類別 (如 net.sourceforge.pinyin4j.PinyinHelper, org.apache.commons.lang3.StringUtils), 寫法與 6.8.0 之前相同, 打包應用也可帶入這些類別
* `提示` 打包應用不再包含只供 AutoJs6 使用的功能, camera, gallery, terminal 等需要外掛的模組在打包應用中無法使用, 呼叫時報 PACKAGED_APP_UNAVAILABLE 錯誤
* `新增` "需要外掛" 對話方塊, 用於在指令碼因缺少外掛而失敗時列出缺少的外掛, 點 "安裝" 即開啟外掛安裝精靈並選取它們 (背景執行時改為傳送通知, 並在日誌中提供安裝連結)
* `新增` 外掛中心與主頁外掛標籤頁的外掛清單支援按分類篩選, 清單上方的標籤列列出各分類及外掛數, 可與搜尋, 篩選及排序同時使用 (AutoJs4 Runtime 改列入 "指令碼執行環境", Bundled Libraries 與 Java Libraries 改列入新增的 "指令碼程式庫")
* `新增` 外掛中心, 主頁外掛標籤頁與外掛安裝精靈的外掛清單支援多欄顯示, 外掛中心與外掛標籤頁還支援分割窗格, 每個窗格有各自的分類, 篩選, 排序與搜尋 (預設依清單寬度自動分欄, 也可分別為直向與橫向設定; 欄較窄時按鈕收進 "更多" 選單, 狀態改由名稱顏色與圖示表示) (入口: 外掛中心選單 > 多欄顯示)
* `新增` 外掛中心支援一次更新全部可更新的外掛: 清單上方顯示可更新的外掛數與合計大小, 點 "全部更新" 開啟清單, 確認後依序下載並安裝所勾選的外掛 (可中途停止, 已下載的安裝包保留; 已關閉的外掛更新後仍保持關閉)
* `新增` 外掛中心與主頁外掛標籤頁的外掛清單支援長按多選, 可對所選外掛批次啟用, 停用, 更新, 安裝, 解除安裝與隱藏, 以及顯示或隱藏啟動器圖示 (每項操作只作用於適用的外掛, 完成後提示處理與略過的個數)
* `新增` 外掛中心全域設定頁面增加 "預下載更新包" 開關與 "安裝包快取" 選項, 前者在不計流量的網路上隨每天的更新檢查預先下載外掛新版本, 後者用於檢視並清理下載的安裝包 (預下載需要開啟 "自動檢查外掛更新") (入口: 外掛中心選單 > 全域設定)
* `新增` 外掛中心的外掛設定頁增加 "開啟外掛設定頁", "發行歷史" 與 "關於外掛與開發者", 分別用於開啟外掛本身的設定頁 (如 MCP Server 的連接埠與權杖), 檢視各版本的更新內容, 以及檢視開發者資訊並開啟專案頁面; 第三方外掛可在資訊清單中宣告自己的設定頁 (參閱 專案文件 > [外掛設定頁入口](https://supermonster003.github.io/AutoJs6-Documentation/#/plugins?id=%e6%8f%92%e4%bb%b6%e8%ae%be%e7%bd%ae%e9%a1%b5%e5%85%a5%e5%8f%a3))
* `新增` 外掛詳情對話方塊選單增加 "選擇 ABI 下載安裝", 用於手動選擇要下載的外掛 ABI 版本 (不適用的項目會變灰並說明原因), 所選 ABI 依外掛記住, 之後的更新沿用, 也可改回 "自動" (入口: 外掛中心 > 外掛詳情 > 選單 > 選擇 ABI 下載安裝)
* `新增` 指令碼可再次直接使用官方外掛匯出的 Java 類別, 寫法與 6.8.0 之前相同 (目前為 Pinyin4j 外掛 1.4.0 或以上版本中的 Pinyin4j, Java Libraries 外掛 1.0.0 或以上版本中的 Apache Commons Lang3, Commons IO 與 Jackson); 外掛未安裝或未啟用, 或用到 6.8.0 起不再內建的 Java 程式庫時, 錯誤訊息之後提供安裝指引或替代模組
* `新增` 打包應用支援帶入指令碼用到的官方外掛 Java 套件 (目前為 Pinyin4j 與 Java Libraries 外掛), 執行打包應用的裝置無需再安裝這些外掛 (打包裝置須已安裝並啟用對應外掛; 未能帶入時打包成功對話方塊說明原因)
* `新增` alarms 模組, 用於新增, 修改, 刪除及查詢鬧鐘, 控制正在響鈴的鬧鐘, 使用計時器與碼錶, 並可為鬧鐘綁定指令碼或在指令碼中監聽鬧鐘事件 (需要 3-Chime Alarm 外掛, 計時器與碼錶需要 1.1.0 或以上版本)
* `新增` alarms 模組支援節假日與關閉挑戰: alarms.holidays 用於查詢節假日與補班日, 鬧鐘可在節假日略過或只在工作日響; 新增鬧鐘時可要求先答對算術題, 搖晃手機或輸入文字才能關閉 (節假日需要 3-Chime Alarm 1.2.0, 關閉挑戰需要 1.3.0 或以上版本)
* `新增` alarms.system, 用於透過系統時鐘應用程式設定鬧鐘與計時器, 開啟鬧鐘或計時器清單, 關閉或貪睡正在響鈴的鬧鐘, 以及查詢系統中的下一個鬧鐘 (不需要外掛, 實際效果取決於系統時鐘應用程式)
* `新增` camera 模組, 用於列出鏡頭, 在介面或懸浮窗中預覽, 逐幀分析 (幀可直接交給 ocr, barcode 等模組識別), 拍照, 以及控制閃光燈, 變焦, 曝光與對焦 (需要 3-Prism Camera 外掛) (參閱 範例程式碼 > 3-Prism Camera)
* `新增` video 與 audio 模組 (也可寫作 $video / $audio), 用於影片與音訊的剪輯, 拼接, 變速, 轉碼, 擷取幀, 產生 GIF, 字幕與混音等處理, Node.js 及 Bun 指令碼也可使用 (需要 3-Slate Studio 外掛; Bun 指令碼需在 Bun Runtime 外掛設定中開啟 "Bun 影片與音訊") (參閱 範例程式碼 > 3-Slate Studio)
* `新增` video.record 與 audio.record, 用於錄製螢幕 (可同時錄入麥克風或裝置播放的聲音) 及錄音, 停止後才把檔案儲存到目標位置, 取消或出錯時不留下檔案, Node.js 及 Bun 指令碼的 recorder 模組同樣如此 (不需要外掛; 錄製螢幕前需呼叫 images.requestScreenCapture)
* `新增` xlsx 模組 (也可寫作 $xlsx), 用於讀寫, 轉換, 合併, 分割及加密 xlsx/xlsm/xls/csv/tsv/ods 試算表檔案, 按儲存格編輯工作表, 依範本填入資料產生報表, 新增圖表, 將試算表渲染為圖片及在檢視器中顯示試算表 (需要 3-Tally Sheet 外掛, 範本, 圖表, 圖片與 ods 需要 1.1.0 或以上版本) (參閱 範例程式碼 > 3-Tally Sheet)
* `新增` pdf 模組 (也可寫作 $pdf), 用於讀取 PDF 的資訊, 文字與目錄, 將頁面渲染為圖片, 合併, 分割與重新排序頁面, 由圖片, 文字或 HTML 產生 PDF, 加密, 填寫表單, 加入浮水印與頁碼, 壓縮, 修改文件屬性, 以及將掃描檔辨識為可搜尋的 PDF (需要 3-Paper PDF 外掛, 表單, 浮水印, 壓縮與可搜尋 PDF 需要 1.1.0 或以上版本, 可搜尋 PDF 還需要任一 OCR 外掛) (參閱 範例程式碼 > 3-Paper PDF)
* `新增` 打包應用支援 xlsx 與 pdf 模組, 執行時需要 3-Tally Sheet 或 3-Paper PDF 外掛 (打包時自動加入所需權限; Node.js 專案需宣告 files 能力, Bun 專案需在 hostCapabilities 中宣告 xlsx.control 或 pdf.control)
* `新增` "打包應用" 頁面新增 "保留語言" 與 "系統服務" 選項, 可只保留部分介面語言以縮小體積, 也可不宣告無障礙服務或通知監聽服務, 打包應用就不會出現在系統的對應清單中 (需要 APK Builder Template 外掛 1.3.0 或更高版本)
* `新增` 專案配置頁的選單增加 "改用規範鍵名", 把 project.json 中的別名鍵 (如 package, version_code, splashText) 一次改為規範鍵名, 各項設定不變 (參閱 專案文件 > [改用規範鍵名](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e6%94%b9%e7%94%a8%e8%a7%84%e8%8c%83%e9%94%ae%e5%90%8d)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_
* `新增` 官方外掛可把產生的程式碼在 AutoJs6 編輯器中開啟為未儲存的新指令碼, 由使用者確認後儲存
* `新增` "管理 AutoJs6 設定" 頁面的匯出, 匯入與週期備份支援官方外掛的設定, 含金鑰或權杖的外掛預設不勾選並加密儲存, settings.categories 與 settings.export 也可列出與匯出外掛設定 (需要外掛支援, 首批為 3-Macaw Speech 1.5.0, MCP Server 1.3.0 及 3-Stove Agent 1.4.0 或更高版本) (參閱 專案文件 > [設定](https://supermonster003.github.io/AutoJs6-Documentation/#/settings))
* `新增` 伴生包 (.aj6pack 檔案), 用於把官方外掛, 設定, 權限設定與工作目錄中的指令碼打包成一個檔案, 在新裝 AutoJs6 的裝置上一次完成外掛安裝, 設定匯入, 權限申請與檔案寫入 (憑證加密儲存, 套用前先驗證並確認) (入口: 設定 > 管理 AutoJs6 設定 > 匯出伴生包 / 套用伴生包) (參閱 專案文件 > [伴生包](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack))
* `新增` 伴生包支援從電腦經 adb 部署到一台或多台裝置: 搭配電腦端命令列 autojs6-companion (npm 套件), 一個指令完成 AutoJs6 與外掛的安裝, 權限授予, 設定匯入與檔案寫入, 裝置上通常不需要點按 (需要開啟 USB 偵錯) (參閱 專案文件 > [伴生包](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack?id=从电脑部署))
* `新增` 開發者選項頁面增加 "清理外掛中心快取" 選項, 用於清理線上索引, 已安裝外掛資訊, 下載的安裝包與圖示快取 (入口: 設定 > 開發者 > 開發者選項 > 快取與重置)
* `新增` 設定頁面增加 "螢幕捕獲範圍" 選項, 用於在 Android 14 或以上版本的螢幕捕獲授權視窗中選擇單一應用程式或整個螢幕 (預設為整個螢幕; 只捕獲單一應用程式時截圖座標可能與螢幕座標不同) (入口: 設定 > 指令碼執行) _[`issue #591`](https://github.com/SuperMonster003/AutoJs6/issues/591)_
* `新增` "螢幕捕獲器前臺服務" 的通知寫明目前的捕獲者 (指令碼檔名, 網頁標題, MCP 用戶端名稱或外掛名稱), 並增加 "停止" 按鈕, 用於結束全部螢幕捕獲工作階段 (適用於 HyperOS 等沒有停止螢幕捕獲入口的系統) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `新增` 設定頁面增加 "無回應時自動重啟" 選項, 用於在 AutoJs6 主執行緒持續無回應 (如指令碼在 UI 執行緒中無限迴圈) 達到所選時長後自動重啟, 開發者選項增加 "無回應報告" 用於檢視寫入的報告 (預設 60 秒; 10 分鐘內最多自動重啟 2 次) (入口: 設定 > 指令碼執行)
* `新增` 可經 3-Probe Debugger 外掛用 VS Code 等支援除錯配接器協定 (DAP) 的除錯器除錯 AutoJs6 指令碼 (含 TypeScript) 與 Node.js 指令碼, 支援中斷點, 記錄點, 資料中斷點, 逐步執行, 呼叫堆疊與變數檢視, 指令碼可用 debugging 模組得知自身是否正被除錯 (資料中斷點需要外掛 1.1.0 或以上版本; 用 VS Code 除錯需要 VSCode 外掛 1.3.0 或以上版本; 除錯 Node.js 指令碼還需要 Node.js Runtime 外掛 2.2.0 或以上版本) (參閱 範例程式碼 > 3-Probe Debugger) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
* `新增` 主頁抽屜增加 "除錯服務" 開關, 用於開啟 3-Probe Debugger 外掛的除錯服務供除錯器連線, 檔案管理器與編輯器增加 "除錯執行", 讓指令碼先等待除錯器連線再執行 (需要 3-Probe Debugger 外掛)
* `新增` 程式碼編輯器除錯時在底部顯示除錯面板, 分為 "變數", "監視", "呼叫堆疊", "中斷點" 四頁, 支援條件中斷點, 記錄點與資料中斷點 (值變更時暫停), 中斷點與監視表示式隨檔案儲存, 子執行緒與計時器回呼中的中斷點也能停下 (使用 Ace 引擎時長按行號設定中斷點需要 Ace Editor 外掛 2.51.0 或更高版本)
* `新增` speech 模組支援預先載入並保留語音引擎 (speech.prepare 與 keepLoaded 選項), 背景喚醒工作階段, 讀寫常駐喚醒 (speech.resident) 並可把常駐喚醒詞設為執行指令碼, 辨識結果還可帶每個字詞的時間戳記, 用於製作字幕 (需要 3-Macaw Speech 1.6.0 或以上版本, 時間戳記需要 1.7.0 或以上版本) (參閱 專案文件 > [語音](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `新增` speech.wake 方法支援 autoYield 選項參數, 用於在其他應用程式 (如錄音機, 輸入法的語音輸入) 錄音時自動讓出麥克風, 對方停止錄音後恢復; 喚醒工作階段的 pause/resume 方法及 speech.resident 物件的 pause/resume 方法與 paused 屬性, 用於暫停喚醒詞偵測並釋放麥克風; speech.resident.set 方法支援 autoYield, 用於設定常駐喚醒在其他應用程式錄音時是否讓出麥克風; 其他應用程式正在錄音導致外掛無法開啟麥克風或收到靜音時, 錯誤碼為 MICROPHONE_BUSY (需要 3-Macaw Speech 1.7.0 以上版本) (參閱 專案文件 > [語音](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `新增` 檔案管理器增加收藏夾與最近存取, 用於固定常用的目錄與檔案及列出最近開啟的檔案與目錄, 項目可拖曳排序, 置頂與移除, 可設定點按項目時直接開啟還是跳到檔案位置 (最近存取的目錄須開啟 "記錄資料夾") (入口: 路徑選單 > 收藏夾 / 最近存取, 設定 > 檔案管理器)
* `新增` 檔案管理器的檔案清單支援多欄顯示, 主畫面檔案頁還支援分割窗格, 每個窗格有各自的目錄與前進後退記錄, 可在窗格之間直接複製與移動檔案 (預設依清單寬度自動分欄, 也可分別為直向與橫向設定欄數與窗格數) (入口: 路徑選單 > 多欄顯示, 設定 > 檔案管理器 > 多欄顯示)
* `新增` 檔案管理器主畫面檔案頁, 外掛中心與主頁外掛標籤頁的清單支援雙指縮放: 捏合增加一欄, 張開減少一欄 (分割窗格時增減窗格數), 縮放時底部的浮動列可切換顯示模式並調整數字
* `新增` 檔案管理器 "自訂選單項目" 頁面, 用於調整檔案選單與資料夾選單中各項目的順序, 顯示與群組 (長按拖曳排序, 可一鍵還原預設) (入口: 檔案 / 資料夾選單 > 更多 > 自訂選單項目, 設定 > 檔案管理器 > 自訂選單項目)
* `新增` 檔案選單與資料夾選單為每個外掛新增一層選單, 外掛的動作收在其中 (如 "AutoJs4" 選單, 僅在安裝了 AutoJs4 Runtime 外掛時顯示); "版本歷史", "傳送" 與 "用其他應用開啟" 移入 "更多", 移除 "安裝 AutoJs4 Runtime" 選單項目 (可在外掛中心安裝)
* `新增` 檔案管理器支援透過 3-Tally Sheet 外掛開啟 xlsx/xlsm/xls/csv/tsv/ods 試算表檔案, 並可對 ods 檔案使用試算表工具 (未安裝外掛時提示前往外掛中心安裝; ods 需要 3-Tally Sheet 外掛 1.1.0 或更高版本)
* `新增` 檔案管理器支援透過 3-Paper PDF 外掛開啟 PDF 檔案, 並可在 PDF 檔案的選單中 "產生可搜尋 PDF", 對掃描版 PDF 辨識文字後在同一資料夾產生可搜尋的副本 (未安裝外掛時提示前往外掛中心安裝; 產生可搜尋 PDF 需要 3-Paper PDF 外掛 1.1.0 或更高版本以及任一 OCR 外掛)
* `修復` 部分對話方塊中的輸入框顯示錯誤提示時, 底線仍為主題色, 與已變為錯誤色的標籤不一致的問題
* `修復` 應用程式圖示的快捷選單中 "外掛" 被 "捷徑備份" 佔位的問題, 恢復外掛中心入口並統一圖示與文字風格
* `修復` 淺色主題下工具列選單中無法使用的選項與可用選項顏色相同, 難以分辨的問題
* `修復` 夜間模式設為 "跟隨系統" 時, AutoJs6 未執行期間切換系統深淺主題後再開啟, 外掛中心等畫面的部分圖示與顏色仍依切換前的主題顯示的問題
* `修復` 設定頁等頁面的分類標題在從右到左書寫的佈局中顯示從左到右書寫的文字時靠左顯示, 與設定項的對齊方向相反的問題
* `修復` 使用不帶 file:// 前綴的本機路徑經 Intent 啟動指令碼時提示 "無法處理檔案", 以及 app.startActivity / app.intent 的選項為執行時拼接的字串時被忽略, 導致目標應用程式無法跳轉到指定頁面的問題 _[`issue #587`](https://github.com/SuperMonster003/AutoJs6/issues/587)_
* `修復` events 模組的按鍵, 觸控, 通知等事件監聽器在 UI 執行緒執行, 導致其中呼叫 click 時應用程式無回應, 呼叫 findOne 等方法時報錯的問題 _[`issue #590`](https://github.com/SuperMonster003/AutoJs6/issues/590)_
* `修復` 作為 Java 介面傳入的 JS 函式 (如 view.setOnClickListener 的監聽器) 在 UI 執行緒上拋出異常時 AutoJs6 崩潰, 無障礙服務也隨之關閉的問題 (現在只結束出錯的指令碼)
* `修復` currentPackage / currentActivity / currentComponent 在返回桌面或從最近任務返回應用程式後一段時間內仍傳回之前的應用程式, 以及 Shizuku 使用者服務意外結束後拋出異常使指令碼中斷的問題 (參閱 專案文件 > [前景應用程式的判定](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=%e5%89%8d%e5%8f%b0%e5%ba%94%e7%94%a8%e7%9a%84%e5%88%a4%e5%ae%9a-foreground-app)) _[`issue #585`](https://github.com/SuperMonster003/AutoJs6/issues/585)_
* `修復` 監聽器執行較慢時 (如 shell.spawn 處理程序持續輸出時的 output 事件監聽器), setTimeout / setInterval 計時器一直不執行的問題
* `修復` 多個指令碼或引擎同時截圖時相互中斷, 截圖失敗並反覆彈出授權視窗, 其他螢幕鏡像或螢幕錄影啟動後 captureScreen 長時間等待後傳回舊畫面, 以及非同步截圖偶發崩潰的問題 _[`issue #551`](https://github.com/SuperMonster003/AutoJs6/issues/551)_
* `修復` Shizuku 已執行並已授權時 shizuku.state 的 hasService 可能一直為 false, 以及 Shizuku 尚未連線時執行 shizuku 命令誤報 "缺少 Shizuku 訪問許可權" 的問題 (現在先等待連線, 仍未連線時提示 "Shizuku 未執行或尚未連線")
* `修復` 透過 adb 命令授予 "檢視使用情況許可權" 後, 主頁抽屜與許可權申請精靈仍顯示未授予, auto.setFlags 啟用 useUsageStats 時仍報缺少該許可權的問題
* `修復` http 模組在系統代理開啟, 關閉或更換後仍沿用原來的連線方式, 以及 client.proxy 設為 null 後不跟隨系統代理的問題
* `修復` Rhino 引擎在 async 函式中讀取 Error 物件的呼叫堆疊 (如 new Error().stack) 時可能拋出異常的問題
* `修復` Node.js 專案執行期間在編輯器中儲存的原始檔, 執行結束後被還原為執行開始時內容的問題
* `修復` 外掛中心從外掛圖示開始滑動清單或切換主頁標籤頁時誤觸發長按, 主頁浮動按鈕選單在收起過程中再次展開時選項無法點按, 剛開啟主頁即切換到外掛標籤頁可能導致崩潰, 以及浮動按鈕選單中 "外掛中心" 圖示偏小, 頁面重建後在其他標籤頁長按浮動按鈕仍開啟外掛中心的問題
* `修復` 外掛清單載入完成後, 外掛中心與主頁外掛標籤頁的空狀態提示有時仍疊在已顯示的外掛清單上的問題
* `修復` 主頁顯示歡迎提示期間介面持續重繪, 增加耗電的問題
* `修復` 外掛中心新安裝或剛開啟開關的外掛在 AutoJs6 隨即被結束後啟用狀態未儲存, 以及外掛簽章暫時無法讀取時 (如覆蓋安裝期間) 已啟用的外掛被永久關閉的問題
* `修復` 外掛中心一時無法連線外掛後, 指令碼呼叫該外掛持續報 "未在外掛中心啟用" 或誤報 "缺少外掛" 的問題 (現在先重新連線外掛, 仍無法連線時清單中該外掛顯示 "已暫時關閉" 及原因, 與手動關閉區分)
* `修復` 外掛中心提示需要更高版本 AutoJs6 才能使用的外掛更新, 更新後外掛無法啟用的問題 (現在 AutoJs6 版本符合要求之前不提示這類更新, 安裝前先說明所需版本)
* `修復` 在支援 ARM 轉譯的 x86_64 模擬器 (如 MuMu 模擬器) 上, OpenCV, ImageQuant 與 3-Block Compose 等外掛依裝置而不是 AutoJs6 處理程序的 ABI 選擇原生庫而無法載入的問題 (一般手機不受影響)
* `修復` 外掛安裝精靈在某個外掛即將裝完時點 "停止安裝", 該外掛實際已安裝卻在結果中記為已取消的問題
* `修復` 裝置上另有應用程式登記為 APK 安裝器 (如 MT 管理器) 時, 安裝外掛或 APK 前都先彈出應用程式選擇的問題 (現在直接交給系統內建的安裝器)
* `修復` 外掛更新詳情未依應用程式語言顯示, 發行歷史內容空白或遺漏版本的問題
* `修復` MCP 伺服器開關在啟動完成前關閉後再次開啟均失敗, 以及 MCP Server 外掛被系統強制停止後開關被關閉的問題 (現在自動喚醒並重新連線外掛, 暫時無法恢復時顯示原因與設定建議)
* `修復` 從未在外掛中心切換過 MCP Server 的開關時, 從主頁抽屜開啟 MCP Server 設定進入的是外掛中心的外掛設定頁而不是外掛本身設定頁的問題 _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `修復` 系統攔截 AutoJs6 與官方外掛的連線 (如 vivo / ColorOS / Flyme 等系統的關聯啟動與背景限制) 時, MCP 伺服器開關與外掛中心只給出籠統或英文的提示, 以及需要點兩次 "啟用" 的問題 (現在顯示 "連線遭系統攔截" 及需要在系統設定中允許的項目, 並可直接開啟對應的設定頁) _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `修復` 伴生無障礙外掛 (如 3-Adapt A11y) 設為跟隨 AutoJs6 時, 外掛被系統強制停止後其無障礙服務被關閉, 需要手動重新開啟的問題 (現在 AutoJs6 會使用自身的 Root, "修改安全設定" 或 Shizuku 權限將其重新開啟)
* `修復` 3-Stove Agent 在連線完成前斷開, 瀏覽壓縮檔時提前返回, 中止打包或呼叫外掛的操作恰在連線時被取消後, 宿主與外掛的連線一直不釋放的問題
* `修復` 3-Stove Agent 外掛設定的指令碼目錄不符合要求時首次連線只提示逾時而不說明原因, 以及呼叫 AI 外掛的指令碼與 3-Stove Agent 任務在外掛連不上時要等滿整個請求逾時才失敗的問題 (現在立即給出原因, ai.agent.status 也說明未能連線的原因) _[`issue #589`](https://github.com/SuperMonster003/AutoJs6/issues/589)_
* `修復` 打包應用時 APK Builder 外掛處理程序被系統暫停後打包對話方塊一直停住且沒有提示, 以及在簽名步驟取消後按打包失敗處理的問題 (需要 APK Builder Template 外掛 1.3.0 或更高版本)
* `修復` 程式碼編輯器使用 Ace 引擎時, 引擎回應緩慢導致儲存或執行的仍是修改前的文字, 以及執行期間更新 Ace Editor 外掛後每次開啟檔案都載入兩次引擎並閃現白色畫面的問題
* `修復` Android 7.x 上程式碼編輯器使用 JsDroidEditor 引擎時點按文字區不彈出軟鍵盤, 以及儲存指令碼報 fchmod EPERM 且無法另存新檔至外部儲存空間的問題
* `修復` 程式碼編輯器中有大段未儲存的修改時, 切換到背景或開啟日誌頁等其他頁面後應用程式崩潰的問題
* `修復` 程式碼編輯器使用 JsDroidEditor 引擎時 "格式化程式碼" 總是提示失敗, 以及格式化會拆開數字分隔符號, BigInt 字面值與類別私有成員導致語法錯誤的問題 (現在格式化失敗時說明原因, 程式碼保持原樣)
* `修復` 日誌頁的 "複製" 在日誌較多時介面卡頓, 部分裝置上沒有複製任何內容的問題 (現在複製剪貼簿能容納的最近部分並提示條數, 也可改為分享或匯出為檔案)
* `修復` Android 17 或以上版本開啟服務端模式時開關立即自行關閉, 區域網路探索啟動失敗時服務端模式無法開啟, 以及切換網路後顯示的位址不更新的問題 (缺少 "本機網路" 權限時現在彈出說明, 無法開啟時說明原因) _[`issue #600`](https://github.com/SuperMonster003/AutoJs6/issues/600)_
* `修復` 與 VSCode 或 JetBrains 外掛之間傳輸較大的資料時誤判對方失去回應而中斷連線, 透過 VSCode 外掛執行時未填寫 packageName 等的專案無法執行, 以及執行結束後 runtime 無法被回收的問題 (解壓縮專案失敗的原因現在顯示在 VSCode 的輸出中) _[`issue #597`](https://github.com/SuperMonster003/AutoJs6/issues/597)_
* `修復` 多語言介面部分文案誤譯與缺少翻譯的問題
* `修復` 文件源設為 "線上文件" 時, 開啟首頁以外的文件頁面顯示 404 的問題
* `修復` Android 7.0 上線上文件無法載入, 以及指令碼存取 github.io 與 autojs6.com 的 HTTPS 網址時證書校驗失敗的問題
* `修復` project.json 中用 hideLogs, hideSplash 等寫的啟動選項在打包出的應用中與設定相反, 且每儲存一次專案配置值就反轉一次的問題; 已被反轉的值不會自動改回, 請核對一次, 或改用 logsVisible 等寫法 _[`issue #596`](https://github.com/SuperMonster003/AutoJs6/issues/596)_
* `修復` project.json 存在無法自動修復的格式錯誤時, 用部分鍵名, 單引號, 轉義, 未加引號的值, 註解或多餘逗號寫的選項被忽略而按預設值處理, 以及 node, bun 或 agent 中的同名鍵被誤當作專案配置讀取的問題 (參閱 專案文件 > [鍵名與讀取規則](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e9%94%ae%e5%90%8d%e4%b8%8e%e8%af%bb%e5%8f%96%e8%a7%84%e5%88%99))
* `修復` 在專案配置頁儲存後, 檔案管理器回到專案的上層目錄時, 該專案資料夾顯示為未知類型的檔案 (問號圖示, 顯示大小, 沒有執行與編輯按鈕) 的問題
* `修復` 切換介面語言後檔案管理器選單中外掛提供的動作仍顯示原來語言的名稱, 以及外掛清單重新整理期間點按這些動作不執行的問題
* `修復` 檔案管理器中用 "複製到" 將目錄複製到其本身或其子目錄中時會不斷巢狀複製的問題 (現在會提示無法這樣複製或移動)
* `修復` 檔案管理器與外掛中心多選期間, 從底部彈出的提示蓋住多選工具列而無法點按工具列按鈕的問題
* `修復` 檔案管理器返回先前的目錄, 進入或退出分割畫面或頁面重建後清單捲動位置偏移, 以及收合的分類重新展開的問題
* `修復` 在檔案管理器, 程式碼編輯器等處選擇使用 Shizuku 後, 在授權對話方塊中拒絕時沒有任何說明, 以及拒絕且不再詢問後再次選擇沒有任何反應的問題
* `修復` 檔案管理器以 Shizuku 或 Root 讀取 Android/data 等受限目錄失敗時, 頁面只建議改用 Shizuku 或 Root 而不顯示失敗原因的問題
* `修復` 一個輸入框的游標與選取控點依主題色著色後, 之後開啟的其他輸入框 (如指令碼介面的輸入框) 的游標與選取控點也變為該顏色的問題 (Android 10 及以上)
* `修復` 打包應用的 project.json 未包含前臺服務, 螢幕捕獲或開機啟動所需的權限時, 開啟 "前臺服務" 即崩潰, 截圖授權同意後才失敗, 或開機不執行且沒有提示的問題 (現在打包時始終保留這些權限, 缺少時直接說明原因; 已打包的應用需用 APK Builder Template 外掛 1.3.0 或更高版本重新打包) _[`issue #594`](https://github.com/SuperMonster003/AutoJs6/issues/594)_
* `修復` 打包應用在 Android 11 或以上版本看不到其他應用程式, app.launch / launchApp 對已安裝的應用程式傳回 false, 以及 app.launchApp 遇到同名的多個應用程式時不啟動有啟動入口的那個的問題 (已打包的應用需用 APK Builder Template 外掛 1.3.0 或更高版本重新打包) (參閱 專案文件 > [app.launchApp](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=app-launchapp-appname))
* `修復` 打包應用的無障礙服務未開啟時提示選擇 AutoJs6 而不是打包應用自己, 不讀取 useFeatures 導致無法使用 continuation, 以及開啟 "啟動需要共用儲存空間存取" 時一彈出儲存授權就閃退的問題 (已打包的應用需用 APK Builder Template 外掛 1.3.0 或更高版本重新打包) (參閱 專案文件 > [auto.waitFor](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-waitfor))
* `最佳化` 執行時載入 dex / jar / aar 後首次存取 Java 套件與類別, 以及首次建立 JavaAdapter 等執行時產生的 Java 類別物件的耗時明顯降低
* `最佳化` 螢幕捕獲工作階段在 AutoJs6 處理程序內共用: 指令碼, 子指令碼, Node.js 及 Bun 指令碼, 網頁與 MCP Server 等的截圖共用一次授權, 不再相互中斷, images.getScreenCaptureOptions 可得知是否共用及參與者數 (可在設定中關閉) (入口: 設定 > 指令碼執行 > 螢幕捕獲工作階段共用)
* `最佳化` 多個指令碼共用螢幕捕獲工作階段時同一時間只允許一個螢幕錄製, 其他指令碼開始錄製時報錯並註明正在錄製的一方, 錄製期間其他指令碼的 captureScreen 傳回錄製中的畫面
* `最佳化` images.captureScreen 更快: 畫面靜止時幾乎立即傳回最新一幀, 多個指令碼同時截圖時不再排隊, 取不到新畫面時 (如螢幕關閉) 更快傳回上一張截圖; Node.js 及 Bun 指令碼的截圖同樣適用
* `最佳化` images.captureScreen 自動申請螢幕捕獲被拒絕或逾時後, 同一次執行中不再反覆彈出授權視窗, 而是拋出寫明原因的異常 (明確呼叫 images.requestScreenCapture 可重新申請) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `最佳化` 專案主指令碼不在專案根目錄時, 主指令碼中以相對路徑 require 的模組先在專案根目錄下尋找, 找不到時再到主指令碼所在目錄下尋找
* `最佳化` app.launch / launchPackage / launchApp 啟動失敗或可能被系統攔截時在主控台輸出警告, 說明原因與處理方法 (如缺少 "顯示在其他應用上層" 權限), 傳回值不變 (參閱 專案文件 > [啟動失敗或介面未開啟](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=%e5%90%af%e5%8a%a8%e5%a4%b1%e8%b4%a5%e6%88%96%e7%95%8c%e9%9d%a2%e6%9c%aa%e6%89%93%e5%bc%80-launch-failures))
* `最佳化` http 模組的 client.proxy 可寫作 "host:port", "socks5://host:port", "direct" 等字串, 請求選項增加僅對目前請求生效的 proxy, 取值有誤時錯誤訊息列出可用寫法 (參閱 專案文件 > [HttpRequestBuilderOptions](https://supermonster003.github.io/AutoJs6-Documentation/#/httpRequestBuilderOptionsType?id=p-proxy))
* `最佳化` gallery.convert 的 targetBytes 與 quality 選項可用於 PNG 輸出, 得到有損壓縮的 PNG (需要 3-Maple Image 3.5.0 或以上版本)
* `最佳化` 外掛下載更可靠: 無法連線 raw.githubusercontent.com 時改從 jsDelivr 鏡像取得外掛清單, 下載中斷時自動重試並從中斷處續傳, 仍失敗時顯示失敗詳情, 可複製下載連結或改用瀏覽器, 系統下載管理器下載
* `最佳化` 外掛中心的安裝與更新改為在背景下載, 進度顯示在列表項中, 可同時下載多個外掛, 離開外掛中心不中斷; 安裝前核對安裝包的大小, 套件名稱, 版本與簽章, 安裝包經驗證後保留, 取消或失敗後再次安裝無需重新下載
* `最佳化` 外掛中心列表項更緊湊: 右側固定顯示主操作 (安裝按鈕或啟用開關) 與 "更多" 兩個按鈕, 外掛標題以顏色表示新安裝, 啟用失敗與已停用等狀態, 點按列表項其他位置即可檢視詳情
* `最佳化` 外掛中心中本機已安裝但未被外掛索引收錄的舊版 SDK 外掛 (如 Auto.js Pro 時期的外掛), 描述位置顯示 "[ 舊版 SDK 插件 ]", 不再顯示 "[ 未知描述 ]"
* `最佳化` 外掛中心的外掛設定頁調整: 沒有啟動器入口的外掛無法開啟 "顯示啟動器圖示", "隱藏外掛" 改為 "顯示外掛" 開關, 分組順序調整, 3-Adapt A11y 的 "進階保護" 僅在 Android 17 或以上版本顯示
* `最佳化` 外掛使用說明頁面可分別複製內容, Markdown 或所選程式碼區塊, 發行歷史頁面以外掛名稱為副標題, 離線時顯示外掛內建的發行歷史
* `最佳化` TypeScript Engine 外掛拒絕編譯時 (如系統 WebView 版本過低), 主控台首行與 toast 顯示外掛給出的原因, 不再一律提示 TypeScript 編譯外掛不可用
* `最佳化` 外掛安裝精靈的外掛描述開關預設開啟並記住選擇, 在任何預設設定下均可勾選其他外掛, 手動調整後顯示 "自訂"
* `最佳化` 外掛中心選單與外掛安裝精靈增加 "從 6.7 升級至 6.8" 選項, 用於開啟專案文件中的升級說明 (改由外掛提供的功能與對應外掛, 常見錯誤訊息的含義, 外掛安裝失敗的處理方法等)
* `最佳化` 程式碼生成模型與編輯器字型下載中斷時自動重試並從中斷處續傳, 一個下載網址失敗時改用下一個
* `最佳化` 對話方塊中沒有專門指定顏色的按鈕, 核取方塊, 選項按鈕, 輸入框與連結跟隨主題色 (此前固定為藍色), 並依對話方塊背景自動調整以確保看得清楚 (指令碼以 dialogs 模組建立的對話方塊不變)
* `最佳化` 設定頁面增加 "開發者" 分類, 顯示原先隱藏的 "開發者選項" 入口; 開發者選項重新分類, "AI 服務設定" 與 "郵件設定" 改在 3-Stone AI 與 3-Stamp Mail 外掛自身的介面中設定, "GitHub Token" 移至 外掛中心設定 > 線上外掛來源
* `最佳化` "關於" 頁面的 "問題反饋" 按鈕改為 "GitHub 專案" (開啟專案首頁); "關於應用與開發者" 設定的長按說明移除 "加入群組" 按鈕, 該說明與 "文件源" 設定的長按說明註明 AutoJs6 已停止維護
* `最佳化` "關於" 頁面的 "許可資訊" 清單補全 AutoJs6 實際使用的開源程式庫及其授權 (原有 21 項, 新增 43 項)
* `最佳化` 無障礙受限設定可透過 Shizuku 或 Root 自動解除, 無障礙服務管理器只在確認受限時醒目顯示, 無法解除時提供手動處理方法
* `最佳化` auto(mode) (如 auto("fast")) 與 auto() 一樣確保無障礙服務已啟用, 未啟用且無法自動啟用時開啟無障礙設定並停止指令碼 (參閱 專案文件 > [auto](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-mode))
* `最佳化` 日誌頁的日誌在應用程式重新啟動或被系統結束後仍可檢視, 頁面重建後保留捲動位置與文字大小, 長按日誌條目可多選並複製或分享
* `最佳化` 日誌中 "runtime 未被回收" 警告註明記憶體診斷頁的位置, 點按即可開啟
* `最佳化` 客戶端模式與服務端模式識別 AutoJs6 JetBrains 外掛 (用於 IntelliJ IDEA, WebStorm 等), 提示與管理器顯示 IDE 名稱與版本, 並向 IDE 回報指令碼的開始與結束, 可用 IDE 的停止按鈕停止指令碼
* `最佳化` 打包應用的專案或輸出位置在共用儲存空間中而 AutoJs6 未取得 "所有檔案存取權" 時, 彈出說明對話方塊並可直接授權
* `最佳化` "打包應用" 頁面的簽名方案只選 "V1" 時, 打包失敗對話方塊說明原因 (只有 V1 簽名的應用程式無法在 Android 11 或以上版本安裝) 並提示改選包含 V2 的方案
* `最佳化` 打包應用不再宣告 AutoJs6 自身的頁面與入口 (主頁, 設定, 編輯器, 外掛中心, 桌面小工具, Tasker 外掛等), app.startActivity 等只能開啟打包應用自己的設定頁與日誌頁, 佈局分析不再提供 "生成程式碼"
* `最佳化` 打包應用不再內建 DEX 編譯器, 專案內的 jar 與 aar 在打包時預先轉換為 DEX; 執行時才取得的 jar 需在 "打包應用" 頁面勾選 "執行時 DEX 編譯" 選項
* `最佳化` 打包應用不再包含只供 AutoJs6 使用的介面, 伴生包, 檔案管理器, 外掛中心, 打包與編譯程式碼及相關的程式庫, 也不再包含 Python, Lua, QuickJS, AutoJs4, Java 與 Kotlin Runtime 外掛的用戶端程式碼, 連同不再內建 DEX 編譯器合計約小 17 MB; 指令碼用到這些功能或程式庫時, 錯誤訊息說明它們只能在 AutoJs6 中使用 (參閱 專案文件 > [打包應用中沒有的 AutoJs6 頁面與類別](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb)) (參閱 專案文件 > [打包應用不包含的程式庫](https://supermonster003.github.io/AutoJs6-Documentation/#/scriptingJava?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%8d%e5%8c%85%e5%90%ab%e7%9a%84%e5%ba%93))
* `最佳化` 打包應用中 camera, gallery, terminal, yolo, installer, plugins.tools, 以及 alarms, video, audio, files.batchRename 與 ai.agent 需要外掛的部分無法使用: 狀態查詢傳回無法使用, 其餘呼叫拋出代碼為 PACKAGED_APP_UNAVAILABLE 的錯誤 (alarms.system, video.record 與 audio.record 照常可用) (參閱 專案文件 > [打包應用中沒有的 AutoJs6 頁面與類別](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb))
* `最佳化` 專案配置頁移除不起作用的 "穩定模式" 核取方塊, 範例程式碼中 "布局" 下 3 個專案的 project.json 改用規範鍵名 (by [X-SCI-TECH](https://github.com/X-SCI-TECH)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_ _[`pr #599`](https://github.com/SuperMonster003/AutoJs6/pull/599)_
* `最佳化` 專案配置頁增加更多可直接編輯的項目 (專案類型, 執行配置, 啟動頁標語及預設收合的 "打包選項"), 選單增加 "編輯 project.json", 從編輯器返回時頁面重新讀取檔案
* `最佳化` 專案配置頁與打包頁儲存 project.json 時保留頁面未涉及的鍵及其原有位置, abis 中寫 arm64 時識別為 arm64-v8a
* `最佳化` 預設指令碼工作目錄在已取得儲存空間權限時自動建立, 不再顯示 "目錄不存在"; 未取得權限時檔案管理器說明所需權限並提供 "授予權限" 按鈕
* `最佳化` 檔案管理器的 "目錄存取權限" 對話方塊改為帶圖示的選項清單, 每項附用途說明與狀態, 無法使用的選項以灰色顯示並說明原因
* `最佳化` 檔案管理器的路徑選單重新排列: 按鈕分兩列並精簡文字, Android/data 等收入預設收合的 "更多", 開啟對話方塊或設定頁時選單保持開啟, 在寬螢幕裝置上顯示在路徑列末端
* `最佳化` 檔案管理器頂部路徑列長按任一段即可複製從根目錄到該段的完整路徑
* `最佳化` 檔案管理器的 "編輯備份" 更名為 "特權編輯備份" 並說明用途 (用 Shizuku / Root 編輯前自動儲存的副本), 未取得授權時該項以灰色顯示並註明原因
* `最佳化` 檔案管理器的項目按鈕調整: 點按安裝包, 圖片與影音檔案時顯示資訊, 檢視與播放改用項目上的按鈕, 圖片項目增加 "編輯", 專案資料夾項目增加 "執行" 與 "編輯", 檔案項目不再顯示外掛圖示
* `最佳化` 檔案管理器中外掛提供的動作或壓縮檔操作失敗時, 提示改用介面語言並說明原因與處理方法, 不再顯示英文的內部錯誤訊息; 壓縮檔中的資料夾無法讀取時可直接重新開啟壓縮檔
* `最佳化` 部分依賴或本地庫版本調整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v681)_

##### 更多發行歷史可參閱

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-zh-Hant-TW.md)

******

### <a id="project-compilation-and-build"></a>專案編譯構建

******

在 Android Studio 中開啟本儲存庫，並依 version.properties 設定 Android SDK/NDK；GitHub Actions 使用 JDK 21。

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

本機 Release 簽章可透過儲存庫根目錄的 sign.properties 設定（此檔案已被 Git 忽略）；缺少此檔案時本機 Release 建置不會簽章。請勿提交簽章金鑰或密碼。

Android CI 會執行應用程式與模組測試、建置檢查及 API 35 模擬器 URI/Intent 測試。發布前請確認 [GitHub Actions](https://github.com/JimsZack/systemhelper/actions) 全部通過。

******

### 貢獻參與

******

貢獻者列表僅統計本儲存庫。請在 [GitHub Contributors](https://github.com/JimsZack/systemhelper/graphs/contributors) 或 [Pull Requests](https://github.com/JimsZack/systemhelper/pulls) 查看。