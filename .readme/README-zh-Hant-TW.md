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

應用程式文件位於儲存庫內 app/src/main/assets-app/doc/ 目錄並隨版本持續更新；上游 AutoJs6 文件的歷史淵源見 docs/upstream/。

* [應用文件](https://github.com/JimsZack/systemhelper/tree/master/app/src/main/assets-app/doc)
* [疑難解答](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md)
* [專案編譯構建](#project-compilation-and-build)

******

### 發行歷史

******

# v6.9.2

###### 2026/12/10 - SystemHelper 6.9.2

* `新增` 更換為 SystemHelper 原創的盾牌與加號啟動器圖示.
* `最佳化` 產生的多語言 README 現區分上游手冊與獨立維護的 VSCode 擴充功能, 說明外掛程式中心清單指向外部分發套件, 並提供 SystemHelper 建置步驟.
* `最佳化` 版本化協定快照現封存於 docs/upstream-protocol/, 並保留來源與授權聲明.
* `最佳化` 部分依賴或本地庫版本調整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v692)_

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