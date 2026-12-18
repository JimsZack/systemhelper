<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>SystemHelper</h1>
  <p>
    Android 向けシステム支援・自動化アプリケーション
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

SystemHelper は、独立して保守されている Android 向けシステム支援・自動化アプリケーションです。

このリポジトリは AutoJs6 から派生した独立の下流プロジェクトであり、AutoJs6 の公式プロジェクトやリリースではありません。適用される上流のライセンス、著作権表示、出典情報を保持しつつ、アプリの識別情報、モジュール境界、ローカルで検証したプラグイン実装を段階的に分離しています。

* [上流プロジェクトの履歴と出典](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [アーカイブされたプロトコル仕様](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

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
* VSCode を使ったデスクトップ開発に対応（別途保守されている上流の [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension) が必要）

プラグインセンターは公式インデックスとインストール済み manifest のページアラインメントを読み取り、16 KB デバイスで非対応バージョンをインストールまたは有効化する前に警告します。[Android の 16 KB ページサイズガイド](https://developer.android.com/guide/practices/page-sizes)

プラグインセンターの一覧は個別配布パッケージへのカタログメタデータであり、組み込み実装ではありません。インデックス項目や APK ハッシュだけではソースコードの検証になりません。[ソース一覧と確認記録](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md#plugin-center-sources)を参照してください。

******

### 環境

******

- Androidオペレーティングシステム
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://ja.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] 以上

SystemHelper の[リリースページ](https://github.com/JimsZack/systemhelper/releases)では現在、arm64-v8a、armeabi-v7a、universal の3種類の APK を提供しています。内蔵ネイティブライブラリの CPU アーキテクチャが異なります:

- `arm64-v8a`: 64 ビット ARM デバイス. 近年のほぼすべてのスマートフォンとタブレットが該当します
- `armeabi-v7a`: 32 ビット ARM デバイス. 主に古いスマートフォン, または 32 ビットアプリのみを実行するシステム
- `universal`: 上記すべての ABI を含み, どのデバイスにもインストールできます. サイズは単一 ABI 版よりわずかに大きいだけです (6.8.0 では約 1.2 MB 増)

迷ったときはファイル名に `universal` を含む APK をダウンロードしてください. すべての APK は署名とバージョンコードが同じなので, 後から相互に上書きインストールできます.

******

### マニュアル

******

アプリのドキュメントはリポジトリ内の app/src/main/assets-app/doc/ にあり、バージョンごとに更新されます。上流 AutoJs6 ドキュメントの由来は docs/upstream/ を参照してください。

* [アプリケーションドキュメント](https://github.com/JimsZack/systemhelper/tree/master/app/src/main/assets-app/doc)
* [トラブルシューティング](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md)
* [プロジェクトのコンパイルとビルド](#project-compilation-and-build)

******

### リリース履歴

******

# v6.9.2

###### 2026/12/10 - SystemHelper 6.9.2

* `新機能` 継承していた Android ロボットのアイコンを,SystemHelper 独自の盾とプラス記号のアイコンに置き換えました.
* `改善` 翻訳版 README で上流マニュアルと別途保守される VSCode 拡張機能を区別し,Plugin Center の一覧が外部パッケージを指すことを説明し,SystemHelper のビルド手順を追加しました.
* `改善` バージョン付きプロトコルのスナップショットを docs/upstream-protocol/ に移し,出典とライセンス表記を保持しました.
* `改善` 一部の依存関係またはローカルライブラリのバージョン調整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v692)_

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

##### より詳細なリリース履歴については, こちらを参照してください

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-ja.md)

******

### <a id="project-compilation-and-build"></a>プロジェクトのコンパイルとビルド

******

このリポジトリを Android Studio で開き、version.properties に記載された Android SDK/NDK をインストールしてください。GitHub Actions は JDK 21 を使用します。

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

ローカル Release 署名は任意で、Git から除外されるルートの sign.properties で設定します。このファイルがない場合、ローカル Release ビルドは未署名です。署名鍵やパスワードをコミットしないでください。

Android CI はアプリとモジュールのテスト、パッケージ検証、API 35 エミュレーターでの URI/Intent テストを実行します。公開前に [GitHub Actions](https://github.com/JimsZack/systemhelper/actions) が成功していることを確認してください。

******

### 貢献の参加

******

貢献者一覧はこのリポジトリのみを対象とします。[GitHub Contributors](https://github.com/JimsZack/systemhelper/graphs/contributors) または [Pull Requests](https://github.com/JimsZack/systemhelper/pulls) をご覧ください。