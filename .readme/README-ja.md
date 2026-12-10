<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <img src="https://s1.imagehub.cc/images/2023/03/07/af8ed087c9d354b9ab6142aae7bbafb6.png" alt="autojs6-banner_800×224" border="0" width="704" />
  </p>

  <p>アクセシビリティサービスをサポートする Android プラットフォーム用の JavaScript 自動化ツール</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6/commit/99a1d8490fac5b6d55f6f183db59ad833a2064ed"><img alt="Created" src="https://img.shields.io/date/1636632233?color=2e7d32&label=Created"/></a>
    <br>
    <a href="https://developer.android.com/studio/archive"><img alt="Android Studio" src="https://img.shields.io/badge/Android%20Studio-2023.3+-B64FC8"/></a>
    <a href="https://www.jetbrains.com/idea/download/other.html"><img alt="IntelliJ IDEA" src="https://img.shields.io/badge/IntelliJ%20IDEA-2023.3+-EE4677"/></a>
    <br>
    <a href="https://github.com/mozilla/rhino"><img alt="Rhino" src="https://img.shields.io/badge/Rhino-2.0.0--SNAPSHOT-795548"/></a>
    <a href="https://www.jetbrains.com/?from=AutoJs6"><img alt="JetBrains supporter" src="https://img.shields.io/badge/Supporter-JetBrains-AA2786"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 言語

******

現在の README.md ファイルは以下の言語に対応しています:

 - [简体中文 [zh-Hans]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hans.md)
 - [繁體中文 (香港) [zh-Hant-HK]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-HK.md)
 - [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-TW.md)
 - [English [en]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-en.md)
 - [Français [fr]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-fr.md)
 - [Español [es]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-es.md)
 - 日本語 [ja] # 現在
 - [한국어 [ko]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ko.md)
 - [Русский [ru]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ru.md)
 - [العربية [ar]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ar.md)

******

### 紹介

******

[Auto.js](https://github.com/hyb1996/Auto.js) は Android プラットフォーム用の [アクセシビリティサービス](https://developer.android.com/guide/topics/ui/accessibility/service?hl=zh-cn) をサポートする JavaScript 自動化ツールです.

Auto.js は [hyb1996](https://github.com/hyb1996) によって `2017/01/27` に初めてリリースされ, `2020/03/13` にメンテナンスを停止しました. 最終バージョンの名前は `4.1.1 Alpha2` で, ビルドバージョンは `461` です.

AutoJs6 は `2021/12/01` に Auto.js 最終プロジェクトを基に二次開発され, 引き続きオープンソースとして無料で提供されています.

AutoJs6 は `2026/12/02` にメンテナンスの永久終了を発表しました ([#603](https://github.com/SuperMonster003/AutoJs6/issues/603)). 最終バージョンの名前は `6.8.1` です. ソースコード, ドキュメント, 過去の議論は GitHub に残り, リポジトリは `2026/12` に読み取り専用としてアーカイブされます. ドメイン autojs6.com は `2027/03/23` の期限切れ後は本プロジェクトのものではなくなり, 旧バージョン内のオンラインドキュメントと短縮リンクはその時点で無効になるため, GitHub 上のアドレスを使用してください (ドキュメント: [supermonster003.github.io/AutoJs6-Documentation](https://supermonster003.github.io/AutoJs6-Documentation/)). MPL-2.0 ライセンスが認める範囲で, 本プロジェクトを自由にフォークしてください.

以下の表には, Auto.js に関連するプロジェクトの一部が記載されています:

| <span style="word-break:keep-all;white-space:nowrap">プロジェクト</span> | <span style="word-break:keep-all;white-space:nowrap">アプリ名</span> | <span style="word-break:keep-all;white-space:nowrap">主要開発者</span> | <span style="word-break:keep-all;white-space:nowrap">作成日</span> | <span style="word-break:keep-all;white-space:nowrap">最終アクティブ</span> | <span style="word-break:keep-all;white-space:nowrap">アクティブメンテナンス期間 (年)</span> |
|:------:|:------:|:------:|:------:|:------:|:------:|
| <span style="word-break:keep-all;white-space:nowrap">[AutoJs6](https://github.com/SuperMonster003/AutoJs6)</span> | <span style="word-break:keep-all;white-space:nowrap">[AutoJs6](https://github.com/SuperMonster003/AutoJs6/blob/a8ce1b9acb541e9736c33134be3194c3148a15a3/common/src/main/res/values/strings.xml#L27)</span> | <span style="word-break:keep-all;white-space:nowrap">[SuperMonster003](https://github.com/SuperMonster003)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2021/12/01`](https://github.com/SuperMonster003/AutoJs6/commit/99a1d8490fac5b6d55f6f183db59ad833a2064ed)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2026/12/05`](https://github.com/SuperMonster003/AutoJs6/releases/tag/v6.8.1)</span> | <span style="word-break:keep-all;white-space:nowrap">5.01</span> |
| <span style="word-break:keep-all;white-space:nowrap">[AutoX](https://github.com/aiselp/AutoX)</span> | <span style="white-space:pre">[Autox.js&#160;v7](https://github.com/aiselp/AutoX/blob/484491fd5fe12b8203d0b09c181eb0f471c0ea9f/app/build.gradle.kts#L124)</span> | <span style="word-break:keep-all;white-space:nowrap">[aiselp](https://github.com/aiselp)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2024/04/21`](https://github.com/aiselp/AutoX/commit/c76e80b0d049947b0f3ac49ada2d16d0b10c2800)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2026/10/09`](https://github.com/aiselp/AutoX/commit/54d2638fec07c0bd79663e286e8e426a6e28511e)</span> | <span style="word-break:keep-all;white-space:nowrap">2.47</span> |
| <span style="word-break:keep-all;white-space:nowrap">[Autoxjs_v6_ozobi](https://github.com/ozobiozobi/Autoxjs_v6_ozobi)</span> | <span style="white-space:pre">[Autox.js&#160;v6_ozobi](https://github.com/ozobiozobi/Autoxjs_v6_ozobi/blob/a651d02246e09cfbbfa87e6eaccf900fab/app/build.gradle.kts#L143)</span> | <span style="word-break:keep-all;white-space:nowrap">[ozobiozobi](https://github.com/ozobiozobi)</span> | <span style="word-break:keep-all;white-space:nowrap">`2024/10/01`</span> | <span style="word-break:keep-all;white-space:nowrap">[`2026/04/16`](https://github.com/ozobiozobi/Autoxjs_v6_ozobi/commit/e8563000af8068f07f821a4a8b23d4457167c1ab)</span> | <span style="word-break:keep-all;white-space:nowrap">1.54</span> |
| <span style="word-break:keep-all;white-space:nowrap">[AutoJs4](https://github.com/SuperMonster003/AutoJs4)</span> | <span style="word-break:keep-all;white-space:nowrap">[AutoJs4](https://github.com/SuperMonster003/AutoJs4/blob/a6b952704b8305aed1bb6265f40acb3598ac80df/app/src/main/res/values/strings.xml#L2)</span> | <span style="word-break:keep-all;white-space:nowrap">[SuperMonster003](https://github.com/SuperMonster003)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2023/04/11`](https://github.com/SuperMonster003/AutoJs4/commit/8de11699b608be1c1f49f0f10e2e2826f8c77978)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2026/03/15`](https://github.com/SuperMonster003/AutoJs4/commit/3fb08269198ebd49a880ab3ca2621383eaa10443)</span> | <span style="word-break:keep-all;white-space:nowrap">2.93</span> |
| <span style="word-break:keep-all;white-space:nowrap">[AutoX](https://github.com/autox-community/AutoX)</span> | <span style="white-space:pre">[Autox.js&#160;v6](https://github.com/autox-community/AutoX/blob/8b6776cff8b0fca4be4a52719b7d7d07c0a058f3/app/build.gradle#L130)</span> | <span style="word-break:keep-all;white-space:nowrap">[autox-community](https://github.com/autox-community)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2025/03/30`](https://github.com/autox-community/AutoX/commit/696181012293d6fc6c6d6333b80bc5be6c2b442d)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2025/11/29`](https://github.com/autox-community/AutoX/commit/4dca21b4af5e17e3f6c372d8b74d9700a3c8fa5a)</span> | <span style="word-break:keep-all;white-space:nowrap">0.67</span> |
| <span style="word-break:keep-all;white-space:nowrap">[Auto.js](https://github.com/TonyJiangWJ/Auto.js)</span> | <span style="word-break:keep-all;white-space:nowrap">[Auto.js&#160;M](https://github.com/TonyJiangWJ/Auto.js/blob/268ec8895bbfa28fc7715154eb15b1c1eaaefd14/app/src/main/res/values/strings.xml#L2)</span> | <span style="word-break:keep-all;white-space:nowrap">[TonyJiangWJ](https://github.com/TonyJiangWJ)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2019/11/21`](https://github.com/TonyJiangWJ/Auto.js/commit/dbd71b8c0ab0737b2666f2cc1dc5ecd3c82f83fd)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2025/08/22`](https://github.com/TonyJiangWJ/Auto.js/commit/2fd2cd000e5d9dff2f584ecbb3bf6980bbcba64b)</span> | <span style="word-break:keep-all;white-space:nowrap">5.76</span> |
| <span style="word-break:keep-all;white-space:nowrap">[AutoX](https://github.com/kkevsekk1/AutoX)</span> | <span style="white-space:pre">[Autox.js](https://github.com/kkevsekk1/AutoX/blob/8143e4ed893d4af05d22aa791b83a962f9959873/app/src/main/res/values/strings.xml#L2)</span> | <span style="word-break:keep-all;white-space:nowrap">[kkevsekk1](https://github.com/kkevsekk1)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2020/07/24`](https://github.com/aiselp/AutoX/commit/3f99d7a3457aaa7eb733a30a0c8ba487d352ebf1)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2024/11/14`](https://github.com/aiselp/AutoX/commit/e71906d87e33f7ae932bb81622bbce84d6372b7a)</span> | <span style="word-break:keep-all;white-space:nowrap">4.31</span> |
| <span style="word-break:keep-all;white-space:nowrap">[AutoX](https://github.com/kkevsekk1/AutoX)</span> | <span style="white-space:pre">[Autox.js&#160;v6](https://github.com/kkevsekk1/AutoX/blob/8b6776cff8b0fca4be4a52719b7d7d07c0a058f3/app/build.gradle#L130)</span> | <span style="word-break:keep-all;white-space:nowrap">[wilinz](https://github.com/wilinz) / [aiselp](https://github.com/aiselp)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2022/05/26`](https://github.com/aiselp/AutoX/commit/a8c3ebf26d1c5bf0f912b10889efce24261c52ac)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2024/06/27`](https://github.com/aiselp/AutoX/commit/015f4f3278ebcb7da6604b41ec0dc69505423e75)</span> | <span style="word-break:keep-all;white-space:nowrap">2.09</span> |
| <span style="word-break:keep-all;white-space:nowrap">[autojs4](https://github.com/blackcd318/autojs4)</span> | <span style="word-break:keep-all;white-space:nowrap">Auto.js</span> | <span style="word-break:keep-all;white-space:nowrap">[blackcd318](https://github.com/blackcd318)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2021/12/15`](https://github.com/blackcd318/autojs4/commit/64828428dac44f66360b107be177e177b7e449fa)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2023/07/31`](https://github.com/blackcd318/autojs4/commit/fabfb0bab6c95166afabe9ed56cf7912b34b3a68)</span> | <span style="word-break:keep-all;white-space:nowrap">1.62</span> |
| <span style="word-break:keep-all;white-space:nowrap">[openautojs](https://github.com/openautojs/openautojs)</span> | <span style="white-space:pre">[OpenAuto.js](https://github.com/openautojs/openautojs/blob/a11feaad025154de9b453ba70b49e94a6ca8b48a/app/src/main/res-i18n/values/strings.xml#L2)</span> | <span style="word-break:keep-all;white-space:nowrap">[openautojs](https://github.com/openautojs)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2023/02/17`](https://github.com/openautojs/openautojs/commit/29adb5d1953a56c825decff30fc20de831092f38)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2023/04/16`](https://github.com/openautojs/openautojs/commit/f23289d25edbcb1b1b73248006a46462d437f826)</span> | <span style="word-break:keep-all;white-space:nowrap">0.16</span> |
| <span style="word-break:keep-all;white-space:nowrap">[Auto.js Pro 9](https://pro.autojs.org/)</span> | <span style="word-break:keep-all;white-space:nowrap">AutoJsPro</span> | <span style="word-break:keep-all;white-space:nowrap">[hyb1996](https://github.com/hyb1996)</span> | <span style="word-break:keep-all;white-space:nowrap">`2021/03/28`</span> | <span style="word-break:keep-all;white-space:nowrap">`2023/02/09`</span> | <span style="word-break:keep-all;white-space:nowrap">1.87</span> |
| <span style="word-break:keep-all;white-space:nowrap">Auto.js Pro 8</span> | <span style="word-break:keep-all;white-space:nowrap">AutoJsPro</span> | <span style="word-break:keep-all;white-space:nowrap">[hyb1996](https://github.com/hyb1996)</span> | <span style="word-break:keep-all;white-space:nowrap">`2019/10/13`</span> | <span style="word-break:keep-all;white-space:nowrap">`2021/07/24`</span> | <span style="word-break:keep-all;white-space:nowrap">1.78</span> |
| <span style="word-break:keep-all;white-space:nowrap">[Auto.js](https://github.com/hyb1996/Auto.js)</span> | <span style="word-break:keep-all;white-space:nowrap">[Auto.js](https://github.com/SuperMonster003/AutoJs6/blob/ab2ad906e767f188c70c33e22224104b5c2c0135/app/src/main/res/values/strings.xml#L2)</span> | <span style="word-break:keep-all;white-space:nowrap">[hyb1996](https://github.com/hyb1996)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2017/01/27`](https://github.com/SuperMonster003/AutoJs6/commit/307dbe8859692c48f1d3594d99077c0a2638bb39)</span> | <span style="word-break:keep-all;white-space:nowrap">[`2020/03/13`](https://github.com/SuperMonster003/AutoJs6/commit/483c6492b7fa8aaf3f29544fbb9b55c46c3dc9e0)</span> | <span style="word-break:keep-all;white-space:nowrap">3.13</span> |
| <span style="word-break:keep-all;white-space:nowrap">Auto.js Pro 7</span> | <span style="word-break:keep-all;white-space:nowrap">Auto.js</span> | <span style="word-break:keep-all;white-space:nowrap">[hyb1996](https://github.com/hyb1996)</span> | <span style="word-break:keep-all;white-space:nowrap">`2019/03/13`</span> | <span style="word-break:keep-all;white-space:nowrap">`2019/07/08`</span> | <span style="word-break:keep-all;white-space:nowrap">0.32</span> |

データは 2026 年 10 月 9 日 に更新されました.

データ項目は `最終アクティブ` の降順で並べ替えられます.

表の日付は推定値であり, 実際とは異なる場合があります.

表の Auto.js Pro 7/8/9 は有料バージョンです. その他は無料のオープンソースバージョンです.

******

### 関連プロジェクト

******

[AutoJs4](https://github.com/SuperMonster003/AutoJs4) は Auto.js の最終オープンソース版 `4.1.1 Alpha2` のクローンプロジェクトで, 元のソースコードを保存し, 新しい Android で正常にビルドおよび実行できるように必要な更新のみを行っています.

AutoJs4 は AutoJs6 の動作基準でもあります. 一部の特定の場合を除き, AutoJs4 で正常に動作するスクリプトは AutoJs6 でも正常に動作し, 効果と結果が完全に一致する必要があります.

[AutoJs4-Documentation](https://github.com/SuperMonster003/AutoJs4-Documentation) と [AutoJs6-Documentation](https://github.com/SuperMonster003/AutoJs6-Documentation) の関係も同様で, 前者は Auto.js `4.1.0` ドキュメントの最終ソースを保存し, 後者の参照基準となります.

以下の表はこれらのプロジェクトと相互の関係を示しており, 直接ジャンプできます:

| <span style="word-break:keep-all;white-space:nowrap">プロジェクト</span> | <span style="word-break:keep-all;white-space:nowrap">説明</span> | <span style="word-break:keep-all;white-space:nowrap">関連リンク</span> |
|:------:|:------|:------:|
| <span style="word-break:keep-all;white-space:nowrap">[AutoJs6](https://github.com/SuperMonster003/AutoJs6)</span> | Android 向け JavaScript 自動化ツール, Auto.js の二次開発プロジェクト (現在のプロジェクト) | <span style="word-break:keep-all;white-space:nowrap">[ドキュメントプロジェクト](https://github.com/SuperMonster003/AutoJs6-Documentation) / [オンラインで読む](https://supermonster003.github.io/AutoJs6-Documentation)</span> |
| <span style="word-break:keep-all;white-space:nowrap">[AutoJs4](https://github.com/SuperMonster003/AutoJs4)</span> | Auto.js `4.1.1 Alpha2` のクローンプロジェクト, 元のソースコードを保存し AutoJs6 の動作基準となる | <span style="word-break:keep-all;white-space:nowrap">[ドキュメントプロジェクト](https://github.com/SuperMonster003/AutoJs4-Documentation)</span> |
| <span style="word-break:keep-all;white-space:nowrap">[AutoJs6-Documentation](https://github.com/SuperMonster003/AutoJs6-Documentation)</span> | AutoJs6 アプリケーションドキュメント, オンラインサイトとオフラインドキュメントプラグインは同じコンテンツソースを共有 | <span style="word-break:keep-all;white-space:nowrap">[アプリケーションプロジェクト](https://github.com/SuperMonster003/AutoJs6) / [オンラインで読む](https://supermonster003.github.io/AutoJs6-Documentation)</span> |
| <span style="word-break:keep-all;white-space:nowrap">[AutoJs4-Documentation](https://github.com/SuperMonster003/AutoJs4-Documentation)</span> | Auto.js `4.1.0` ドキュメントのクローンプロジェクト, 元のドキュメントを保存し AutoJs6 ドキュメントの参照基準となる | <span style="word-break:keep-all;white-space:nowrap">[アプリケーションプロジェクト](https://github.com/SuperMonster003/AutoJs4)</span> |
| <span style="word-break:keep-all;white-space:nowrap">[AutoJs6-Plugin-AutoJs4-Runtime](https://github.com/SuperMonster003/AutoJs6-Plugin-AutoJs4-Runtime)</span> | AutoJs4 エンジンを内蔵した AutoJs6 プラグイン, オリジナルのエンジンでスクリプトを実行し AutoJs6 と結果を比較 | <span style="word-break:keep-all;white-space:nowrap">[アプリケーションプロジェクト](https://github.com/SuperMonster003/AutoJs6) / [AutoJs4](https://github.com/SuperMonster003/AutoJs4)</span> |

******

### 機能

******

* JavaScript IDEとして使用可能 (コード補完/変数リネーム/コードフォーマッティング)
* 無障害サービスに基づく自動化操作をサポート ([AccessibilityService](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService))
* 浮動ボタンのクイックアクションをサポート (スクリプトの録画および再生/パッケージの表示/レイアウト分析)
* セレクタAPIをサポートし, コントロールのトラバース/情報の取得/コントロール操作を提供 (UiAutomatorに類似: [UiAutomator](https://developer.android.com/training/testing/ui-automator))
* レイアウトインターフェイスの分析をサポート (Android StudioのLayoutInspectorに類似)
* 録画機能および録画再生機能をサポート
* スクリーンショット/スクリーン保存/画像検索/画像マッチングをサポート
* E4X (ECMAScript for XML)の記述インターフェースをサポート ([E4X](https://ja.wikipedia.org/wiki/E4X))
* スクリプトファイルまたはプロジェクトをAPKファイルにパッケージ化する機能をサポート
* ルート権限を使用して機能を拡張 (スクリーンのクリック/スワイプ/録画/Shell)
* Taskerプラグインとして使用可能
* VS Code拡張機能との連携をサポート (AutoJs6-VSCode-Extensionプラグインが必要です: [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension))

プラグインセンターが公式インデックスとインストール済み manifest のページアラインメントを読み取り, 16 KB デバイスで非対応バージョンをインストールまたは有効化する前に警告. [16 KB roadmap](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/page-size-16kb-roadmap.md)

******

### 環境

******

- Androidオペレーティングシステム
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://ja.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] 以上

各バージョンの [リリースページ](https://github.com/SuperMonster003/AutoJs6/releases) には機能が同じ 5 つの APK があり, 違いはファイル名の ABI (同梱されるネイティブライブラリの CPU アーキテクチャ) だけです:

- `arm64-v8a`: 64 ビット ARM デバイス. 近年のほぼすべてのスマートフォンとタブレットが該当します
- `armeabi-v7a`: 32 ビット ARM デバイス. 主に古いスマートフォン, または 32 ビットアプリのみを実行するシステム
- `x86_64` / `x86`: x86 デバイス. 主にパソコン上の Android エミュレータ (x86_64 は 64 ビット, x86 は 32 ビット)
- `universal`: 上記すべての ABI を含み, どのデバイスにもインストールできます. サイズは単一 ABI 版よりわずかに大きいだけです (6.8.0 では約 1.2 MB 増)

迷ったときはファイル名に `universal` を含む APK をダウンロードしてください. すべての APK は署名とバージョンコードが同じなので, 後から相互に上書きインストールできます.

******

### マニュアル

******

* [アプリケーションドキュメント](https://supermonster003.github.io/AutoJs6-Documentation)
* [トラブルシューティング](https://supermonster003.github.io/AutoJs6-Documentation/#/qa)
* [プロジェクトのコンパイルとビルド](#project-compilation-and-build)
* [スクリプト開発アシスト](#script-development-assistance)

******

### 主な変更

******

Auto.js の最終オープンソースバージョン `4.1.1 Alpha2` と比較して, AutoJs6 は以下のアップグレードまたは変更を行いました:

* [Shizuku](https://shizuku.rikka.app/introduction/) 経由でADB特権を取得し, システムAPIを使用可能
* [WebSocket](https://supermonster003.github.io/AutoJs6-Documentation/#/webSocketType)インスタンスの作成, および[WebSocketプロトコル](https://ja.wikipedia.org/wiki/WebSocket)に基づくネットワークリクエストの処理をサポート
* 新モジュール [ [base64](https://supermonster003.github.io/AutoJs6-Documentation/#/base64) / [crypto](https://supermonster003.github.io/AutoJs6-Documentation/#/crypto) / [sqlite](https://supermonster003.github.io/AutoJs6-Documentation/#/sqlite) / [i18n](https://supermonster003.github.io/AutoJs6-Documentation/#/i18n) / [notice](https://supermonster003.github.io/AutoJs6-Documentation/#/notice) / [ocr](https://supermonster003.github.io/AutoJs6-Documentation/#/ocr) / [opencc](https://supermonster003.github.io/AutoJs6-Documentation/#/opencc) / [qrcode](https://supermonster003.github.io/AutoJs6-Documentation/#/qrcode) / [shizuku](https://supermonster003.github.io/AutoJs6-Documentation/#/shizuku) / ... ]
* 多言語対応 [ 西 / 仏 / 露 / 阿 / 日 / 韓 / 英 / 簡中 / 繁中 / ... ]
* テーマカラーの適応 [ グループ化 / ロケーション / 検索 / 履歴 / 明るさとコントラストの自動適応 / ... ]
* ナイトモード対応 [ 設定ページ / ドキュメントページ / レイアウト分析ページ / 浮動ウィンドウ / ... ]
* [VSCodeプラグイン](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension)がクライアント (LAN)とサーバ (LAN/ADB) 接続方法をサポート
* [Rhino](https://github.com/mozilla/rhino/)エンジンが [v1.7.7.2](https://github.com/mozilla/rhino/releases/tag/Rhino1_7_7_2_Release) から [v2.0.0-SNAPSHOT](https://github.com/SuperMonster003/Rhino-For-AutoJs6/blob/master/gradle.properties#L3) (2026 年 12 月 3 日 更新) にアップグレードされました
    * Unicode [コードポイント](https://developer.mozilla.org/ja/docs/Glossary/Code_point)エスケープのサポート [補助平面](https://ja.wikipedia.org/wiki/多言語面#補助平面) 文字
       ```js
       '\u{1D160}'; /* を表します "𝅘𝅥𝅮", 従来の方法: '\uD834\uDD60'. */
       ```
    * [Object.values()](https://developer.mozilla.org/ja/docs/Web/JavaScript/Reference/Global_Objects/Object/values)のサポート
       ```js
       Object.values({name: 'Max', age: 4}); // ['max', 4]
       ```
    * [Array.prototype.includes()](https://developer.mozilla.org/ja/docs/Web/JavaScript/Reference/Global_Objects/Array/includes)のサポート
       ```js
       [10, 20, NaN].includes(20); // true
       ```
    * [BigInt](https://developer.mozilla.org/ja/docs/Web/JavaScript/Reference/Global_Objects/BigInt)のサポート
       ```ts
       typeof 567n === 'bigint'; // true
       ```
    * [テンプレート文字列](https://developer.mozilla.org/ja/docs/Web/JavaScript/Reference/Template_literals)のサポート
       ```js
       `Lucky number: ${(Math.random() * 100).toFixed(0)}`
       ```
    * Rhinoエンジンの[新機能](https://github.com/SuperMonster003/AutoJs6/blob/master/app/src/main/assets-app/doc/RHINO.md)を見る
    * Rhinoエンジンの[互換リスト](https://mozilla.github.io/rhino/compat/engines.html)を見る

******

### リリース履歴

******

# v6.9.1

###### 2026/12/10 - SystemHelper 6.9.1

* `新機能` Plugin Center の設定に File Inspector の組み込みソースを選ぶスイッチを追加. デフォルトではオフ; 有効にすると SystemHelper に同梱された実装を使い, 無効にするとスタンドアロンプラグインへのフォールバックを維持.
* `改善` File Inspector はユーザーが選択した content URI のみを読み取り専用で扱い, 上限付きストリーミングで読み取る. ソースは MPL-2.0 の下で統合し, 上流の出所と通知を NOTICE に保持.
* `改善` 一部の依存関係またはローカルライブラリのバージョン調整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v691)_

# v6.9.0

###### 2026/12/10 - SystemHelper 6.9.0

* `ヒント` SystemHelper 6.9.0 は独自のアプリ識別子で AutoJs6 6.8.1 のソースを引き継ぎます.
* `新機能` Plugin Center の設定に APK Builder Template の組み込みソースを使うスイッチを追加しました. 既定ではオフです; オンにすると SystemHelper に同梱された実装を使い, オフの場合は独立プラグインを引き続き使います.
* `修正` ホストのリリース APK に組み込みテンプレートと既定の署名キーストアを一緒に格納し, CI で両方のアセットを検証します.
* `改善` APK Builder の実装をホストと独立プラグインプロジェクトで共有します; ソース一覧にインデックスの出所と各項目のレビュー状態を記録します.
* `改善` 一部の依存関係またはローカルライブラリのバージョン調整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v690)_

# v6.8.1

###### 2026/12/05 - 最終バージョン, プロジェクトはメンテナンス終了

* `ヒント` AutoJs6 は 2026 年 12 月 2 日にメンテナンスの永久終了を発表, 6.8.1 が最後のバージョン; ソースコード, ドキュメント, 過去の議論は GitHub に残り, 各リポジトリは 2026 年 12 月に読み取り専用としてアーカイブ
* `ヒント` ドメイン autojs6.com は 2027 年 3 月 23 日の期限切れ後は本プロジェクトのものではなくなり, 旧バージョン内のオンラインドキュメントと短縮リンクはその時点で無効, GitHub 上のアドレスを使用, ドキュメントの新しいアドレスは https://supermonster003.github.io/AutoJs6-Documentation/
* `ヒント` Pinyin4j プラグイン 1.4.0 と Java Libraries プラグイン 1.0.0 には AutoJs6 6.8.1 が必要, アップグレード後はスクリプトからこれらに含まれる Java クラス (例: net.sourceforge.pinyin4j.PinyinHelper, org.apache.commons.lang3.StringUtils) を 6.8.0 より前と同じ書き方で再び直接使用でき, パッケージ化されたアプリにもこれらのクラスを同梱可能
* `ヒント` パッケージ化されたアプリは AutoJs6 だけが使う機能を含まなくなり, camera, gallery, terminal などプラグインが必要なモジュールはパッケージ化されたアプリでは使用できず, 呼び出すと PACKAGED_APP_UNAVAILABLE エラーになる
* `新機能` "プラグインが必要です" ダイアログ, プラグインが不足しているためにスクリプトが失敗したときに不足しているプラグインを一覧表示し, "インストール" をタップするとそれらのプラグインを選択済みの状態でプラグインインストールウィザードを開く (バックグラウンドで実行している場合は代わりに通知を送り, ログにインストール用のリンクを出力)
* `新機能` プラグインセンターとホームのプラグインタブのプラグイン一覧がカテゴリーによる絞り込みに対応, 一覧上部のタグ行に各カテゴリーとプラグイン数を表示し, 検索, フィルター, 並べ替えと併用可能 (AutoJs4 Runtime は "スクリプトランタイム" に, Bundled Libraries と Java Libraries は新しい "スクリプトライブラリ" に移動)
* `新機能` プラグインセンター, ホームのプラグインタブ, プラグインインストールウィザードのプラグイン一覧が複数列の表示に対応, プラグインセンターとプラグインタブは分割表示にも対応し, 各ペインがそれぞれのカテゴリー, フィルター, 並べ替え, 検索を持つ (既定は一覧の幅に合わせて自動で列に分け, 縦向きと横向きで個別に設定することも可能; 列が狭いときはボタンを "その他" メニューに移し, 状態は名前の色とアイコンで表す) (場所: プラグインセンターのメニュー > マルチカラム表示)
* `新機能` プラグインセンターで更新可能なプラグインをまとめて更新できるように: 一覧の上部に更新できるプラグインの数と合計サイズを表示し, "すべて更新" をタップするとチェックリストを開き, 確定するとチェックしたプラグインを順にダウンロードしてインストール (途中で停止でき, ダウンロード済みのインストールパッケージは保持; 無効にされたプラグインは更新後も無効のまま)
* `新機能` プラグインセンターとホームのプラグインタブのプラグイン一覧で長押しによる複数選択に対応, 選択したプラグインをまとめて有効化, 無効化, 更新, インストール, アンインストール, 非表示にでき, ランチャーアイコンの表示 / 非表示もまとめて設定可能 (各操作は該当するプラグインだけに適用し, 完了後に処理した数とスキップした数を表示)
* `新機能` プラグインセンターのグローバル設定ページに "更新パッケージを事前にダウンロード" スイッチと "パッケージキャッシュ" オプションを追加, 前者は従量制でないネットワークで毎日の更新確認に合わせてプラグインの新しいバージョンを事前にダウンロードし, 後者はダウンロードしたインストールパッケージを確認して削除する (事前ダウンロードには "プラグイン更新を自動確認" がオンであることが必要) (場所: プラグインセンターのメニュー > グローバル設定)
* `新機能` プラグインセンターのプラグイン設定ページに "プラグインの設定ページを開く", "リリース履歴", "プラグインと開発者について" を追加, それぞれプラグイン自身の設定ページ (MCP Server のポートとトークンなど) を開く, 各バージョンの変更内容を表示する, 開発者情報を表示してプロジェクトページを開くために使用; サードパーティのプラグインはマニフェストで自身の設定ページを宣言可能 (参照: プロジェクト文書 > [プラグイン設定ページの入口](https://supermonster003.github.io/AutoJs6-Documentation/#/plugins?id=%e6%8f%92%e4%bb%b6%e8%ae%be%e7%bd%ae%e9%a1%b5%e5%85%a5%e5%8f%a3))
* `新機能` プラグイン詳細ダイアログのメニューに "ABI を選んでダウンロードしてインストール" を追加, ダウンロードするプラグインの ABI 版を手動で選択可能 (該当しない項目はグレー表示され, 理由が示される), 選択した ABI はプラグインごとに記憶されて以降の更新でも使われ, "自動" に戻すことも可能 (場所: プラグインセンター > プラグイン詳細 > メニュー > ABI を選んでダウンロードしてインストール)
* `新機能` 公式プラグインがエクスポートする Java クラスを 6.8.0 より前と同じ書き方でスクリプトから再び直接使用可能 (現在は Pinyin4j プラグイン 1.4.0 以降の Pinyin4j, Java Libraries プラグイン 1.0.0 以降の Apache Commons Lang3, Commons IO, Jackson); プラグインが未インストールまたは無効の場合や, 6.8.0 以降同梱されなくなった Java ライブラリを使用した場合は, エラーメッセージの後にインストールの案内または代替モジュールを表示
* `新機能` パッケージ化されたアプリにスクリプトが使用する公式プラグインの Java パッケージ (現在は Pinyin4j と Java Libraries プラグイン) を同梱可能になり, パッケージ化されたアプリを実行する端末にこれらのプラグインをインストールする必要がなくなる (パッケージ化する端末に対応するプラグインのインストールと有効化が必要; 同梱できなかった場合はビルド成功のダイアログに理由を表示)
* `新機能` alarms モジュール, アラームの作成, 変更, 削除, 照会, 鳴動中のアラームの操作, タイマーとストップウォッチの利用に対応し, アラームへのスクリプトの関連付けやスクリプト内でのアラームイベントの監視も可能 (3-Chime Alarm プラグインが必要, タイマーとストップウォッチは 1.1.0 以降が必要)
* `新機能` alarms モジュールが祝日と停止チャレンジに対応: alarms.holidays で祝日と振替出勤日を照会でき, アラームは祝日にスキップしたり勤務日だけ鳴らしたりすることが可能; アラームの作成時に, 計算問題に正解する, 端末を振る, 文字を入力するまで止められないように設定可能 (祝日には 3-Chime Alarm 1.2.0 以降, 停止チャレンジには 1.3.0 以降が必要)
* `新機能` alarms.system, システムの時計アプリを通じたアラームとタイマーの設定, アラームまたはタイマー一覧の表示, 鳴動中のアラームの停止またはスヌーズ, システムの次のアラームの照会に対応 (プラグイン不要, 実際の動作はシステムの時計アプリによる)
* `新機能` camera モジュール, カメラの一覧表示, 画面や浮動ウィンドウでのプレビュー, フレームごとの解析 (フレームは ocr, barcode などのモジュールにそのまま渡して認識可能), 写真撮影, およびフラッシュ, ズーム, 露出, フォーカスの制御に対応 (3-Prism Camera プラグインが必要) (参照: サンプルコード > 3-Prism Camera)
* `新機能` video / audio モジュール ($video / $audio とも表記可能), 動画と音声のトリミング, 結合, 速度変更, トランスコード, フレームの切り出し, GIF の作成, 字幕, ミキシングなどの加工に対応し, Node.js / Bun スクリプトでも使用可能 (3-Slate Studio プラグインが必要; Bun スクリプトでは Bun Runtime プラグインの設定で "Bun 動画と音声" をオンにする必要がある) (参照: サンプルコード > 3-Slate Studio)
* `新機能` video.record / audio.record, 画面の録画 (マイクまたは端末で再生中の音声も同時に録音可能) と録音に対応, ファイルは停止後に目的の場所へ保存され, キャンセルやエラー時にはファイルが残らない, Node.js / Bun スクリプトの recorder モジュールも同様 (プラグイン不要; 画面を録画する前に images.requestScreenCapture の呼び出しが必要)
* `新機能` xlsx モジュール ($xlsx とも表記可能), xlsx/xlsm/xls/csv/tsv/ods のスプレッドシートファイルの読み書き, 変換, 結合, 分割, 暗号化, セル単位のワークシート編集, テンプレートへのデータの埋め込みによるレポート作成, グラフの追加, スプレッドシートの画像へのレンダリング, ビューアーでのスプレッドシートの表示に対応 (3-Tally Sheet プラグインが必要, テンプレート, グラフ, 画像, ods には 1.1.0 以降が必要) (参照: サンプルコード > 3-Tally Sheet)
* `新機能` pdf モジュール ($pdf とも表記可能), PDF の情報, テキスト, 目次の読み取り, ページの画像へのレンダリング, ページの結合, 分割, 並べ替え, 画像, テキスト, HTML からの PDF 作成, 暗号化, フォームへの入力, 透かしとページ番号の追加, 圧縮, 文書プロパティの変更, およびスキャンした文書を検索可能な PDF にする文字認識に対応 (3-Paper PDF プラグインが必要, フォーム, 透かし, 圧縮, 検索可能な PDF には 1.1.0 以降が必要, 検索可能な PDF にはさらに任意の OCR プラグインが必要) (参照: サンプルコード > 3-Paper PDF)
* `新機能` パッケージ化されたアプリが xlsx モジュールと pdf モジュールに対応, 実行時に 3-Tally Sheet または 3-Paper PDF プラグインが必要 (必要な権限はパッケージ化時に自動で追加; Node.js プロジェクトは files 機能の宣言, Bun プロジェクトは hostCapabilities での xlsx.control または pdf.control の宣言が必要)
* `新機能` "APK のビルド" ページに "残す言語" と "システムサービス" オプションを追加, 一部の画面言語だけを残してサイズを小さくでき, アクセシビリティサービスや通知リスナーサービスを宣言しないようにすると, パッケージ化されたアプリはシステムの対応する一覧に表示されなくなる (APK Builder Template プラグイン 1.3.0 以降が必要)
* `新機能` プロジェクト設定画面のメニューに "正規のキー名を使用" を追加, project.json の別名のキー (package, version_code, splashText など) を一度に正規のキー名に変更し, 各設定は変わらない (参照: プロジェクト文書 > [正規のキー名を使用](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e6%94%b9%e7%94%a8%e8%a7%84%e8%8c%83%e9%94%ae%e5%90%8d)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_
* `新機能` 公式プラグインが生成したコードを AutoJs6 のエディターで未保存の新規スクリプトとして開く機能に対応, 保存はユーザーが確認してから行う
* `新機能` "AutoJs6 の設定を管理" ページのエクスポート, インポート, 定期バックアップが公式プラグインの設定に対応, キーやトークンを含むプラグインは既定で未選択で, 暗号化して保存, settings.categories と settings.export でもプラグインの設定を一覧表示してエクスポート可能 (プラグイン側の対応が必要, 最初の対応版は 3-Macaw Speech 1.5.0, MCP Server 1.3.0, 3-Stove Agent 1.4.0 以降) (参照: プロジェクト文書 > [設定](https://supermonster003.github.io/AutoJs6-Documentation/#/settings))
* `新機能` コンパニオンパック (.aj6pack ファイル), 公式プラグイン, 設定, 権限の構成, 作業ディレクトリのスクリプトを 1 つのファイルにまとめ, 新しく AutoJs6 をインストールした端末でプラグインのインストール, 設定のインポート, 権限の申請, ファイルの書き込みを一度に行うためのもの (認証情報は暗号化して保存, 適用前に検査と確認を行う) (場所: 設定 > AutoJs6 の設定を管理 > コンパニオンパックをエクスポート / コンパニオンパックを適用) (参照: プロジェクト文書 > [Companion Pack](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack))
* `新機能` コンパニオンパックを PC から adb 経由で 1 台または複数の端末に展開可能に: PC 用コマンドライン autojs6-companion (npm パッケージ) と組み合わせ, 1 つのコマンドで AutoJs6 とプラグインのインストール, 権限の付与, 設定のインポート, ファイルの書き込みを行い, 端末での操作は通常不要 (USB デバッグをオンにする必要がある) (参照: プロジェクト文書 > [Companion Pack](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack?id=从电脑部署))
* `新機能` デベロッパーオプションページに "プラグインセンターのキャッシュを削除" オプションを追加, オンラインインデックス, インストール済みプラグイン情報, ダウンロードしたインストールパッケージ, アイコンキャッシュを削除 (場所: 設定 > 開発者 > デベロッパーオプション > キャッシュとリセット)
* `新機能` 設定ページに "画面キャプチャの範囲" オプションを追加, Android 14 以降の画面キャプチャ権限ダイアログで単一アプリまたは画面全体を選択可能 (既定は画面全体; 単一アプリのみをキャプチャする場合, スクリーンショットの座標が画面の座標と異なる場合がある) (場所: 設定 > スクリプトの実行) _[`issue #591`](https://github.com/SuperMonster003/AutoJs6/issues/591)_
* `新機能` "スクリーンキャプチャーのフォアグラウンドサービス" の通知に現在のキャプチャ元 (スクリプトのファイル名, Web ページのタイトル, MCP クライアント名またはプラグイン名) を表示し, すべての画面キャプチャセッションを終了する "停止" ボタンを追加 (HyperOS など, 画面キャプチャを停止する手段がないシステム向け) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `新機能` 設定ページに "応答しないときに自動再起動" オプションを追加, AutoJs6 のメインスレッドが選択した時間応答しない状態が続いた場合 (UI スレッドでスクリプトが無限ループしている場合など) に自動的に再起動し, デベロッパーオプションには書き込まれたレポートを確認するための "無応答レポート" を追加 (既定は 60 秒; 10 分以内の自動再起動は最大 2 回) (場所: 設定 > スクリプトの実行)
* `新機能` 3-Probe Debugger プラグイン経由で, VS Code などデバッグアダプタープロトコル (DAP) に対応したデバッガーで AutoJs6 スクリプト (TypeScript を含む) と Node.js スクリプトをデバッグ可能, ブレークポイント, ログポイント, データブレークポイント, ステップ実行, コールスタックと変数の表示に対応し, スクリプトは debugging モジュールで自身がデバッグ中かどうかを確認可能 (データブレークポイントにはプラグイン 1.1.0 以降が必要; VS Code でのデバッグには VSCode プラグイン 1.3.0 以降が必要; Node.js スクリプトのデバッグには Node.js Runtime プラグイン 2.2.0 以降も必要) (参照: サンプルコード > 3-Probe Debugger) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
* `新機能` ホームドロワーに "デバッグサービス" スイッチを追加, 3-Probe Debugger プラグインのデバッグサービスを開始してデバッガーから接続できるようにし, ファイルマネージャーとエディターに "デバッグ実行" を追加, スクリプトをデバッガーの接続を待ってから実行 (3-Probe Debugger プラグインが必要)
* `新機能` コードエディターでデバッグ中に下部にデバッグパネルを表示, "変数", "監視", "コールスタック", "ブレークポイント" の四ページ構成で, 条件付きブレークポイント, ログポイント, データブレークポイント (値が変わると一時停止) に対応し, ブレークポイントと監視式はファイルごとに保存され, 子スレッドとタイマーのコールバック内のブレークポイントでも停止 (Ace エンジンで行番号を長押ししてブレークポイントを設定するには Ace Editor プラグイン 2.51.0 以降が必要)
* `新機能` speech モジュールが音声エンジンの事前読み込みと保持 (speech.prepare と keepLoaded オプション), バックグラウンドのウェイクワードセッション, 常時ウェイクワードの読み書き (speech.resident) に対応し, 常時ウェイクワードでスクリプトを実行するように設定することも可能, 認識結果に単語ごとのタイムスタンプを含めることもでき, 字幕の作成に使用可能 (3-Macaw Speech 1.6.0 以降が必要, タイムスタンプには 1.7.0 以降が必要) (参照: プロジェクト文書 > [音声](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `新機能` speech.wake メソッドが autoYield オプションに対応, ほかのアプリ (録音アプリやキーボードの音声入力など) が録音している間はマイクを譲り, 録音が終わると再開; ウェイクワードセッションの pause/resume メソッドと speech.resident オブジェクトの pause/resume メソッドおよび paused プロパティ, ウェイクワードの検出を一時停止してマイクを解放するために使用; speech.resident.set メソッドが autoYield に対応, ほかのアプリの録音中に常時ウェイクワードがマイクを譲るかどうかを設定; ほかのアプリが録音していてプラグインがマイクを開けない, または無音しか受け取れない場合のエラーコードは MICROPHONE_BUSY (3-Macaw Speech 1.7.0 以降が必要) (参照: プロジェクト文書 > [音声](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `新機能` ファイルマネージャーにお気に入りと最近使用を追加, よく使うディレクトリとファイルを固定したり, 最近開いたファイルとディレクトリを一覧表示したりでき, 項目はドラッグによる並べ替え, ピン留め, 削除が可能で, 項目をタップしたときに直接開くかファイルの場所へ移動するかを設定可能 (最近使用のディレクトリには "フォルダーを記録" をオンにする必要がある) (場所: パスメニュー > お気に入り / 最近使用, 設定 > ファイルエクスプローラー)
* `新機能` ファイルマネージャーのファイル一覧が複数列での表示に対応, メイン画面のファイルページはペインの分割にも対応し, 各ペインがそれぞれのディレクトリと戻る / 進むの履歴を持ち, ペイン間で直接ファイルをコピー, 移動可能 (既定は一覧の幅に合わせて自動で列に分け, 縦向きと横向きで列数とペイン数を個別に設定することも可能) (場所: パスメニュー > マルチカラム表示, 設定 > ファイルエクスプローラー > マルチカラム表示)
* `新機能` ファイルマネージャーのメイン画面のファイルページ, プラグインセンター, ホームのプラグインタブの一覧がピンチに対応: ピンチインで 1 列増え, ピンチアウトで 1 列減り (分割時はペイン数が増減), ピンチ中は下部のフローティングバーで表示モードを切り替えたり数を調整したりできる
* `新機能` ファイルマネージャーの "メニュー項目のカスタマイズ" ページ, ファイルメニューとフォルダーメニューの項目の並び順, 表示, グループを調整するためのもの (長押ししてドラッグで並べ替え, ワンタップで既定に戻せる) (場所: ファイル / フォルダーメニュー > その他 > メニュー項目のカスタマイズ, 設定 > ファイルエクスプローラー > メニュー項目のカスタマイズ)
* `新機能` ファイルメニューとフォルダーメニューにプラグインごとの最上位メニューを追加し, プラグインのアクションをその中にまとめた ("AutoJs4" メニューなど, AutoJs4 Runtime プラグインがインストールされている場合のみ表示); "バージョン履歴", "送信する", "他のアプリで開く" を "その他" に移動し, "AutoJs4 Runtime をインストール" 項目を削除 (プラグインセンターからインストール可能)
* `新機能` ファイルマネージャーが 3-Tally Sheet プラグインによる xlsx/xlsm/xls/csv/tsv/ods のスプレッドシートファイルの表示に対応し, ods ファイルでもスプレッドシートツールを使用可能 (プラグインが未インストールの場合はプラグインセンターでのインストールを案内; ods には 3-Tally Sheet プラグイン 1.1.0 以降が必要)
* `新機能` ファイルマネージャーが 3-Paper PDF プラグインによる PDF ファイルの表示に対応し, PDF ファイルのメニューの "検索可能な PDF を作成" で, スキャンした PDF に文字認識をかけて検索可能なコピーを同じフォルダーに作成可能 (プラグインが未インストールの場合はプラグインセンターでのインストールを案内; 検索可能な PDF の作成には 3-Paper PDF プラグイン 1.1.0 以降と任意の OCR プラグインが必要)
* `修正` 一部のダイアログで, エラーメッセージを表示している入力欄の下線がテーマカラーのままで, エラー色になったラベルと揃わない問題
* `修正` アプリアイコンのショートカットメニューで "プラグイン" が "ショートカットのバックアップ" に置き換わる問題, プラグインセンターへの入口を復元し, アイコンとラベルのスタイルを統一
* `修正` ライトテーマでツールバーのメニューの使用できない項目が使用できる項目と同じ色で表示され, 区別しにくい問題
* `修正` 夜間モードが "システムに従う" のとき, AutoJs6 が実行されていない間にシステムの明暗テーマを切り替えてから AutoJs6 を開くと, プラグインセンターなどの画面の一部のアイコンと色が切り替え前のテーマのまま表示される問題
* `修正` 設定画面などの画面で, 右から左に書くレイアウトに左から右に書く文字を表示するとカテゴリの見出しが左寄せになり, 設定項目と揃える方向が逆になる問題
* `修正` file:// 接頭辞のないローカルパスで Intent からスクリプトを起動すると "ファイルを処理できません" と表示される問題, および app.startActivity / app.intent のオプションに実行時に連結した文字列を渡すと無視され, 対象アプリが指定したページに移動できない問題 _[`issue #587`](https://github.com/SuperMonster003/AutoJs6/issues/587)_
* `修正` events モジュールのキー, タッチ, 通知などのイベントリスナーが UI スレッドで実行され, リスナー内で click を呼び出すとアプリが応答しなくなり, findOne などのメソッドを呼び出すとエラーになる問題 _[`issue #590`](https://github.com/SuperMonster003/AutoJs6/issues/590)_
* `修正` Java インターフェースとして渡された JS の関数 (view.setOnClickListener のリスナーなど) が UI スレッドで例外をスローすると AutoJs6 がクラッシュし, アクセシビリティサービスもオフになる問題 (現在はエラーが発生したスクリプトだけを終了)
* `修正` ランチャーに戻った後, または最近のタスクからアプリに戻った後, currentPackage / currentActivity / currentComponent がしばらく以前のアプリを返し続ける問題, および Shizuku のユーザーサービスが予期せず終了した後に例外をスローしてスクリプトが中断する問題 (参照: プロジェクト文書 > [フォアグラウンドアプリの判定](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=%e5%89%8d%e5%8f%b0%e5%ba%94%e7%94%a8%e7%9a%84%e5%88%a4%e5%ae%9a-foreground-app)) _[`issue #585`](https://github.com/SuperMonster003/AutoJs6/issues/585)_
* `修正` リスナーの実行が遅いとき (出力し続ける shell.spawn のプロセスに対する output イベントリスナーなど), setTimeout / setInterval タイマーがいつまでも実行されない問題
* `修正` 複数のスクリプトやエンジンが同時に画面をキャプチャすると互いに中断し合い, キャプチャが失敗して権限ダイアログが何度も表示される問題, 別の画面ミラーリングや画面録画が開始された後に captureScreen が長く待ってから古い画面を返す問題, および非同期の画面キャプチャでまれにクラッシュする問題 _[`issue #551`](https://github.com/SuperMonster003/AutoJs6/issues/551)_
* `修正` Shizuku が実行中で権限も付与されているのに shizuku.state の hasService が false のままになることがある問題, および Shizuku がまだ接続していないときに shizuku コマンドを実行すると "Shizuku にアクセスする権限がありません" と誤って報告される問題 (現在はまず接続を待ち, それでも接続されない場合は "Shizuku が実行されていないか, まだ接続されていません" と表示)
* `修正` adb コマンドで "使用統計へのアクセス" を付与した後も, ホームドロワーと権限ウィザードで未付与と表示され, auto.setFlags で useUsageStats を有効にするとこの権限がないと報告される問題
* `修正` システムのプロキシをオン, オフまたは変更した後も http モジュールが以前の接続方法を使い続ける問題, および client.proxy を null にするとシステムのプロキシに従わない問題
* `修正` Rhino エンジンで async 関数内の Error オブジェクトの呼び出しスタック (new Error().stack など) を読み取ると例外が発生することがある問題
* `修正` Node.js プロジェクトの実行中にエディターで保存したソースファイルが, 実行終了後に実行開始時の内容へ戻されていた問題
* `修正` プラグインセンターでプラグインのアイコンからリストのスクロールやホームタブの切り替えを開始すると長押し操作が誤って発動する問題, ホームの浮動ボタンメニューを閉じている途中に再び開くと項目をタップできない問題, ホームを開いた直後にプラグインタブに切り替えるとクラッシュすることがある問題, および浮動ボタンメニューの "プラグインセンター" のアイコンが小さく, ページの再作成後に他のタブで浮動ボタンを長押ししてもプラグインセンターが開く問題
* `修正` プラグイン一覧の読み込みが完了した後も, プラグインセンターとホームのプラグインタブで一覧が空のときの案内が表示済みのプラグイン一覧に重なったまま残ることがある問題
* `修正` ホーム画面に歓迎メッセージが表示されている間, 画面が再描画され続け, 電池の消費が増える問題
* `修正` プラグインセンターで新しくインストールしたプラグインやスイッチをオンにした直後のプラグインについて, その直後に AutoJs6 が終了されると有効状態が保存されない問題, およびプラグインの署名を一時的に読み取れないとき (上書きインストール中など) に有効なプラグインが恒久的に無効にされる問題
* `修正` プラグインセンターが一時的にプラグインに接続できなかった後, スクリプトからそのプラグインを呼び出すと "プラグインセンターで有効になっていません" と報告され続けるか, プラグインが見つからないと誤って報告される問題 (現在はまずプラグインへ再接続し, それでも接続できない場合は一覧のそのプラグインに "一時的に無効" と理由を表示し, 手動で無効にした場合と区別)
* `修正` プラグインセンターが, より新しいバージョンの AutoJs6 を必要とするプラグイン更新を提示し, 更新後にプラグインを有効にできなくなる問題 (現在は AutoJs6 のバージョンが要件を満たすまでこうした更新を提示せず, インストール前に必要なバージョンを示す)
* `修正` ARM バイナリ変換に対応した x86_64 エミュレーター (MuMu Player など) で, OpenCV, ImageQuant, 3-Block Compose などのプラグインが AutoJs6 プロセスの ABI ではなく端末の ABI でネイティブライブラリを選ぶため読み込めない問題 (通常のスマートフォンには影響なし)
* `修正` プラグインインストールウィザードで, プラグインのインストールが完了する直前に "インストールを停止" をタップすると, 実際にはインストールされたプラグインが結果でキャンセル扱いになる問題
* `修正` 端末に APK のインストーラーとして登録された別のアプリ (MT Manager など) があると, プラグインや APK をインストールするたびに先にアプリの選択画面が表示される問題 (現在はシステム標準のインストーラーに直接渡す)
* `修正` プラグイン更新の詳細がアプリの言語で表示されない問題, およびリリース履歴の内容が空になるか一部のバージョンが表示されない問題
* `修正` MCP サーバーのスイッチを起動完了前にオフにすると, その後再びオンにしても毎回失敗する問題, および MCP Server プラグインがシステムに強制停止されるとスイッチがオフになる問題 (現在はプラグインを自動で起こして再接続し, すぐに復帰できない場合は理由と設定の案内を表示)
* `修正` プラグインセンターで MCP Server のスイッチを一度も切り替えていない場合, ホームドロワーから MCP Server の設定を開くと, プラグイン自身の設定ページではなくプラグインセンターのプラグイン設定ページが開く問題 _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `修正` システムが AutoJs6 と公式プラグインの接続をブロックしたとき (vivo / ColorOS / Flyme などのシステムの関連起動とバックグラウンドの制限など), MCP サーバーのスイッチとプラグインセンターが大まかな案内か英語の案内しか表示しない問題, および "有効化" を 2 回タップする必要がある問題 (現在は "システムが接続をブロック" とシステム設定で許可する必要がある項目を表示し, 対応する設定ページを直接開ける) _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `修正` ユーザー補助コンパニオンプラグイン (3-Adapt A11y など) を AutoJs6 に追従する設定にしている場合, プラグインがシステムに強制停止されるとそのユーザー補助サービスがオフになり, 手動で再度オンにする必要があった問題 (現在は AutoJs6 が自身の Root, "セキュリティ設定の書き込み" または Shizuku の権限でサービスを再度オンにする)
* `修正` 3-Stove Agent が接続完了前に切断されたとき, 圧縮ファイルの閲覧中に途中で戻ったとき, アプリのパッケージ化を中止したとき, またはプラグインを呼び出す操作が接続と同時にキャンセルされたときに, AutoJs6 とプラグインの接続が解放されないままになる問題
* `修正` 3-Stove Agent プラグインで設定したスクリプトディレクトリが要件を満たさない場合, 初回接続で理由を示さずタイムアウトだけが表示される問題, および AI プラグインを呼び出すスクリプトと 3-Stove Agent のタスクで, プラグインに接続できない場合にリクエストのタイムアウト全体を待ってから失敗していた問題 (現在は直ちに理由を示し, ai.agent.status も接続できなかった理由を示す) _[`issue #589`](https://github.com/SuperMonster003/AutoJs6/issues/589)_
* `修正` アプリのパッケージ化中に APK Builder プラグインのプロセスがシステムに一時停止されると, パッケージ化ダイアログが何の通知もなく止まったままになる問題, および署名ステップ中にキャンセルするとパッケージ化の失敗として扱われる問題 (APK Builder Template プラグイン 1.3.0 以降が必要)
* `修正` コードエディターで Ace エンジンを使用しているとき, エンジンの応答が遅いと変更前のテキストが保存または実行される問題, および AutoJs6 の実行中に Ace Editor プラグインを更新すると, ファイルを開くたびにエンジンが 2 回読み込まれ, 画面が一瞬白く表示される問題
* `修正` Android 7.x でコードエディターが JsDroidEditor エンジンを使用しているとき, テキスト領域をタップしてもソフトキーボードが表示されない問題, およびスクリプトの保存時に fchmod EPERM が発生し, 外部ストレージへの名前を付けて保存もできない問題
* `修正` コードエディターに大量の未保存の変更があるとき, バックグラウンドに切り替えたりログページなど別のページを開いたりするとアプリがクラッシュした問題
* `修正` コードエディターが JsDroidEditor エンジンを使用しているとき, "コードを整形" が常に失敗と表示する問題, および整形で数値区切り文字, BigInt リテラル, クラスのプライベートメンバーが分割され, 構文エラーになる問題 (現在は整形に失敗したときに原因を表示し, コードは元のまま)
* `修正` ログページの "コピー" で, ログが多いときに画面が固まり, 一部の端末では何もコピーされない問題 (現在はクリップボードに収まる最新の部分をコピーして件数を表示し, 共有またはファイルへのエクスポートも選択可能)
* `修正` Android 17 以降でサーバーモードをオンにするとスイッチがすぐにオフに戻る問題, LAN 検出の起動に失敗するとサーバーモードをオンにできない問題, およびネットワークの切り替え後に表示されるアドレスが更新されない問題 (現在は "ローカルネットワーク" 権限がない場合に説明を表示し, オンにできない場合は理由を表示) _[`issue #600`](https://github.com/SuperMonster003/AutoJs6/issues/600)_
* `修正` VSCode または JetBrains プラグインとの間で大きなデータを転送しているときに, 相手が応答していないと誤って判断して接続を切断する問題, VSCode プラグインから実行するとき packageName などが記入されていないプロジェクトを実行できない問題, および実行終了後にランタイムが回収されない問題 (現在はプロジェクトの展開に失敗した理由を VSCode の出力に表示) _[`issue #597`](https://github.com/SuperMonster003/AutoJs6/issues/597)_
* `修正` 多言語 UI の一部の文言の誤訳と翻訳漏れの問題
* `修正` ドキュメントのソースを "オンラインドキュメント" に設定しているとき, トップページ以外のドキュメントページを開くと 404 と表示される問題
* `修正` Android 7.0 でオンラインドキュメントが読み込めない問題, およびスクリプトが github.io と autojs6.com の HTTPS アドレスにアクセスすると証明書の検証に失敗する問題
* `修正` project.json で hideLogs, hideSplash などと書いた起動オプションが, パッケージ化されたアプリでは設定と逆に働き, プロジェクト設定を保存するたびに値が反転する問題; すでに反転した値は自動では戻らないため, 一度確認するか, logsVisible などの書き方に変更してください _[`issue #596`](https://github.com/SuperMonster003/AutoJs6/issues/596)_
* `修正` project.json に自動では修復できない書式エラーがある場合, 一部のキー名, 単一引用符, エスケープ, 引用符なしの値, コメントまたは余分なカンマで書いたオプションが無視されて既定値として扱われる問題, および node, bun, agent 内の同名のキーがプロジェクト設定として誤って読み取られる問題 (参照: プロジェクト文書 > [キー名と読み取りの規則](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e9%94%ae%e5%90%8d%e4%b8%8e%e8%af%bb%e5%8f%96%e8%a7%84%e5%88%99))
* `修正` プロジェクト設定画面で保存した後, ファイルマネージャーでプロジェクトの親ディレクトリに戻ると, プロジェクトフォルダーが不明な種類のファイル (疑問符のアイコンとサイズが表示され, "実行" と "編集する" ボタンがない) として表示される問題
* `修正` 表示言語を切り替えた後, ファイルマネージャーのメニューにあるプラグインのアクションが以前の言語の名前のまま表示される問題, およびプラグイン一覧の更新中にこれらのアクションをタップしても実行されない問題
* `修正` ファイルマネージャーの "コピー先" でディレクトリをそれ自身またはそのサブディレクトリにコピーすると, 際限なく入れ子のコピーが続く問題 (このようなコピーや移動はできない旨を表示するように変更)
* `修正` ファイルマネージャーとプラグインセンターで複数選択中に, 下部に表示されるメッセージが複数選択ツールバーを覆い, ツールバーのボタンをタップできない問題
* `修正` ファイルマネージャーで前のディレクトリに戻った後, 分割画面の開始や終了の後, またはページの再作成の後に一覧のスクロール位置がずれる問題, および折りたたんだカテゴリが再び展開される問題
* `修正` ファイルマネージャー, コードエディターなどで Shizuku の使用を選択した後, 許可ダイアログで拒否しても何も説明されない問題, および今後は確認しないを選んで拒否した後に再び選択しても何も起こらない問題
* `修正` ファイルマネージャーで Shizuku または Root による Android/data などの制限されたディレクトリの読み取りに失敗したとき, ページに Shizuku または Root の使用を勧めるだけで失敗の原因が表示されない問題
* `修正` ある入力欄のカーソルと選択ハンドルにテーマカラーを適用すると, その後に開いたほかの入力欄 (スクリプトの UI の入力欄など) のカーソルと選択ハンドルもその色になる問題 (Android 10 以降)
* `修正` パッケージ化されたアプリの project.json にフォアグラウンドサービス, 画面キャプチャまたは起動時の実行に必要な権限が含まれていない場合, "フォアグラウンドサービス" をオンにするとクラッシュする, 画面キャプチャの許可に同意した後で失敗する, または起動時に実行されず何も表示されない問題 (現在はパッケージ化時にこれらの権限を常に保持し, 権限がない場合は理由を直接表示; パッケージ化済みのアプリは APK Builder Template プラグイン 1.3.0 以降で再度パッケージ化する必要がある) _[`issue #594`](https://github.com/SuperMonster003/AutoJs6/issues/594)_
* `修正` Android 11 以降でパッケージ化されたアプリから他のアプリが見えず, app.launch / launchApp がインストール済みのアプリに対して false を返す問題, および同じ名前のアプリが複数ある場合に app.launchApp が起動エントリのあるアプリを起動しない問題 (パッケージ化済みのアプリは APK Builder Template プラグイン 1.3.0 以降で再度パッケージ化する必要がある) (参照: プロジェクト文書 > [app.launchApp](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=app-launchapp-appname))
* `修正` パッケージ化されたアプリのユーザー補助サービスがオフのとき, パッケージ化されたアプリ自身ではなく AutoJs6 を選ぶよう案内する問題, useFeatures を読み込まず continuation を使えない問題, および "起動に共有ストレージへのアクセスが必要" をオンにすると, ストレージアクセスのダイアログが表示された瞬間にクラッシュする問題 (パッケージ化済みのアプリは APK Builder Template プラグイン 1.3.0 以降で再度パッケージ化する必要がある) (参照: プロジェクト文書 > [auto.waitFor](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-waitfor))
* `改善` 実行時に dex / jar / aar を読み込んだ後の Java パッケージとクラスへの初回アクセス, および JavaAdapter など実行時に生成される Java クラスのオブジェクトを初めて作成する際の所要時間を大幅に短縮
* `改善` 画面キャプチャセッションを AutoJs6 プロセス内で共有: スクリプト, 子スクリプト, Node.js / Bun スクリプト, Web ページ, MCP Server などの画面キャプチャが 1 回の権限許可を共用し, 互いに中断し合わなくなり, images.getScreenCaptureOptions で共有の有無と参加者数を確認可能 (設定でオフにできる) (場所: 設定 > スクリプトの実行 > 画面キャプチャセッションの共有)
* `改善` 複数のスクリプトが画面キャプチャセッションを共有している間, 同時に実行できる画面録画は 1 つだけになり, 他のスクリプトが録画を開始すると録画中の相手を示すエラーになり, 録画中は他のスクリプトの captureScreen が録画中の画面を返す
* `改善` images.captureScreen を高速化: 静止画面ではほぼ即座に最新のフレームを返し, 複数のスクリプトが同時に画面をキャプチャしても順番待ちしなくなり, 新しいフレームを取得できない場合 (画面オフ時など) はより早く前回のスクリーンショットを返す; Node.js / Bun スクリプトのキャプチャにも同様に適用
* `改善` images.captureScreen による画面キャプチャの自動要求が拒否またはタイムアウトになった後, 同じ実行中は許可ダイアログを繰り返し表示せず, 理由を示す例外をスローするように変更 (images.requestScreenCapture を明示的に呼び出すと再要求可能) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `改善` プロジェクトのメインスクリプトがプロジェクトのルートディレクトリにない場合, メインスクリプト内で相対パスで require したモジュールをまずプロジェクトのルートディレクトリで探し, 見つからなければメインスクリプトのあるディレクトリで探すように変更
* `改善` app.launch / launchPackage / launchApp が起動に失敗したときやシステムに阻止される可能性があるときに, コンソールへ理由と対処方法を示す警告を出力 ("他のアプリの上に表示する" 権限がない場合など), 戻り値は変わらない (参照: プロジェクト文書 > [起動の失敗と画面が開かない場合](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=%e5%90%af%e5%8a%a8%e5%a4%b1%e8%b4%a5%e6%88%96%e7%95%8c%e9%9d%a2%e6%9c%aa%e6%89%93%e5%bc%80-launch-failures))
* `改善` http モジュールの client.proxy に "host:port", "socks5://host:port", "direct" などの文字列を指定可能, 現在のリクエストにだけ適用されるリクエストオプション proxy を追加, 値が正しくないときは使える書き方を列挙したエラーを出す (参照: プロジェクト文書 > [HttpRequestBuilderOptions](https://supermonster003.github.io/AutoJs6-Documentation/#/httpRequestBuilderOptionsType?id=p-proxy))
* `改善` gallery.convert の targetBytes と quality オプションが PNG 出力でも使用可能になり, 非可逆圧縮の PNG を得られる (3-Maple Image 3.5.0 以降が必要)
* `改善` プラグインのダウンロードの信頼性を向上: raw.githubusercontent.com に接続できない場合は jsDelivr のミラーからプラグイン一覧を取得し, ダウンロードが中断されたときは自動で再試行して中断した位置から続行 (レジューム), それでも失敗した場合は失敗の詳細を表示し, ダウンロードリンクのコピー, ブラウザやシステムのダウンロードマネージャーでのダウンロードを選択可能
* `改善` プラグインセンターでのインストールと更新のダウンロードをバックグラウンドで行うように変更し, 進行状況をリスト項目に表示, 複数のプラグインを同時にダウンロードでき, プラグインセンターから離れても中断されない; インストール前にインストールパッケージのサイズ, パッケージ名, バージョン, 署名を照合し, 検証済みのインストールパッケージを保持するため, キャンセルや失敗の後に再びインストールするときに再ダウンロードは不要
* `改善` プラグインセンターのリスト項目をコンパクトに: 右側にメイン操作 (インストールボタンまたは有効化スイッチ) と "その他" の 2 つのボタンを常に表示し, プラグイン名の色で新規インストール, 有効化の失敗, 無効などの状態を表し, リスト項目のほかの場所をタップすると詳細を表示
* `改善` プラグインセンターで, 端末にインストール済みだがプラグインインデックスに収録されていない旧 SDK プラグイン (Auto.js Pro 時代のプラグインなど) の説明欄に "[ 不明な説明 ]" ではなく "[ 旧 SDK プラグイン ]" と表示
* `改善` プラグインセンターのプラグイン設定ページを調整: ランチャーのエントリーがないプラグインでは "ランチャーアイコンを表示" をオンにできず, "プラグインを非表示" は "プラグインを表示" スイッチに変わり, グループの順序を調整し, 3-Adapt A11y の "高度な保護" は Android 17 以降でのみ表示
* `改善` プラグイン使用説明ページで内容, Markdown, 選択したコードブロックをそれぞれコピー可能に, リリース履歴ページはプラグイン名をサブタイトルとして表示し, オフライン時はプラグインに同梱されたリリース履歴を表示
* `改善` TypeScript Engine プラグインがコンパイルを拒否したとき (システムの WebView が古い場合など), コンソールの先頭行と toast にプラグインが示す理由を表示し, 一律に TypeScript コンパイラープラグインを利用できないとは表示しないように変更
* `改善` プラグインインストールウィザードのプラグインの説明のスイッチを既定でオンにして選択を記憶し, 任意のプリセットから他のプラグインを選択でき, 手動で変更すると "カスタム" と表示
* `改善` プラグインセンターのメニューとプラグインインストールウィザードに "6.7 から 6.8 へのアップグレード" オプションを追加し, プロジェクトドキュメントのアップグレードガイド (プラグインが提供するようになった機能と対応するプラグイン, よくあるエラーの意味, プラグインのインストールに失敗したときの対処方法など) を開けるように
* `改善` コード生成モデルとエディターフォントのダウンロードが中断されたときに自動で再試行して中断した位置から続行 (レジューム), ダウンロード URL の一つが失敗したときは次の URL に切り替え
* `改善` 色が個別に指定されていないダイアログのボタン, チェックボックス, ラジオボタン, 入力欄, リンクがテーマカラーに従い (これまでは常に青), ダイアログの背景に合わせて見やすい色に自動調整されるように変更 (スクリプトが dialogs モジュールで作成するダイアログは変更なし)
* `改善` 設定ページに "開発者" カテゴリを追加し, これまで非表示だった "デベロッパーオプション" の入口を表示; デベロッパーオプションを再分類し, "AI サービス設定" と "メール設定" は 3-Stone AI と 3-Stamp Mail プラグイン自身の画面で設定するように変更, "GitHub トークン" を プラグインセンター設定 > オンラインプラグインソース に移動
* `改善` "について" ページの "フィードバック" ボタンを "GitHub" に変更 (プロジェクトのホームページを開く); "アプリと開発者について" 設定の長押しの説明から "グループ参加" ボタンを削除し, その説明と "ドキュメントのソース" 設定の長押しの説明に AutoJs6 のメンテナンスが終了したことを明記
* `改善` "について" ページの "ライセンスについて" 一覧に AutoJs6 が実際に使用しているオープンソースライブラリとそのライセンスを補完 (既存 21 項目, 新規 43 項目)
* `改善` ユーザー補助の制限付き設定を Shizuku または Root で自動解除できるように変更, ユーザー補助サービス管理画面は制限が確認された場合のみ強調表示し, 解除できない場合は手動の対処方法を表示
* `改善` auto(mode) (auto("fast") など) が auto() と同じくユーザー補助サービスが有効であることを確認するように変更, 無効で自動的に有効にできない場合はユーザー補助設定を開いてスクリプトを停止 (参照: プロジェクト文書 > [auto](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-mode))
* `改善` ログページのログをアプリの再起動後やシステムに終了された後も確認できるように変更, ページの再作成後もスクロール位置と文字サイズを保持し, ログ項目を長押しすると複数選択してコピーまたは共有が可能
* `改善` ログの "ランタイムが回収されていません" という警告にメモリ診断ページの場所を記載し, タップすると直接開く
* `改善` クライアントモードとサーバーモードが AutoJs6 JetBrains プラグイン (IntelliJ IDEA, WebStorm など用) を識別, 通知とマネージャーに IDE 名とバージョンを表示し, スクリプトの開始と終了を IDE に通知するため, IDE の停止ボタンでスクリプトを停止可能
* `改善` アプリをパッケージ化するプロジェクトまたは出力先が共有ストレージにあり, AutoJs6 に "全ファイルアクセス" が許可されていない場合, 説明ダイアログを表示してそこから直接許可可能
* `改善` "APK のビルド" ページの署名スキームで "V1" のみを選択した場合, パッケージ化失敗のダイアログに理由 (V1 署名のみのアプリは Android 11 以降にインストールできない) を表示し, V2 を含むスキームを選び直すよう案内
* `改善` パッケージ化されたアプリは AutoJs6 本体のページと入口 (ホーム, 設定, エディター, プラグインセンター, ホーム画面のウィジェット, Tasker プラグインなど) を宣言しなくなり, app.startActivity などで開けるのはパッケージ化されたアプリ自身の設定ページとログページだけになり, レイアウト分析で "コードを生成" を提供しなくなった
* `改善` パッケージ化されたアプリは DEX コンパイラーを含まなくなり, プロジェクト内の jar と aar はパッケージ化の際に事前に DEX に変換される; 実行時に初めて得る jar には "APK のビルド" ページで "実行時 DEX コンパイル" オプションの選択が必要
* `改善` パッケージ化されたアプリは AutoJs6 だけが使う UI, コンパニオンパック, ファイルマネージャー, プラグインセンター, パッケージ化とコンパイルのコードおよび関連ライブラリを含まなくなり, Python, Lua, QuickJS, AutoJs4, Java, Kotlin Runtime プラグインのクライアントコードも含まなくなり, DEX コンパイラーを含まなくなったことと合わせて合計で約 17 MB 小さくなった; スクリプトがこれらの機能やライブラリを使うと, AutoJs6 でのみ使えることを説明するエラーになる (参照: プロジェクト文書 > [パッケージ化されたアプリにない AutoJs6 のページとクラス](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb)) (参照: プロジェクト文書 > [パッケージ化されたアプリに含まれないライブラリ](https://supermonster003.github.io/AutoJs6-Documentation/#/scriptingJava?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%8d%e5%8c%85%e5%90%ab%e7%9a%84%e5%ba%93))
* `改善` パッケージ化されたアプリでは camera, gallery, terminal, yolo, installer, plugins.tools, および alarms, video, audio, files.batchRename, ai.agent のプラグインが必要な部分が使用できない: 状態の問い合わせは使用不可を返し, その他の呼び出しはコード PACKAGED_APP_UNAVAILABLE のエラーを投げる (alarms.system, video.record, audio.record はこれまでどおり使用可能) (参照: プロジェクト文書 > [パッケージ化されたアプリにない AutoJs6 のページとクラス](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb))
* `改善` プロジェクト設定画面から効果のない "安定モード" チェックボックスを削除し, サンプルコードの "レイアウト" にある 3 つのプロジェクトの project.json を正規のキー名に変更 (by [X-SCI-TECH](https://github.com/X-SCI-TECH)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_ _[`pr #599`](https://github.com/SuperMonster003/AutoJs6/pull/599)_
* `改善` プロジェクト設定画面で直接編集できる項目を追加 (プロジェクトの種類, 実行設定, スプラッシュ標語テキスト, 既定で折りたたまれた "APK のビルドオプション"), メニューに "project.json を編集" を追加し, エディターから戻ると画面がファイルを読み直す
* `改善` プロジェクト設定画面とパッケージ化画面で project.json を保存する際, 画面が扱わないキーとその元の位置を保持し, abis に書いた arm64 を arm64-v8a として認識
* `改善` 既定のスクリプト作業ディレクトリをストレージの権限がある場合に自動で作成し, "ディレクトリが存在しない" と表示しないように変更; 権限がない場合はファイルマネージャーに必要な権限の説明と "権限を付与" ボタンを表示
* `改善` ファイルマネージャーの "ディレクトリへのアクセス" ダイアログをアイコン付きの選択肢一覧に変更し, 各項目に用途の説明と状態を表示, 利用できない選択肢はグレー表示して理由を説明
* `改善` ファイルマネージャーのパスメニューを再配置: ボタンを 2 段にしてラベルを短縮し, Android/data などを既定で折りたたまれた "その他" にまとめ, ダイアログや設定ページを開いている間もメニューを開いたままにし, ワイド画面の端末ではパスバーの末尾側に表示
* `改善` ファイルマネージャー上部のパスバーでいずれかの区切りを長押しすると, ルートからその区切りまでの完全なパスをコピー
* `改善` ファイルマネージャーの "編集バックアップ" を "特権編集のバックアップ" に改名して用途 (Shizuku / Root で編集する前に自動保存されたコピー) を説明し, 許可されていない場合はその項目をグレー表示して理由を表示
* `改善` ファイルマネージャーの行内ボタンを調整: インストールパッケージ, 画像, 音声 / 動画ファイルをタップすると情報を表示し, 表示と再生には行内のボタンを使用, 画像の行に "編集する" を, プロジェクトフォルダーの行に "実行" と "編集する" を追加し, ファイル行にプラグインアイコンを表示しないように変更
* `改善` ファイルマネージャーでプラグインのアクションやアーカイブの操作に失敗したとき, 英語の内部エラーメッセージではなく表示言語で原因と対処方法を説明するように変更; アーカイブ内のフォルダーを読み取れないときはアーカイブを直接開き直せるように
* `改善` 一部の依存関係またはローカルライブラリのバージョン調整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v681)_

##### より詳細なリリース履歴については, こちらを参照してください

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-ja.md)

******

### <a id="project-compilation-and-build"></a>プロジェクトのコンパイルとビルド

******

AutoJs6 オープンソース プロジェクトのデバッグや開発が必要な場合は, [Android Studio](https://pro.autojs.org/) ([Google](https://www.google.com/) 社製品) または [IntelliJ IDEA](https://www.jetbrains.com/idea/) ([Jetbrains](https://www.jetbrains.com/) 社製品) を使用できます.

このセクションでは, AutoJs6 オープンソース プロジェクトのコンパイルとビルド方法を Android Studio を例に説明します. IntelliJ IDEA も同様です.

#### Android Studioの準備

`Android Studio Rabbit 2 | 2026.2.2 Patch 3` バージョンをダウンロードしてください (いずれかを選択):

- [android-studio-rabbit2-patch3-windows.exe](https://edgedl.me.gvt1.com/android/studio/install/2026.2.2.11/android-studio-rabbit2-patch3-windows.exe) (1.43 GiB)
- [android-studio-rabbit2-patch3-windows.zip](https://edgedl.me.gvt1.com/android/studio/ide-zips/2026.2.2.11/android-studio-rabbit2-patch3-windows.zip) (1.44 GiB)
- [android-studio-rabbit2-patch3-linux.tar.gz](https://edgedl.me.gvt1.com/android/studio/ide-zips/2026.2.2.11/android-studio-rabbit2-patch3-linux.tar.gz) (1.48 GiB)

> 注: 上述バージョンのリリース日は 2026 年 11 月 25 日 です. その他のバージョンをダウンロードするか, 上記のリンクが失効している場合は, [Android Studioリリースアーカイブ](https://developer.android.com/studio/archive?hl=en)のページをご覧ください.

上記のファイルをインストールまたは解凍し, Android Studio ソフトウェアを実行します (例: `"D:\android-studio\bin\studio64.exe"`).

#### Android SDK の準備

> 注: コンピュータシステムに既にAndroid SDK (Androidソフトウェア開発キット)がインストールされている場合, この節の内容をスキップできます.

`Android SDK (Android ソフトウェア開発キット)` の設定ページを開く (いずれかの方法):

```text
Help (ヘルプ) | Find action (アクションを検索) # 入力 "Android SDK"
[ または ]
File (ファイル) | Settings (設定) # 検索 "Android SDK"
[ または ]
File (ファイル) | Settings (設定) | Language & Frameworks (言語とフレームワーク) | Android SDK (Android ソフトウェア開発キット)
[ または ]
File (ファイル) | Settings (設定) | Appearance & Behavior (外観と動作) | System Settings (システム設定) | Android SDK (Android ソフトウェア開発キット)
```

`Android SDK場所` の欄が空白の場合は, 右側の `編集` ボタンをクリックし, 表示されるウィンドウで `次へ` ボタンを数回クリックします.

> 注: プロセス中に1つまたは複数の関連契約に同意する必要がある場合があります.

関連するリソースのダウンロードとインストールが完了したら, `完了` ボタンをクリックします.  
上記の `Android SDK場所` の欄が自動的に入力され, SDKの準備が完了します.

#### Android SDKツールの準備

AutoJs6では一部のSDKツール(NDKやCMakeなど)が必要です.

> 注: コンピュータシステムにAutoJs6ですべて必要なAndroid SDKツールがインストールされている場合, この節の内容をスキップできます.

`SDK Tools (SDK ツール)` の設定ページを開く (いずれかの方法):

```text
Help (ヘルプ) | Find action (アクションを検索) # 入力 "SDK Tools"
[ または ]
File (ファイル) | Settings (設定) # 検索 "SDK Tools"
[ または ]
File (ファイル) | Settings (設定) | Language & Frameworks (言語とフレームワーク) | Android SDK (Android ソフトウェア開発キット) | SDK Tools (SDK ツール) (右側のウィンドウにあります)
[ または ]
File (ファイル) | Settings (設定) | Appearance & Behavior (外観と動作) | System Settings (システム設定) | Android SDK (Android ソフトウェア開発キット) | SDK Tools (SDK ツール) (右側のウィンドウにあります) 
```

`パッケージの詳細を表示` を選択し, NDKおよびCMakeをそれぞれクリックして, 対応するバージョンのツールが選択されていることを確認してください, SDKツールのバージョン情報は, AutoJs6プロジェクトのルートディレクトリにある `version.properties` ファイルに記載されています.

#### JDKの準備

AutoJs6プロジェクトが依存する `JDK (Java開発キット)` のリリースバージョンは少なくとも `17` で, それ以下のバージョンは推奨されませんが, 最低でも `21` の使用を推奨します.

2026 年 10 月 2 日 現在, AutoJs6がサポートする最大のJDKバージョンは `26` です.

> 注: コンピュータシステムに適切なバージョンのJDKがインストールされている場合, この節の内容をスキップできます.

JDK は IDE から直接ダウンロードするか, [Oracle サイト](https://www.oracle.com/java/technologies/downloads/) にアクセスしてダウンロードできます.

`Gradle JDK` の設定ページを開く (いずれかの方法):

```text
Help (ヘルプ) | Find action (アクションを検索) # 入力 "Gradle JDK"
[ または ]
File (ファイル) | Settings (設定) # 検索 "Gradle"
[ または ]
File (ファイル) | Settings (設定) | Build, Execution, Deployment (ビルド, 実行, デプロイ) | Build Tools (ビルドツール) | Gradle
```

`Gradle JDK` で異なるバージョンの JDK を選択または追加できます.

リストに適切なバージョンのJDKが存在する場合 (>= `17`), それを選択してください.  
または, `Download JDK (JDK をダウンロード)` を選択して適切な JDK をダウンロードし, `Download (ダウンロード)` ボタンをクリックしてダウンロードが完了するのを待ちます.  
`Add JDK (JDK を追加)` を選択して既存のローカル JDK を追加し, そのディレクトリを指定して JDK を追加することも可能です.

#### AutoJs6リソースのクローン

Android Studio のメインページで `Get from VCS (バージョン管理システムから取得)` ボタンをクリックします.  
`URL (統一リソースロケーターロケーション)` の欄に `https://github.com/SuperMonster003/AutoJs6.git` を入力します,  
`Directory (ディレクトリ)` の欄を必要に応じて特定のパスに変更できます.  
`Clone (クローン)` ボタンをクリックし, AutoJs6 プロジェクト リソースがデバイスにローカルにクローンされるのを待ちます.

> 注: 上記プロセスには[Git (バージョン管理システム)](https://git-scm.com/download)をインストールする必要がある場合があります.

#### AutoJs6プロジェクトのビルド

クローンが完了すると, Android Studio は AutoJs6 のプロジェクト ウィンドウを開き, `Dependencies (依存関係)` の初期ダウンロードおよび Gradle の構築作業を自動的に完了します.

> 注: 上記のプロセスは非常に時間がかかる可能性があります. ネットワーク条件が悪い場合, 異なるボタンをクリックして再試行する必要がある場合があります.

ビルドが自動的に進行しなかった場合, またはプロジェクトを再ビルドする必要がある場合は, 次の手順に従ってください:

- ツールバーの `Run/Debug Configurations` メニューから `app` を選択します. これは AutoJs6 のメインアプリです
- `Build Project` (ハンマーアイコン) のボタンを左側でクリックして, プロジェクトのビルドを開始します. デフォルトのショートカットは CTRL + F9 です
- ビルドが完了するのを待ちます. `Builder Output` タブに "BUILD SUCCESSFUL in 1h 17m 34s" のようなメッセージが表示されます

ビルドに失敗した場合は, `Build` タブでエラーメッセージを確認し, JDK と Android SDK の準備が上記の手順どおりか確認してください. AutoJs6 プロジェクトの [Issues](https://github.com/SuperMonster003/AutoJs6/issues) ページで既存の議論を検索することもできます.

> 注: アプリのビルドおよび実行方法の詳細については, [Android Docs](https://developer.android.com/studio/run?hl=en) を参照してください

#### AutoJs6 プロジェクトのデプロイ (アプリの実行)

プロジェクトが正常にビルドされた後, 実機 (例: スマートフォン/タブレット) や仮想デバイス (例: Android エミュレーター) にアプリとしてデプロイできます.

- ツールバーで `Run/Debug Configurations` メニューから `app` を選択します. これが AutoJs6 のメインアプリです
- 右側の `Available Devices` ドロップダウンから, プロジェクトアプリを実行するデバイス (実機または仮想デバイス) を選択します
- 右側の `Run` (三角形アイコン) のボタンをクリックして, アプリを起動します. デフォルトのショートカットは `F10` です
- デプロイが完了するのを待ちます. 選択したデバイスが自動的にアプリをインストールして実行します

#### AutoJs6 プロジェクトのデプロイ (APKの生成)

プロジェクトをパッケージして, Android デバイスにインストール可能な APK ファイルを生成します:

- デバッグ版 (デバッグバージョン)
    - `Build (ビルド)` | `Build Bundle(s) / APK(s)` | `Build APK(s)`
    - デフォルトの署名が含まれたデバッグ版のインストールパッケージを生成します
    - パスの例: `"D:\AutoJs6\app\build\outputs\apk\debug\"`
- リリース版 (リリースバージョン)
    - `Build (ビルド)` | `Generate Signed Bundle / APK`
    - `APK` オプションを選択します
    - 署名ファイル (新規または選択) を準備して署名付きのリリース版インストールパッケージを生成します
    - パスの例: `"D:\AutoJs6\app\release\"`

> 注: ユーザー向けにリリースするアプリのビルド方法の詳細については, [Android Docs](https://developer.android.com/build/build-for-release?hl=en) を参照してください

#### AutoJs6 用の定義済み Gradle ビルドタスク

プロジェクトのアプリをビルドする以外にも, AutoJs6 はいくつかの定義済み Gradle ビルドタスクをサポートしており, これらは開発者がプロジェクト関連の便利な操作を行うのに役立ちます.

ツールバーの `Run/Debug Configurations` メニューには, 各タスクの左側に象のアイコンが表示される様々な定義済み Gradle タスクがあります.

- AutoJs6 [inrt:assemble]

"inrt" ビルドバリアントをアセンブルし (`app:assembleInrtRelease` タスクを実行), パッケージ化されたアプリのテンプレート APK を生成します.

AutoJs6 のスクリプトパッケージ機能は APK Builder Template プラグインが担い, プラグインに含まれるテンプレートは AutoJs6 Runtime Kit ("inrt" バリアントをもとに `app:generateRuntimeKit` タスクで生成) に由来します. アプリのパッケージにはデフォルトで内蔵テンプレートは含まれません.

> 注: `gradle.properties` の `autojs.apkBuilder.includeBuiltInTemplate` はデフォルトで `false` です. ローカルで互換性の問題をデバッグする場合のみ `true` に設定してください. その場合, タスクの完了後にテンプレートが `app/src/main/assets-app/template.apk` にコピーされ, アプリに同梱されます

- AutoJs6 [app:bundle]

デバッグビルドプロセスの成果物をパッケージします. これは主に [AutoJs6 型定義](https://github.com/SuperMonster003/AutoJs6-TypeScript-Declarations) プロジェクトに使用されます.

タスク実行後, AutoJs6 プロジェクトの最新の JAR ファイルが生成されます. [Android d.ts Generator](https://github.com/NativeScript/android-dts-generator) ([NativeScript](https://github.com/NativeScript) 作) のツールを使用して, AutoJs6 メインアプリの型定義 (d.ts 形式のファイル) を生成できます.

- AutoJs6 [app:digest]

リリースビルドで生成された APK ファイルにダイジェスト情報を付加します. これは, GitHub に最新バージョンの AutoJs6 を公開する前に, 最終的なファイル名を確定するためのものです.

以下は, ダイジェスト情報を付加する前後のファイル名の比較です:

```text
前:
autojs6-v6.8.0-arm64-v8a.apk
後:
autojs6-v6.8.0-arm64-v8a-818d75bb.apk
```

> 参照: [Android Docs](https://developer.android.com/studio/run?hl=zh-cn)

#### AutoJs6 をフォークする場合の注意

ビルドに署名の設定は不要です. プロジェクトのルートに `sign.properties` ファイルがない場合, デバッグ版はデフォルトのデバッグ署名を使用し, リリース版は署名なしのインストールパッケージを生成します.

JitPack でのみ公開されている依存関係 (CircularReveal, Toaster, EasyWindow, commonmark-java) は Maven リポジトリのレイアウトでリポジトリに同梱されており (`libs/jitpack-mirror/` ディレクトリ), ビルドに JitPack へのアクセスは不要です.

AutoJs6 は署名証明書で公式プラグインを識別し, 公式署名者の SHA-256 フィンガープリントは `PluginTrustManager.OFFICIAL_SHA_256` に固定されています. フォークからビルドしたアプリでも公式証明書で署名されたプラグインは公式プラグインとして扱われますが, 他の証明書で署名されたプラグイン (フォーク側でビルドしたプラグインを含む) は公式プラグインとして扱われません.

プラグイン契約ライブラリのソースコードは `plugin-api/` ディレクトリにあり, サードパーティ製プラグインが依存するライブラリは `io.github.supermonster003:autojs6-<ライブラリ名>` の座標で Maven Central に公開されています (common-plugin-api, plugin-tool-api, media-studio-api, pdf-api, xlsx-api). 詳しくは [plugin-api-maven-central.md](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) を参照してください.

******

### <a id="script-development-assistance"></a>スクリプト開発アシスト

******

AutoJs6に対応するスクリプトを開発するには, 適切な開発ツールを使用する必要があります:

- [VSCode](https://code.visualstudio.com/download) / [WebStorm](https://www.jetbrains.com/webstorm/download/) / [HBuilderX](https://www.dcloud.io/hbuilderx.html) ...

PCでスクリプトを作成してデバッグする場合, VSCodeプラグインを使用してPCと携帯電話を接続できます:

- [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension) - AutoJs6 デバッガ (VSCode プラットフォーム エクステンション)

開発ツールを使用してコードを記述する際, コードのインテリセンス機能が開発者のコード記述を支援します:

- [AutoJs6-TypeScript-Declarations](https://github.com/SuperMonster003/AutoJs6-TypeScript-Declarations) - AutoJs6型宣言ファイル (コード補完機能)

AutoJs6に関するAPIおよび使用方法については, 常にアプリケーションドキュメントを参照できます:

- [AutoJs6-Documentation](https://github.com/SuperMonster003/AutoJs6-Documentation) - AutoJs6アプリケーションドキュメント

既存のスクリプト開発プロジェクトを参考にして, 個人のスクリプトプロジェクトのインスピレーションを得ることができます:

- [Ant-Forest](https://github.com/TonyJiangWJ/Ant-Forest) - 蚂蚁森林のエネルギー自動収集スクリプト by [TonyJiangWJ](https://github.com/TonyJiangWJ)
- [Ant-Forest](https://github.com/SuperMonster003/Ant-Forest) - 蚂蚁森林のエネルギー自動収集スクリプト by [SuperMonster003](https://github.com/SuperMonster003)
- [autojs](https://github.com/e1399579/autojs) - Auto.jsのユーティリティスクリプト by [e1399579](https://github.com/e1399579)
- [autojsDemo](https://github.com/snailuncle/autojsDemo) - Auto.jsのデモ例 by [snailuncle](https://github.com/snailuncle)
- [autojs関連リポジトリ](https://github.com/topics/autojs) - GitHubでautojs話題に関するすべてのリポジトリ

******

### 貢献の参加

******

AutoJs6 プロジェクト開発に参加したすべての貢献者に感謝します.

| <span style="word-break:keep-all;white-space:nowrap">貢献者</span> | <span style="word-break:keep-all;white-space:nowrap">コミット数</span> | <span style="word-break:keep-all;white-space:nowrap">最近の提出</span> |
|:------:|:------:|:------:|
| <span style="word-break:keep-all;white-space:nowrap">[X&#x2011;SCI&#x2011;TECH](https://github.com/X-SCI-TECH) `(X.Tech)`</span> | <span style="word-break:keep-all;white-space:nowrap">[1](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+author%3AX-SCI-TECH)</span> | <span style="word-break:keep-all;white-space:nowrap">`2026/11/14`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[DeanTMaxim](https://github.com/DeanTMaxim) `(DeanT.Maxim)`</span> | <span style="word-break:keep-all;white-space:nowrap">[2](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+author%3ADeanTMaxim)</span> | <span style="word-break:keep-all;white-space:nowrap">`2026/08/21`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[djbclark](https://github.com/djbclark) `(Daniel JB Clark)`</span> | <span style="word-break:keep-all;white-space:nowrap">[5](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+author%3Adjbclark)</span> | <span style="word-break:keep-all;white-space:nowrap">`2026/07/14`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[M17764017422](https://github.com/M17764017422)</span> | <span style="word-break:keep-all;white-space:nowrap">[1](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3AM17764017422)</span> | <span style="word-break:keep-all;white-space:nowrap">`2026/03/16`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[iamsanjaymalakar](https://github.com/iamsanjaymalakar) `(Sanjay Malakar)`</span> | <span style="word-break:keep-all;white-space:nowrap">[1](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3Aiamsanjaymalakar)</span> | <span style="word-break:keep-all;white-space:nowrap">`2026/03/09`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[Willie169](https://github.com/Willie169)</span> | <span style="word-break:keep-all;white-space:nowrap">[1](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3AWillie169)</span> | <span style="word-break:keep-all;white-space:nowrap">`2026/03/03`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[LYS86](https://github.com/LYS86) `(Lin)`</span> | <span style="word-break:keep-all;white-space:nowrap">[4](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3ALYS86)</span> | <span style="word-break:keep-all;white-space:nowrap">`2025/12/26`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[wirsnow](https://github.com/wirsnow)</span> | <span style="word-break:keep-all;white-space:nowrap">[1](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3Awirsnow)</span> | <span style="word-break:keep-all;white-space:nowrap">`2025/05/19`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[TonyJiangWJ](https://github.com/TonyJiangWJ)</span> | <span style="word-break:keep-all;white-space:nowrap">[4](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3ATonyJiangWJ)</span> | <span style="word-break:keep-all;white-space:nowrap">`2025/04/24`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[luckyloogn](https://github.com/luckyloogn)</span> | <span style="word-break:keep-all;white-space:nowrap">[3](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3Aluckyloogn)</span> | <span style="word-break:keep-all;white-space:nowrap">`2024/12/31`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[kvii](https://github.com/kvii)</span> | <span style="word-break:keep-all;white-space:nowrap">[1](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3Akvii)</span> | <span style="word-break:keep-all;white-space:nowrap">`2024/10/16`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[chenguangming](https://github.com/chenguangming) `(Tom)`</span> | <span style="word-break:keep-all;white-space:nowrap">[2](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3Achenguangming)</span> | <span style="word-break:keep-all;white-space:nowrap">`2024/05/14`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[LZX284](https://github.com/LZX284) `(AI)`</span> | <span style="word-break:keep-all;white-space:nowrap">[7](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3ALZX284)</span> | <span style="word-break:keep-all;white-space:nowrap">`2023/11/15`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[kojoe&#x2011;code](https://github.com/kojoe-code) `(抠脚本人)`</span> | <span style="word-break:keep-all;white-space:nowrap">[12](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3Akojoe-code)</span> | <span style="word-break:keep-all;white-space:nowrap">`2023/07/12`</span> |
| <span style="word-break:keep-all;white-space:nowrap">[aiselp](https://github.com/aiselp)</span> | <span style="word-break:keep-all;white-space:nowrap">[6](https://github.com/SuperMonster003/AutoJs6/pulls?q=is%3Apr+is%3Amerged+author%3Aaiselp)</span> | <span style="word-break:keep-all;white-space:nowrap">`2023/06/14`</span> |

データは 2026 年 11 月 15 日 に更新されました.

データ項目は `最近の提出` の降順で並べ替えられます.

一部の貢献者は [GitHub Contributors](https://github.com/SuperMonster003/AutoJs6/graphs/contributors) に正常に表示されず, コミット記録が空のままです. 貢献履歴は [プルリクエスト](https://github.com/SuperMonster003/AutoJs6/pulls) から確認できます.

[//]: # (
    # --------------------------------------------------------------#
    # Before committing and pushing to the remote GitHub repository #
    # --------------------------------------------------------------#
    - $projectDir/version.properties
        - Remove the part like [ alpha / beta / ... ] of VERSION_NAME
        - Builds no longer update VERSION_BUILD or BUILD_TIME [ gradle.properties: autojs.gradle.build.*.enabled=false ], so set both by hand in the release commit:
          VERSION_BUILD = versionCode = commit count of the release commit plus 1652 [ git rev-list --count HEAD, plus 1, plus the commits removed by the 2026-10 history cleanup ],
          BUILD_TIME = build time in milliseconds
    - $projectDir/.changelog/lang_zh-Hans.json
        - Update version name and released date [ the "Last Active" cell of the AutoJs6 row in the related projects table follows this date ]
        - Translate into other languages, then run .python/check_translations.py --record-sync after the review
        - Credit ported or superseded pull requests with "by" and "pr #" references
    - $projectDir/.utils [ link: aj6scrapers ]
        - Run single scripts with node instead of run-scrapers.bat when only README data is needed; npm ci first, GITHUB_TOKEN goes in .utils/.env
        - scrape-and-update-readme-template-contributors-table.mjs: contribution table and var_date_contribution_table_data_updated;
          pull requests credited without a GitHub merge go into CREDITED_PULL_REQUESTS of fetch-and-parse-autojs6-merged-pr-commits-statistics.mjs
        - sync-platform-version-data.mjs: Android Studio download links and version names [ reads ../AutoJs6-Gradle-Platform-Versions, run its scrapers first if stale ]
        - scrape-and-inject-rhino-engine-data.mjs: Rhino badge and var_date_rhino_engine_latest_committed
        - Skip the Gradle wrapper, foojay resolver and Android version code scrapers at release time, they change build inputs
        - The scrapers drop the trailing newline of .readme/common.json, restore it
    - $projectDir/.python/generate_markdown.py
        - Re-generate markdown [ link: aj6mdgen ], then run it with --check and run py -m unittest discover -s .python -p "test_markdown*.py"
        - Android Studio and IntelliJ IDEA badges follow MIN_SUPPORTED_*_IDE_VERSION in version.properties when present
    - Related repositories
        - Documentation: re-generate only when its sources changed after the last generation [ link: aj6docgen ];
          push AutoJs6-Documentation and AutoJs6-Plugin-Offline-Docs after the host release is public
        - VSCode extension: check the two-way versions, VSCODE_EXT_REQUIRED_VERSION in version.properties against the Marketplace version
          and requiredClientVersionCode of the extension against the host versionCode; publish the extension to Microsoft only if needed
    - Build
        - Skip app:assembleInrtRelease: app APKs do not bundle the inrt template [ autojs.apkBuilder.includeBuiltInTemplate=false ],
          the Release Runtime Kit workflow builds it from the pushed tag
        - Build signed APKs from a clean checkout of the release commit with app:assembleAppRelease and sign.properties
          [ arm64-v8a, armeabi-v7a, x86, x86_64, universal ]
        - Copy app/build/outputs/apk/app/release/*.apk to app/app/release, then run app:appendDigestToReleasedFiles [ output: app/app/releases ]
        - Check versionName, versionCode [ VERSION_BUILD ] and the signing certificate of the APKs against the previous release
    - Publish
        - Run prepush_check.py, push master, then check Android CI and Markdown integrity
        - Create the GitHub release with tag vX.Y.Z on the release commit: title "X.Y.Z @ YYYY/MM/DD", notes from the zh-Hans changelog of that version
          with the dependency entries folded into one CHANGELOG.md link [ same as the latest release history in README ], assets from app/app/releases
        - The tag runs .github/workflows/release-runtime-kit.yml, which uploads autojs6-runtime-kit-*.zip to the same tag release
          of SuperMonster003/AutoJs6-Runtime-Kits [ never to the AutoJs6 release, users mistook the zip files for the app ]
          and dispatches the APK Builder Template plugin repository; check both runs and that the AutoJs6 release holds only APKs
        - The upload token is AUTOJS6_RUNTIME_KIT_REPO_TOKEN, else AUTOJS6_PLUGIN_REPO_TOKEN [ Contents: write on AutoJs6-Runtime-Kits ];
          to republish the template for an older tag, run its build-from-runtime-kit.yml instead of rerunning this tag workflow
        - Close the issues that the release notes or comments promised to close after the release
)