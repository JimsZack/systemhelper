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

The current manual still links to the upstream AutoJs6 documentation for compatibility reference; SystemHelper-specific application documentation will be developed incrementally.

* [Application Documentation](https://supermonster003.github.io/AutoJs6-Documentation)
* [Troubleshooting](https://supermonster003.github.io/AutoJs6-Documentation/#/qa)
* [Project Compilation and Build](#project-compilation-and-build)

******

### Release History

******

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

# v6.8.1

###### 2026/12/05 - Final version; the project is no longer maintained

* `Hint` AutoJs6 announced its permanent end of maintenance on 2026/12/2, and 6.8.1 is the final version; the source code, documentation and past discussions remain on GitHub, and the repositories will be archived as read-only in 2026/12
* `Hint` The domain autojs6.com no longer belongs to this project after it expires on 2027/3/23, and the online documentation and short links in older versions stop working then; please rely on the addresses on GitHub, and the documentation now lives at https://supermonster003.github.io/AutoJs6-Documentation/
* `Hint` The Pinyin4j plugin 1.4.0 and the Java Libraries plugin 1.0.0 require AutoJs6 6.8.1; after upgrading, scripts can use their Java classes directly again (such as net.sourceforge.pinyin4j.PinyinHelper, org.apache.commons.lang3.StringUtils), written as before 6.8.0, and packaged apps can include these classes too
* `Hint` Packaged apps no longer contain the features used only by AutoJs6; modules that need plugins, such as camera, gallery and terminal, are unavailable in packaged apps and report PACKAGED_APP_UNAVAILABLE when called
* `Feature` "Plugin Required" dialog, for listing the missing plugins when a script fails because plugins are missing; tapping "Install" opens the plugin installation wizard with these plugins selected (when running in the background, a notification is sent instead and an install link is given in the log)
* `Feature` The plugin lists of the Plugin Center and the home Plugins tab support filtering by category: the chip row above the list shows each category with its number of plugins, and works together with search, filter and sort (AutoJs4 Runtime moves to "Script runtimes", and Bundled Libraries and Java Libraries to the new "Script libraries")
* `Feature` The plugin lists of the Plugin Center, the home Plugins tab and the plugin installation wizard support several columns, and the Plugin Center and the Plugins tab also support split panes, each with its own category, filter, sort and search (columns follow the list width by default, or can be set separately for portrait and landscape; in narrow columns the buttons move into the "More" menu and the state is shown by the color of the name and an icon) (entry: Plugin Center menu > Multi-column)
* `Feature` Plugin Center can update all updatable plugins at once: the number of updatable plugins and their total size are shown above the list, tapping "Update all" opens a checklist, and after confirming, the ticked plugins are downloaded and installed one after another (the update can be stopped midway, and packages already downloaded are kept; plugins that are switched off stay off after the update)
* `Feature` The plugin lists of the Plugin Center and the home Plugins tab support multi-select by long press, for enabling, disabling, updating, installing, uninstalling and hiding the selected plugins in batch, and for showing or hiding their launcher icons (each action applies only to the plugins it fits, and afterwards a message tells how many were processed and skipped)
* `Feature` "Prefetch update packages" switch and "Package cache" option on the global settings page of Plugin Center: the former downloads new plugin versions in advance with the daily update check on an unmetered network, and the latter is for viewing and clearing downloaded installation packages (prefetching requires "Auto check plugin updates" to be on) (entry: Plugin Center menu > Global settings)
* `Feature` "Open plugin settings", "Release history" and "About plugin and developer" on the plugin settings page of Plugin Center, for opening the plugin's own settings page (such as the port and token of MCP Server), viewing what changed in each version, and viewing the developer information and opening the project page, respectively; third-party plugins can declare their settings page in the manifest (see Project documentation > [Plugin settings page entry](https://supermonster003.github.io/AutoJs6-Documentation/#/plugins?id=%e6%8f%92%e4%bb%b6%e8%ae%be%e7%bd%ae%e9%a1%b5%e5%85%a5%e5%8f%a3))
* `Feature` "Choose ABI to download and install" option in the menu of the plugin details dialog, for choosing by hand which ABI version of a plugin to download (items that do not apply are grayed out with the reason); the chosen ABI is remembered per plugin and reused by later updates, and can be set back to "Automatic" (entry: Plugin Center > plugin details > menu > Choose ABI to download and install)
* `Feature` Scripts can use the Java classes exported by official plugins directly again, written as before 6.8.0 (currently Pinyin4j from the Pinyin4j plugin 1.4.0 or later, and Apache Commons Lang3, Commons IO and Jackson from the Java Libraries plugin 1.0.0 or later); when the plugin is not installed or not enabled, or a Java library no longer built in since 6.8.0 is used, the error message is followed by install guidance or a replacement module
* `Feature` Packaged apps can include the Java packages of official plugins used by scripts (currently the Pinyin4j and Java Libraries plugins), so devices running the packaged app no longer need these plugins installed (the plugins must be installed and enabled on the packaging device; if the packages cannot be included, the dialog shown after a successful build explains why)
* `Feature` alarms module, for creating, modifying, deleting and querying alarms, controlling ringing alarms, using timers and a stopwatch, and binding scripts to alarms or listening for alarm events in scripts (requires the 3-Chime Alarm plugin; timers and the stopwatch require 1.1.0 or later)
* `Feature` Holidays and dismiss challenges for the alarms module: alarms.holidays looks up holidays and makeup workdays, and alarms can skip holidays or ring only on workdays; a new alarm can require solving math problems, shaking the phone or typing text before it can be dismissed (holidays require 3-Chime Alarm 1.2.0 or later, and dismiss challenges require 1.3.0 or later)
* `Feature` alarms.system, for setting alarms and timers through the system clock app, opening the alarm or timer list, dismissing or snoozing a ringing alarm, and querying the next alarm in the system (no plugin required; the actual result depends on the system clock app)
* `Feature` camera module, for listing cameras, previewing in ui layouts or floating windows, analyzing frames one by one (frames can be passed directly to modules such as ocr and barcode for recognition), taking photos, and controlling flash, zoom, exposure and focus (requires the 3-Prism Camera plugin) (see Sample code > 3-Prism Camera)
* `Feature` video and audio modules (also available as $video / $audio), for processing video and audio, such as trimming, concatenation, speed changes, transcoding, capturing frames, making GIFs, subtitles and mixing, also usable in Node.js and Bun scripts (requires the 3-Slate Studio plugin; Bun scripts need "Bun video and audio" turned on in the Bun Runtime plugin settings) (see Sample code > 3-Slate Studio)
* `Feature` video.record and audio.record, for recording the screen (optionally together with the microphone or the sound played by the device) and recording audio; the file is saved to the target path only after recording stops, and no file is left behind when recording is cancelled or fails, which also applies to the recorder module of Node.js and Bun scripts (no plugin required; call images.requestScreenCapture before recording the screen)
* `Feature` xlsx module (also available as $xlsx), for reading, writing, converting, merging, splitting and encrypting xlsx/xlsm/xls/csv/tsv/ods spreadsheet files, editing worksheets cell by cell, producing reports by filling data into templates, adding charts, rendering spreadsheets as images and showing spreadsheets in a viewer (requires the 3-Tally Sheet plugin; templates, charts, images and ods require 1.1.0 or later) (see Sample code > 3-Tally Sheet)
* `Feature` pdf module (also available as $pdf), for reading the information, text and outline of PDFs, rendering pages as images, merging, splitting and reordering pages, creating PDFs from images, text or HTML, encrypting, filling in forms, adding watermarks and page numbers, compressing, changing document properties, and turning scanned documents into searchable PDFs (requires the 3-Paper PDF plugin; forms, watermarks, compression and searchable PDFs require 1.1.0 or later, and searchable PDFs also require any OCR plugin) (see Sample code > 3-Paper PDF)
* `Feature` Packaged apps support the xlsx and pdf modules, requiring the 3-Tally Sheet or 3-Paper PDF plugin at runtime (the required permissions are added automatically when packaging; Node.js projects need to declare the files capability, and Bun projects need to declare xlsx.control or pdf.control in hostCapabilities)
* `Feature` The "Build APK" page adds "Languages to keep" and "System services" options, for keeping only some of the interface languages to make the app smaller, and for leaving out the accessibility service or the notification listener service so that the packaged app does not appear in the matching system lists (requires the APK Builder Template plugin 1.3.0 or later)
* `Feature` The menu of the project config page adds "Use canonical keys", which renames the alias keys in project.json (such as package, version_code, splashText) to their canonical keys at once, with all settings unchanged (see Project documentation > [Use canonical keys](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e6%94%b9%e7%94%a8%e8%a7%84%e8%8c%83%e9%94%ae%e5%90%8d)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_
* `Feature` Official plugins can open the code they generate in the AutoJs6 editor as a new unsaved script, which is saved after the user confirms
* `Feature` Export, import and periodic backups on the "Manage AutoJs6 settings" page support the settings of official plugins: plugins containing keys or tokens are unchecked by default and saved encrypted, and settings.categories and settings.export can also list and export plugin settings (requires plugin support, starting with 3-Macaw Speech 1.5.0, MCP Server 1.3.0 and 3-Stove Agent 1.4.0 or later) (see Project documentation > [Settings](https://supermonster003.github.io/AutoJs6-Documentation/#/settings))
* `Feature` Companion packs (.aj6pack files), for putting official plugins, settings, the permission profile and the scripts in the working directory into one file, so that a device with a freshly installed AutoJs6 gets its plugins installed, settings imported, permissions requested and files written in one go (credentials are encrypted, and the pack is checked and confirmed before it is applied) (entry: Settings > Manage AutoJs6 settings > Export companion pack / Apply companion pack) (see Project documentation > [Companion Pack](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack))
* `Feature` Companion packs can be deployed from a computer over adb to one or more devices: with the command line tool autojs6-companion (npm package) on the computer, one command installs AutoJs6 and the plugins, grants permissions, imports settings and writes files, usually with no tap on the device (requires USB debugging) (see Project documentation > [Companion Pack](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack?id=从电脑部署))
* `Feature` "Clear plugin center cache" option on the Developer options page, for clearing the online index, installed plugin information, downloaded installation packages and icon cache (entry: Settings > Developer > Developer options > Cache and reset)
* `Feature` "Screen capture scope" option on the Settings page, for choosing a single app or the entire screen in the screen capture permission dialog on Android 14 and later (the entire screen by default; when only a single app is captured, capture coordinates may differ from screen coordinates) (entry: Settings > Script running) _[`issue #591`](https://github.com/SuperMonster003/AutoJs6/issues/591)_
* `Feature` The notification of "Screen capturer foreground service" names the current capturers (script file name, web page title, MCP client name or plugin name) and gains a "Stop" button for ending all screen capture sessions (for systems that offer no way to stop screen capture, such as HyperOS) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `Feature` "Restart when not responding" option on the Settings page, for restarting AutoJs6 automatically when its main thread stays unresponsive for the selected time (for example, a script looping forever on the UI thread), and "Hang reports" in the developer options, for viewing the reports written (60 seconds by default; at most 2 automatic restarts within 10 minutes) (entry: Settings > Script running)
* `Feature` Debugging of AutoJs6 scripts (TypeScript included) and Node.js scripts with VS Code and other debuggers that support the Debug Adapter Protocol (DAP) through the 3-Probe Debugger plugin, with breakpoints, logpoints, data breakpoints, stepping, the call stack and variable viewing; scripts can use the debugging module to tell whether they are being debugged (data breakpoints require the plugin 1.1.0 or later; debugging in VS Code requires the VSCode plugin 1.3.0 or later; debugging Node.js scripts also requires the Node.js Runtime plugin 2.2.0 or later) (see Sample code > 3-Probe Debugger) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
* `Feature` "Debug service" switch in the home drawer, for starting the debug service of the 3-Probe Debugger plugin for debuggers to connect to, and "Debug run" in the file manager and the editor, for letting a script wait for a debugger to connect before it runs (requires the 3-Probe Debugger plugin)
* `Feature` A debug panel at the bottom of the code editor while debugging, with four pages: "Variables", "Watch", "Call Stack" and "Breakpoints", supporting conditional breakpoints, logpoints and data breakpoints (pausing when a value changes); breakpoints and watch expressions are saved with the file, and breakpoints in child threads and timer callbacks also stop (with the Ace engine, setting breakpoints by long-pressing a line number requires the Ace Editor plugin 2.51.0 or later)
* `Feature` The speech module supports loading the speech engines in advance and keeping them loaded (speech.prepare and the keepLoaded option), background wake sessions, and reading and writing the resident wake word (speech.resident), which can also be set to run a script; recognition results can also carry a timestamp for each word, for making subtitles (requires 3-Macaw Speech 1.6.0 or later, and timestamps require 1.7.0 or later) (see Project documentation > [Speech](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `Feature` The speech.wake method supports the autoYield option, for yielding the microphone while another app (such as a recorder or the voice input of a keyboard) records and resuming after it stops; pause/resume methods of wake sessions and pause/resume methods and paused property of the speech.resident object, for pausing wake word detection and releasing the microphone; the speech.resident.set method supports autoYield, for setting whether the resident wake word yields the microphone while another app records; when another app is recording and the plugin cannot open the microphone or only receives silence, the error code is MICROPHONE_BUSY (requires 3-Macaw Speech 1.7.0 or later) (see Project documentation > [Speech](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `Feature` File manager favorites and recent items, for keeping frequently used directories and files and listing recently opened files and directories; entries can be dragged to reorder, pinned and removed, and tapping an entry can be set to open it directly or to go to the file location (recent directories need "Record folders" turned on) (entry: path menu > Favorites / Recent, Settings > File explorer)
* `Feature` The file list of the file manager can show several columns, and the main file page can also be split into panes, each with its own directory and back / forward history, with files copied and moved straight between panes (columns follow the list width by default, and the numbers of columns and panes can also be set separately for portrait and landscape) (entry: path menu > Multi-column, Settings > File explorer > Multi-column)
* `Feature` The lists of the main file page of the file manager, Plugin Center and the home Plugins tab support pinching: pinching in adds a column and spreading the fingers removes one (with split panes, it adds or removes a pane), and while pinching, a floating bar at the bottom switches the display mode and adjusts the number
* `Feature` File manager "Customize menu items" page, for adjusting the order, visibility and grouping of the items in the file and folder menus (long-press and drag to reorder; the default can be restored in one tap) (entry: file / folder menu > More > Customize menu items, Settings > File explorer > Customize menu items)
* `Feature` A top-level menu for each plugin in the file and folder menus, holding the actions of the plugin (such as the "AutoJs4" menu, shown only while the AutoJs4 Runtime plugin is installed); "Version history", "Send" and "Open by other apps" moved into "More", and the "Install AutoJs4 Runtime" item is removed (the plugin can be installed from the Plugin Center)
* `Feature` File manager supports opening xlsx/xlsm/xls/csv/tsv/ods spreadsheet files through the 3-Tally Sheet plugin and using the spreadsheet tools on ods files (without the plugin, a prompt offers to install it from the Plugin Center; ods requires the 3-Tally Sheet plugin 1.1.0 or later)
* `Feature` File manager supports opening PDF files through the 3-Paper PDF plugin, and "Make searchable PDF" in the menu of a PDF file runs text recognition on a scanned PDF and creates a searchable copy in the same folder (without the plugin, a prompt offers to install it from the Plugin Center; making searchable PDFs requires the 3-Paper PDF plugin 1.1.0 or later and any OCR plugin)
* `Fix` Issue where input fields in some dialogs kept their underline in the theme color while showing an error message, unlike their labels, which had turned to the error color
* `Fix` Issue where "Shortcut backup" took the place of "Plugins" in the app icon's shortcut menu; restored the Plugin Center entry with consistent icon and label styling
* `Fix` Issue where unavailable items in toolbar menus had the same color as available ones in the light theme, making them hard to tell apart
* `Fix` Issue where, with night mode set to "Follow system", some icons and colors in Plugin Center and other screens kept the previous theme when AutoJs6 was opened after the system light or dark theme had been switched while it was not running
* `Fix` Issue where category titles on the settings page and similar pages were aligned to the left in right-to-left layouts when showing left-to-right text, opposite to the alignment of the settings items
* `Fix` Issue where launching a script through an Intent with a local path without the file:// prefix showed "Cannot process file", and options of app.startActivity / app.intent given as strings concatenated at runtime were ignored, so the target app could not be taken to the specified page _[`issue #587`](https://github.com/SuperMonster003/AutoJs6/issues/587)_
* `Fix` Issue where key, touch, notification and other event listeners of the events module ran on the UI thread, so that calling click in them made the app unresponsive and calling methods such as findOne threw errors _[`issue #590`](https://github.com/SuperMonster003/AutoJs6/issues/590)_
* `Fix` Issue where AutoJs6 crashed, turning off the accessibility service as well, when a JS function passed as a Java interface (such as the listener of view.setOnClickListener) threw an exception on the UI thread (now only the failing script ends)
* `Fix` Issue where currentPackage / currentActivity / currentComponent still returned the previous app for a while after returning to the launcher or back to an app from the recents, and threw an exception that stopped the script after the Shizuku user service ended unexpectedly (see Project documentation > [Foreground app](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=%e5%89%8d%e5%8f%b0%e5%ba%94%e7%94%a8%e7%9a%84%e5%88%a4%e5%ae%9a-foreground-app)) _[`issue #585`](https://github.com/SuperMonster003/AutoJs6/issues/585)_
* `Fix` Issue where setTimeout / setInterval timers never ran while a listener was slow (such as the output event listener of a shell.spawn process that keeps printing)
* `Fix` Issue where several scripts or engines capturing the screen at the same time interrupted each other, so that captures failed and the permission dialog kept popping up; captureScreen waited a long time and then returned a stale frame after another screen mirroring or recording started; and asynchronous screen capture occasionally crashed _[`issue #551`](https://github.com/SuperMonster003/AutoJs6/issues/551)_
* `Fix` Issue where hasService of shizuku.state could stay false while Shizuku was running and had granted access, and shizuku commands run before Shizuku connected wrongly reported "No permission to access Shizuku" (they now wait for the connection first, and report "Shizuku is not running or not connected yet" if it still does not connect)
* `Fix` Issue where, after "Usage stats access" was granted with an adb command, the home drawer and the Permission wizard still showed it as not granted, and auto.setFlags with useUsageStats still reported the permission as missing
* `Fix` Issue where the http module kept its previous way of connecting after the system proxy was turned on, turned off or changed, and client.proxy set to null did not follow the system proxy
* `Fix` Issue where the Rhino engine could throw an exception when reading the call stack of an Error object (such as new Error().stack) in an async function
* `Fix` Issue where source files saved in the editor while a Node.js project was running were restored to their content from the start of the run once it ended
* `Fix` Issue where scrolling the list or switching home tabs with a swipe starting on a plugin icon in Plugin Center triggered a long press by mistake; options of the home floating button menu could not be tapped when it was expanded again while collapsing; switching to the Plugins tab right after the home page opened could cause a crash; the "Plugin center" icon in the floating button menu was too small; and long-pressing the floating button on other tabs after the page was recreated still opened Plugin Center
* `Fix` Issue where the empty-state hint of Plugin Center and the home Plugins tab sometimes still covered the plugin list after it had finished loading
* `Fix` Issue where the home page kept redrawing while the welcome prompt was shown, increasing battery drain
* `Fix` Issue where the enabled state of a plugin newly installed or just switched on in Plugin Center was not saved when AutoJs6 was ended right afterwards, and an enabled plugin was switched off permanently when its signature could not be read for a moment (such as during a reinstall)
* `Fix` Issue where, after Plugin Center briefly failed to connect to a plugin, script calls to that plugin kept reporting "is not enabled in Plugin Center" or wrongly reported "Missing plugin" (the plugin is now reconnected first, and if it still cannot be connected, the list shows "Switched off for now" with the reason for it, distinct from switching it off by hand)
* `Fix` Issue where Plugin Center offered plugin updates that need a higher version of AutoJs6, leaving the plugin impossible to enable after the update (such updates are now not offered until AutoJs6 meets the requirement, and the required version is stated before installing)
* `Fix` Issue where, on x86_64 emulators with ARM translation (such as MuMu Player), plugins such as OpenCV, ImageQuant and 3-Block Compose chose native libraries by the ABI of the device instead of that of the AutoJs6 process and failed to load (ordinary phones are not affected)
* `Fix` Plugin install wizard recorded a plugin as cancelled although it had been installed when "Stop installing" was tapped just as its installation was finishing
* `Fix` Issue where, when another app on the device was registered as an APK installer (such as MT Manager), an app chooser popped up before every plugin or APK installation (APKs now go straight to the system's own installer)
* `Fix` Issue where plugin update details were not shown in the app language, and release history was empty or missed versions
* `Fix` Issue where turning the MCP Server switch on again always failed after it was turned off before startup finished, and the switch was turned off after the system force-stopped the MCP Server plugin (the plugin is now woken and reconnected automatically, and when it cannot be recovered for now, the reason and suggested settings are shown)
* `Fix` Issue where opening the MCP Server settings from the home drawer opened the plugin settings page of Plugin Center instead of the plugin's own settings page when the MCP Server switch had never been toggled in Plugin Center _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `Fix` Issue where, when the system blocked the connection between AutoJs6 and official plugins (such as the association start and background restrictions of vivo / ColorOS / Flyme and similar systems), the MCP Server switch and Plugin Center only gave vague or English messages, and "Activate" had to be tapped twice (they now show "Connection blocked by the system" and the items to allow in the system settings, and can open the matching settings page directly) _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `Fix` Issue where, when an accessibility companion plugin (such as 3-Adapt A11y) was set to follow AutoJs6, its accessibility service was turned off after the system force-stopped the plugin and had to be turned on again by hand (AutoJs6 now turns it back on with its own Root, "Write secure settings" or Shizuku permission)
* `Fix` Issue where the connection between AutoJs6 and a plugin was never released after 3-Stove Agent disconnected before the connection completed, browsing an archive returned early, packaging was aborted, or an operation calling a plugin was cancelled just as it connected
* `Fix` Issue where, when the script directories set in the 3-Stove Agent plugin did not meet the requirements, the first connection only reported a timeout without giving the reason, and scripts calling an AI plugin and 3-Stove Agent tasks waited out the whole request timeout before failing when the plugin could not be connected (the reason is now given at once, and ai.agent.status also explains why the connection failed) _[`issue #589`](https://github.com/SuperMonster003/AutoJs6/issues/589)_
* `Fix` Issue where the packaging dialog stayed stuck without any notice after the system paused the APK Builder plugin process during app packaging, and cancelling during the signing step was treated as a failed packaging (requires the APK Builder Template plugin 1.3.0 or later)
* `Fix` Issue where, when the code editor used the Ace engine, a slow engine response caused the text from before the changes to be saved or run, and after the Ace Editor plugin was updated while AutoJs6 was running, the engine was loaded twice and the screen flashed white every time a file was opened
* `Fix` Issue where, on Android 7.x, tapping the text area did not bring up the soft keyboard when the code editor used the JsDroidEditor engine, and saving scripts failed with fchmod EPERM and Save As to external storage did not work
* `Fix` Issue where the app crashed after switching to the background or opening another page such as the log page while the code editor had large unsaved changes
* `Fix` Issue where "Beautify code" always reported a failure when the code editor used the JsDroidEditor engine, and formatting split numeric separators, BigInt literals and private class members, causing syntax errors (when formatting fails, the reason is now given and the code stays as it was)
* `Fix` Issue where "Copy" on the log page stalled the interface when there were many logs, and copied nothing on some devices (it now copies the latest part that the clipboard can hold and shows the number of entries, and the logs can also be shared or exported as a file instead)
* `Fix` Issue where turning on server mode on Android 17 and later turned the switch off again immediately, server mode could not be turned on when local network discovery failed to start, and the address shown did not update after a network switch (an explanation now appears when the "Local network" permission is missing, and the reason is given when server mode cannot be turned on) _[`issue #600`](https://github.com/SuperMonster003/AutoJs6/issues/600)_
* `Fix` Issue where transferring large data with the VSCode or JetBrains plugin led to the other side being wrongly taken for unresponsive and disconnected, projects without packageName and similar fields could not run through the VSCode plugin, and the runtime could not be reclaimed after a run ended (the reason why extracting a project failed is now shown in the VSCode output) _[`issue #597`](https://github.com/SuperMonster003/AutoJs6/issues/597)_
* `Fix` Issue where some texts in the multilingual interface were mistranslated or missing translations
* `Fix` Issue where opening documentation pages other than the home page showed 404 when the documentation source was set to "Online docs"
* `Fix` Issue where, on Android 7.0, online documentation did not load, and scripts failed certificate validation when accessing HTTPS addresses of github.io and autojs6.com
* `Fix` Issue where launch options written as hideLogs, hideSplash and the like in project.json took the opposite effect in packaged apps, and their values flipped each time the project config was saved; values already flipped are not changed back automatically, so please check them once or use logsVisible and the like instead _[`issue #596`](https://github.com/SuperMonster003/AutoJs6/issues/596)_
* `Fix` Issue where, when project.json had format errors that could not be repaired automatically, options written with some key names, single quotes, escapes, unquoted values, comments or extra commas were ignored and took their default values, and keys of the same names in node, bun or agent were read as the project config (see Project documentation > [Key names and reading rules](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e9%94%ae%e5%90%8d%e4%b8%8e%e8%af%bb%e5%8f%96%e8%a7%84%e5%88%99))
* `Fix` After saving on the project config page, the project folder showed as a file of unknown type (a question mark icon with a size, and no "Run" and "Edit" buttons) when the file manager went back to the folder above the project
* `Fix` Issue where plugin actions in the file manager menus kept their names in the previous language after the interface language was switched, and tapping these actions while the plugin list was refreshing did nothing
* `Fix` "Copy to" in the file manager copying a directory into itself or one of its subdirectories again and again without end (a prompt now says this cannot be done, for moving too)
* `Fix` Issue where prompts popping up from the bottom during multi-select in the file manager and Plugin Center covered the multi-select toolbar, so that its buttons could not be tapped
* `Fix` Issue where the scroll position of the file manager list shifted after going back to a previous directory, entering or leaving split screen, or recreating the page, and collapsed categories expanded again
* `Fix` Issue where, after choosing Shizuku in the file manager, the code editor and other places, denying it in the permission dialog gave no explanation, and choosing it again after denying it and choosing not to be asked again did nothing at all
* `Fix` The page of the file manager only suggesting Shizuku or Root, without the reason of the failure, when reading a restricted directory such as Android/data with Shizuku or Root failed
* `Fix` Cursor and selection handles of input fields opened later (such as those of script interfaces) taking the theme color once it had been applied to those of another input field (Android 10 and above)
* `Fix` Issue where, when the project.json of a packaged app did not include the permissions needed for the foreground service, screen capture or running on boot, the app crashed as soon as "Foreground service" was turned on, failed only after the screen capture permission was granted, or did not run on boot without any hint (these permissions are now always kept when packaging, and the reason is stated directly when they are missing; apps already packaged need to be packaged again with the APK Builder Template plugin 1.3.0 or later) _[`issue #594`](https://github.com/SuperMonster003/AutoJs6/issues/594)_
* `Fix` Issue where packaged apps could not see other apps on Android 11 and later, so app.launch / launchApp returned false for installed apps, and app.launchApp did not launch the app with a launch entry when several apps shared the same name (apps already packaged need to be packaged again with the APK Builder Template plugin 1.3.0 or later) (see Project documentation > [app.launchApp](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=app-launchapp-appname))
* `Fix` Issue where packaged apps whose accessibility service was off asked to choose AutoJs6 instead of the packaged app itself, did not read useFeatures so continuation could not be used, and crashed as soon as the storage access dialog appeared with "Startup requires shared storage access" turned on (apps already packaged need to be packaged again with the APK Builder Template plugin 1.3.0 or later) (see Project documentation > [auto.waitFor](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-waitfor))
* `Improvement` Considerably sped up the first access to Java packages and classes after dex / jar / aar files are loaded at runtime, and the first creation of objects of Java classes generated at runtime, such as JavaAdapter
* `Improvement` Screen capture sessions are now shared within the AutoJs6 process: the screen captures of scripts, child scripts, Node.js and Bun scripts, web pages, MCP Server and others share one permission grant and no longer interrupt each other, and images.getScreenCaptureOptions tells whether the session is shared and how many participants it has (can be turned off in the settings) (entry: Settings > Script running > Screen capture session sharing)
* `Improvement` Only one screen recording is now allowed at a time while several scripts share a screen capture session: another script starting a recording gets an error naming the one that is recording, and during the recording, captureScreen of the other scripts returns the frame being recorded
* `Improvement` Sped up images.captureScreen: on a still screen it returns the latest frame almost at once, several scripts capturing at the same time no longer queue, and when no new frame is available (such as with the screen off) it returns the previous screenshot sooner; the same applies to captures of Node.js and Bun scripts
* `Improvement` images.captureScreen now throws an exception that states the reason instead of showing the permission dialog again and again within the same run after its automatic screen capture request is denied or times out (an explicit call to images.requestScreenCapture requests it again) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `Improvement` Changed the lookup of modules required by relative paths in the main script of a project when the main script is not in the project root: they are looked up in the project root first, then in the directory of the main script if not found there
* `Improvement` app.launch / launchPackage / launchApp now print a warning to the console when launching fails or may be blocked by the system, giving the reason and what to do (such as a missing "Display over other apps" permission), with the return value unchanged (see Project documentation > [Launch failures](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=%e5%90%af%e5%8a%a8%e5%a4%b1%e8%b4%a5%e6%88%96%e7%95%8c%e9%9d%a2%e6%9c%aa%e6%89%93%e5%bc%80-launch-failures))
* `Improvement` client.proxy of the http module now accepts strings such as "host:port", "socks5://host:port" and "direct", the request options gain proxy, which applies to the current request only, and a wrong value reports an error that lists the accepted forms (see Project documentation > [HttpRequestBuilderOptions](https://supermonster003.github.io/AutoJs6-Documentation/#/httpRequestBuilderOptionsType?id=p-proxy))
* `Improvement` The targetBytes and quality options of gallery.convert can now be used for PNG output, producing a lossily compressed PNG (requires 3-Maple Image 3.5.0 or later)
* `Improvement` Improved the reliability of plugin downloads: when raw.githubusercontent.com cannot be reached, the plugin list is fetched from the jsDelivr mirror instead; interrupted downloads are retried automatically and resume where they stopped; and if they still fail, the failure details are shown, with options to copy the download link or to download with a browser or the system download manager
* `Improvement` Plugin Center now downloads the plugins being installed or updated in the background, with the progress shown in the list item, several plugins downloading at once and no interruption when leaving Plugin Center; the size, package name, version and signature of installation packages are checked before installing, and verified packages are kept, so installing again after a cancel or failure needs no new download
* `Improvement` Made Plugin Center list items more compact: each item has two fixed buttons on the right, the main action (the install button or the enable switch) and "More"; the plugin title shows states such as newly installed, enabling failed and disabled by its color; and tapping elsewhere on the item shows the details
* `Improvement` Legacy SDK plugins installed on the device but not included in the plugin index (such as plugins from the Auto.js Pro era) now show "[ Legacy SDK Plugin ]" in place of the description in Plugin Center instead of "[ Unknown Description ]"
* `Improvement` Adjusted the plugin settings page of Plugin Center: "Show launcher icon" cannot be turned on for plugins without a launcher entry, "Hide plugin" became the "Show plugin" switch, the groups are reordered, and "Advanced Protection" of 3-Adapt A11y is shown only on Android 17 and later
* `Improvement` Improved the plugin usage instruction and release history pages: the former can copy the content, the Markdown or selected code blocks separately, and the latter has the plugin name as its subtitle and shows the release history bundled in the plugin when offline
* `Improvement` When the TypeScript Engine plugin refuses to compile (such as with an outdated system WebView), the first line of the console and the toast now show the reason the plugin gives instead of always saying that the TypeScript compiler plugin is unavailable
* `Improvement` Improved the plugin installation wizard: the plugin description toggle is on by default and remembers the choice, other plugins can be ticked under any preset, and "Custom" is shown after manual changes
* `Improvement` The Plugin Center menu and the plugin installation wizard now have an "Upgrading from 6.7 to 6.8" option for opening the upgrade guide in the project documentation (features now provided by plugins and the corresponding plugins, what common errors mean, what to do when plugin installation fails, etc.)
* `Improvement` Downloads of code generation models and editor fonts are now retried automatically when interrupted and resume where they stopped, and the next download URL is used when one fails
* `Improvement` Buttons, check boxes, radio buttons, input fields and links in dialogs that have no color of their own now follow the theme color (always blue before) and are adjusted automatically to the dialog background to stay legible (dialogs that scripts create with the dialogs module are unchanged)
* `Improvement` Added a "Developer" category to the Settings page, showing the previously hidden "Developer options" entry; the developer options are regrouped, "AI service settings" and "Mail settings" are now set in the interfaces of the 3-Stone AI and 3-Stamp Mail plugins themselves, and "GitHub Token" is moved to Plugin center settings > Online plugin source
* `Improvement` Changed the "Feedback" button on the "About" page to "GitHub" (opens the project home page); the long-press description of the "About app and developer" setting drops the "Join group" button, and it and the long-press description of the "Documentation source" setting note that AutoJs6 is no longer maintained
* `Improvement` Completed the "Licenses" list on the "About" page with the open source libraries AutoJs6 actually uses and their licenses (21 items before, 43 added)
* `Improvement` Restricted accessibility settings can now be cleared automatically through Shizuku or Root, the accessibility service manager highlights them only when the restriction is confirmed, and manual steps are given when they cannot be cleared
* `Improvement` auto(mode) (such as auto("fast")) now makes sure the accessibility service is enabled like auto(): when the service is off and cannot be enabled automatically, it opens the accessibility settings and stops the script (see Project documentation > [auto](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-mode))
* `Improvement` Logs on the log page can now still be viewed after the app restarts or is ended by the system, the page keeps its scroll position and text size after being recreated, and a long press on a log entry starts multi-select for copying or sharing
* `Improvement` The log warning that the runtime "was not reclaimed" now gives the location of the memory diagnostics page, which opens with a tap
* `Improvement` Client mode and server mode now recognize the AutoJs6 JetBrains plugin (for IntelliJ IDEA, WebStorm and others): the prompts and managers show the IDE name and version, and the start and end of scripts are reported to the IDE, so that the IDE's stop button can stop the script
* `Improvement` App packaging now shows an explanation dialog, from which the access can be granted directly, when the project or output location is on shared storage and AutoJs6 does not have "All files access"
* `Improvement` The packaging failure dialog now explains why when only "V1" is chosen as the signature scheme on the "Build APK" page (apps signed with V1 only cannot be installed on Android 11 and later), and suggests choosing a scheme that includes V2
* `Improvement` Packaged apps no longer declare the pages and entries of AutoJs6 itself (home page, settings, editor, Plugin Center, home screen widgets, Tasker plugin and so on), app.startActivity and similar methods can only open the packaged app's own settings page and log page, and layout analysis no longer offers "Generate code"
* `Improvement` Packaged apps no longer include the DEX compiler, and jar and aar files in the project are converted to DEX in advance when packaging; jars obtained only at runtime need the "Runtime DEX compilation" option checked on the "Build APK" page
* `Improvement` Packaged apps no longer contain the interface, companion pack, file manager, Plugin Center, packaging and compilation code used only by AutoJs6 or the related libraries, nor the client code of the Python, Lua, QuickJS, AutoJs4, Java and Kotlin Runtime plugins, which, together with dropping the built-in DEX compiler, makes them about 17 MB smaller in total; when scripts use these features or libraries, the error says that they are only available in AutoJs6 (see Project documentation > [AutoJs6 pages and classes missing from packaged apps](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb)) (see Project documentation > [Libraries not included in packaged apps](https://supermonster003.github.io/AutoJs6-Documentation/#/scriptingJava?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%8d%e5%8c%85%e5%90%ab%e7%9a%84%e5%ba%93))
* `Improvement` In packaged apps, camera, gallery, terminal, yolo, installer and plugins.tools, as well as the parts of alarms, video, audio, files.batchRename and ai.agent that need plugins, are now unavailable: status queries report them as unavailable, and other calls throw an error with the code PACKAGED_APP_UNAVAILABLE (alarms.system, video.record and audio.record work as usual) (see Project documentation > [AutoJs6 pages and classes missing from packaged apps](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb))
* `Improvement` Removed the "Stable mode" checkbox, which had no effect, from the project config page, and the project.json of the 3 projects under "Layout" in the sample code now uses canonical keys (by [X-SCI-TECH](https://github.com/X-SCI-TECH)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_ _[`pr #599`](https://github.com/SuperMonster003/AutoJs6/pull/599)_
* `Improvement` Added more directly editable items to the project config page (project type, launch config, splash slug text and "APK build options", collapsed by default) and "Edit project.json" to its menu, and the page reads the file again on returning from the editor
* `Improvement` The project config page and the build page now keep the keys they do not cover and their original positions when saving project.json, and arm64 in abis is recognized as arm64-v8a
* `Improvement` The default script working directory is now created automatically once storage access is granted, instead of showing "Directory does not exist"; without the access, the file manager explains the required permission and offers a "Grant permission" button
* `Improvement` Changed the "Directory access" dialog of the file manager to a list of options with icons, each with a description of its purpose and its status, and unavailable options are grayed out with the reason
* `Improvement` Rearranged the path menu of the file manager: the buttons are in two rows with shorter labels, Android/data and the like moved into "More", which is collapsed by default, the menu stays open while a dialog or settings page opened from it is shown, and on wide screens it shows at the end of the path bar
* `Improvement` Long-pressing any segment of the path bar at the top of the file manager copies the full path from the root to that segment
* `Improvement` Renamed "Edit backups" of the file manager to "Privileged edit backups" with an explanation of its purpose (copies saved automatically before editing with Shizuku / Root), and the item is grayed out with the reason when no authorization has been granted
* `Improvement` Adjusted the row buttons of the file manager: tapping a package, an image or an audio / video file shows its information, viewing and playing use the row buttons, image rows gain "Edit", project folder rows gain "Run" and "Edit", and file rows no longer show plugin icons
* `Improvement` Improved the messages shown when a plugin action or an archive operation fails in the file manager: they now use the interface language and explain the cause and what to do, instead of an internal error message in English; when a folder in an archive cannot be read, the archive can be reopened directly
* `Improvement` Some dependency or local library version adjustments _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v681)_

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