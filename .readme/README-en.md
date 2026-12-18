<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>SystemHelper</h1>
  <p>
    Android system-assistance and automation application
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

### Languages

******

The current README.md supports the following languages:

 - [简体中文 [zh-Hans]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hans.md)
 - [繁體中文 (香港) [zh-Hant-HK]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-HK.md)
 - [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-TW.md)
 - English [en] # current
 - [Français [fr]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-fr.md)
 - [Español [es]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-es.md)
 - [日本語 [ja]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ja.md)
 - [한국어 [ko]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ko.md)
 - [Русский [ru]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ru.md)
 - [العربية [ar]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ar.md)

******

### Introduction

******

SystemHelper is an independently maintained Android system-assistance and automation application.

This repository is an independent downstream derived from AutoJs6, not an official AutoJs6 project or release. Applicable upstream licenses, copyright notices, and provenance are preserved while the application identity, module boundaries, and locally reviewed plugin implementations are separated incrementally.

* [Upstream project history and source notes](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [Archived protocol specifications](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

******

### Functions

******

* Can be used as a JavaScript IDE (code completion/variable renaming/code formatting)
* Supports automation based on [Accessibility Service](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService)
* Supports floating button quick actions (script recording and running/view package name and activity/layout analysis)
* Supports Selector API and provides control traversal/information retrieval/control operations (similar to [UiAutomator](https://developer.android.com/training/testing/ui-automator))
* Supports layout interface analysis (similar to Android Studio's LayoutInspector)
* Supports recording functionality and playback of recorded actions
* Supports screen capture/save screenshots/color search in images/image matching
* Supports [E4X](https://en.wikipedia.org/wiki/E4X) (ECMAScript for XML) for interface writing
* Supports packaging script files or projects into APK files
* Supports expanded functionality using Root privileges (screen click/slide/record/Shell)
* Supports use as a Tasker plugin
* Supports connection with VSCode for desktop development (requires the separately maintained upstream [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension))

Plugin Center reads native page alignment from the official index and installed manifests, and warns before installing or enabling incompatible versions on 16 KB devices. [Android 16 KB page-size guidance](https://developer.android.com/guide/practices/page-sizes)

Plugin Center listings are catalog metadata for separately distributed packages, not bundled implementations. An index entry or APK hash is not source verification; see the [source inventory and review notes](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md#plugin-center-sources).

******

### Environment

******

- Android Operating System
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://zh.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] and above

The SystemHelper [releases page](https://github.com/JimsZack/systemhelper/releases) currently provides three APKs: arm64-v8a, armeabi-v7a, and universal, for different bundled native-library CPU architectures:

- `arm64-v8a`: 64-bit ARM devices, which covers almost all recent phones and tablets
- `armeabi-v7a`: 32-bit ARM devices, mostly older phones, or systems that run only 32-bit apps
- `universal`: contains all of the ABIs above and installs on any device, while being only slightly larger than a single-ABI APK (about 1.2 MB more in 6.8.0)

If unsure, download the APK whose file name contains `universal`; all APKs share the same signature and version code, so they can later be installed over each other.

******

### Manual

******

The application documentation lives in the repository under app/src/main/assets-app/doc/ and is updated with each release; for the historical lineage of the upstream AutoJs6 documentation, see docs/upstream/.

* [Application Documentation](https://github.com/JimsZack/systemhelper/tree/master/app/src/main/assets-app/doc)
* [Troubleshooting](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md)
* [Project Compilation and Build](#project-compilation-and-build)

******

### Release History

******

# v6.9.2

###### 2026/12/10 - SystemHelper 6.9.2

* `Feature` Replaced the inherited Android robot launcher artwork with an original SystemHelper shield-and-plus icon.
* `Improvement` Generated localized READMEs now distinguish upstream manuals and the separately maintained VSCode extension, explain that Plugin Center listings point to external packages, and provide SystemHelper build steps.
* `Improvement` Versioned protocol snapshots now live in docs/upstream-protocol/ with source and license notices retained.
* `Improvement` Some dependency or local library version adjustments _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v692)_

# v6.9.1

###### 2026/12/10 - SystemHelper 6.9.1

* `Feature` Plugin Center settings add an opt-in switch for File Inspector's built-in source. It is off by default; enabling it uses the implementation bundled with SystemHelper, while disabling it preserves the standalone plugin fallback.
* `Improvement` File Inspector accesses only the user-selected content URI in read-only mode and uses bounded streaming. The source is integrated under MPL-2.0, with upstream provenance and notices retained in NOTICE.
* `Improvement` Some dependency or local library version adjustments _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v691)_

# v6.9.0

###### 2026/12/10 - SystemHelper 6.9.0

* `Hint` SystemHelper 6.9.0 continues from the AutoJs6 6.8.1 source under its own application identity.
* `Feature` Plugin Center settings add an opt-in switch to use the built-in source for APK Builder Template. It is off by default; enabling it uses the implementation bundled with SystemHelper, while disabling it leaves the standalone plugin route unchanged.
* `Fix` Host release APKs now package the built-in template and default signing keystore together, and CI verifies both assets.
* `Improvement` The APK Builder implementation is shared by the host and standalone plugin project; the source inventory records index origins and per-entry review status.
* `Improvement` Some dependency or local library version adjustments _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v690)_

##### For more release history, refer to

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-en.md)

******

### <a id="project-compilation-and-build"></a>Project Compilation and Build

******

Open this repository in Android Studio and install the Android SDK/NDK versions configured in version.properties. GitHub Actions uses JDK 21.

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

Optional local Release signing is configured in the root sign.properties file, which is ignored by Git. Without it, local Release builds are unsigned. Never commit signing keys or passwords.

Android CI runs app and module tests, packaging checks, and API 35 emulator URI/Intent tests. Confirm [GitHub Actions](https://github.com/JimsZack/systemhelper/actions) passes before publishing.

******

### Contribution

******

Contributor listings cover this repository only. See [GitHub Contributors](https://github.com/JimsZack/systemhelper/graphs/contributors) or [Pull Requests](https://github.com/JimsZack/systemhelper/pulls).