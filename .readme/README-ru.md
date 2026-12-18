<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>SystemHelper</h1>
  <p>
    Android-приложение для системных задач и автоматизации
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

### Языки

******

Текущий файл README.md поддерживает следующие языки:

 - [简体中文 [zh-Hans]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hans.md)
 - [繁體中文 (香港) [zh-Hant-HK]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-HK.md)
 - [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-TW.md)
 - [English [en]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-en.md)
 - [Français [fr]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-fr.md)
 - [Español [es]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-es.md)
 - [日本語 [ja]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ja.md)
 - [한국어 [ko]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ko.md)
 - Русский [ru] # текущий
 - [العربية [ar]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ar.md)

******

### Введение

******

SystemHelper — независимо сопровождаемое Android-приложение для системных задач и автоматизации.

Этот репозиторий — независимый downstream-проект, созданный на основе AutoJs6, а не официальный проект или выпуск AutoJs6. Применимые лицензии, уведомления об авторских правах и сведения об источниках сохранены; идентичность приложения, границы модулей и локально проверенные реализации плагинов разделяются постепенно.

* [История исходного проекта и сведения об источниках](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [Архивные спецификации протоколов](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

******

### Функции

******

* Можно использовать в качестве JavaScript IDE (автодополнение кода / переименование переменных / форматирование кода)
* Поддержка автоматизации на основе [службы доступности](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService)
* Поддержка быстрых действий через плавающую кнопку (запись скриптов и их выполнение / просмотр имени пакета и активности / анализ макета)
* Поддержка API селекторов, предоставляющая возможности обхода виджетов / получения информации / управления виджетами (аналогично [UiAutomator](https://developer.android.com/training/testing/ui-automator))
* Поддержка анализа интерфейса макета (аналогично LayoutInspector из Android Studio)
* Поддержка функции записи и воспроизведения записанного
* Поддержка создания скриншотов / сохранения скриншотов / поиска по изображениям / сопоставления изображений
* Поддержка написания интерфейсов с использованием [E4X](https://zh.wikipedia.org/wiki/E4X) (ECMAScript для XML)
* Поддержка упаковки файлов скриптов или проекта в APK файл
* Поддержка расширенных функций с использованием привилегий Root (нажатия на экран / пролистывания / записи / Shell)
* Поддержка работы в качестве плагина для Tasker
* Поддерживается подключение VSCode для настольной разработки (требуется отдельно поддерживаемое расширение upstream [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension))

Центр плагинов читает выравнивание страниц из официального индекса и установленного manifest и предупреждает перед установкой или включением несовместимых версий на устройствах с 16 KB. [Руководство Android по страницам 16 KB](https://developer.android.com/guide/practices/page-sizes)

Записи Центра плагинов — это метаданные каталога для отдельно распространяемых пакетов, а не встроенные реализации. Запись в индексе или хеш APK не подтверждают проверку исходного кода; см. [инвентарь источников и заметки аудита](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md#plugin-center-sources).

******

### Окружение

******

- Операционная система Android
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://zh.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] и выше

На [странице релизов SystemHelper](https://github.com/JimsZack/systemhelper/releases) сейчас доступны три APK: arm64-v8a, armeabi-v7a и universal, для разных архитектур CPU встроенных нативных библиотек:

- `arm64-v8a`: 64-битные устройства ARM, то есть почти все современные телефоны и планшеты
- `armeabi-v7a`: 32-битные устройства ARM, в основном старые телефоны, или системы, которые запускают только 32-битные приложения
- `universal`: содержит все перечисленные ABI и устанавливается на любое устройство, при этом лишь немного больше APK с одной ABI (в 6.8.0 примерно на 1,2 МБ)

Если не уверены, скачайте APK, в имени которого есть `universal`; у всех APK одинаковые подпись и код версии, поэтому позже их можно устанавливать поверх друг друга.

******

### Руководство

******

Документация приложения находится в репозитории в каталоге app/src/main/assets-app/doc/ и обновляется с каждым выпуском; об исторических истоках документации AutoJs6 см. docs/upstream/.

* [Документация приложения](https://github.com/JimsZack/systemhelper/tree/master/app/src/main/assets-app/doc)
* [Устранение неполадок](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md)
* [Компиляция и сборка проекта](#project-compilation-and-build)

******

### История Релизов

******

# v6.9.2

###### 2026/12/10 - SystemHelper 6.9.2

* `Новое` Унаследованный значок Android-робота заменен оригинальным значком SystemHelper со щитом и знаком плюса.
* `Улучшение` Переведенные README теперь отделяют upstream-руководства и отдельно поддерживаемое расширение VSCode, объясняют, что записи Центра плагинов ведут к внешним пакетам, и содержат инструкции по сборке SystemHelper.
* `Улучшение` Версионированные снимки протоколов перенесены в docs/upstream-protocol/ с сохранением сведений об источнике и лицензии.
* `Улучшение` Изменения версий некоторых зависимостей или локальных библиотек _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v692)_

# v6.9.1

###### 2026/12/10 - SystemHelper 6.9.1

* `Новое` В настройках Plugin Center появился переключатель встроенного источника File Inspector. По умолчанию он выключен; при включении используется реализация в SystemHelper, а при выключении сохраняется переход к отдельному плагину.
* `Улучшение` File Inspector только читает выбранный пользователем content URI и использует потоковую обработку с ограниченным объемом. Исходный код интегрирован по лицензии MPL-2.0, сведения об источнике и уведомления сохранены в NOTICE.
* `Улучшение` Изменения версий некоторых зависимостей или локальных библиотек _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v691)_

# v6.9.0

###### 2026/12/10 - SystemHelper 6.9.0

* `Подсказка` SystemHelper 6.9.0 продолжает исходный код AutoJs6 6.8.1 под собственной идентичностью приложения.
* `Новое` В настройках Plugin Center добавлен переключатель встроенного источника APK Builder Template. По умолчанию он выключен; при включении используется реализация в составе SystemHelper, а при выключении сохраняется отдельный плагин.
* `Исправление` В APK хоста для выпуска теперь входят встроенный шаблон и хранилище ключей подписи по умолчанию; CI проверяет наличие обоих ресурсов.
* `Улучшение` Реализация APK Builder общая для хоста и отдельного проекта плагина; реестр источников фиксирует происхождение индексов и статус проверки каждой записи.
* `Улучшение` Изменения версий некоторых зависимостей или локальных библиотек _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v690)_

##### Для просмотра полной истории релизов обратитесь к

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-ru.md)

******

### <a id="project-compilation-and-build"></a>Компиляция и сборка проекта

******

Откройте этот репозиторий в Android Studio и установите версии Android SDK/NDK, указанные в version.properties. GitHub Actions использует JDK 21.

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

Локальная подпись Release необязательна и задается в корневом файле sign.properties, исключенном из Git. Без этого файла локальные Release-сборки не подписываются. Не добавляйте ключи и пароли в репозиторий.

Android CI запускает тесты приложения и модулей, проверки упаковки и URI/Intent-тесты на эмуляторе API 35. Перед публикацией убедитесь, что [GitHub Actions](https://github.com/JimsZack/systemhelper/actions) завершился успешно.

******

### Вклад участников

******

Список участников относится только к этому репозиторию. См. [GitHub Contributors](https://github.com/JimsZack/systemhelper/graphs/contributors) и [Pull Requests](https://github.com/JimsZack/systemhelper/pulls).