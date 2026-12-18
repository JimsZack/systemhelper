<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>SystemHelper</h1>
  <p>
    Application Android d'assistance système et d'automatisation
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

### Langues

******

Le fichier `README.md` prend actuellement en charge les langues suivantes:

 - [简体中文 [zh-Hans]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hans.md)
 - [繁體中文 (香港) [zh-Hant-HK]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-HK.md)
 - [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-TW.md)
 - [English [en]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-en.md)
 - Français [fr] # actuel
 - [Español [es]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-es.md)
 - [日本語 [ja]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ja.md)
 - [한국어 [ko]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ko.md)
 - [Русский [ru]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ru.md)
 - [العربية [ar]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ar.md)

******

### Introduction

******

SystemHelper est une application Android d'assistance système et d'automatisation, maintenue de manière indépendante.

Ce dépôt est un projet dérivé indépendant d'AutoJs6, et non un projet ou une version officielle d'AutoJs6. Les licences, mentions de copyright et informations de provenance applicables sont conservées ; l'identité de l'application, les limites des modules et les implémentations de plugins vérifiées localement sont séparées progressivement.

* [Historique et provenance du projet amont](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [Spécifications de protocole archivées](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

******

### Fonctions

******

* Peut être utilisé comme un IDE JavaScript (complétion de code / renommage de variables / formattage de code)
* Soutien aux opérations d'automatisation basées sur [le service d'accessibilité](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService)
* Prise en charge des actions rapides du bouton flottant (enregistrement et exécution de scripts / visualisation du nom du package et de l'activité / analyse de la disposition)
* Prise en charge de l'API sélecteur et traversée/obtention des informations/manipulation des contrôles (similaire à [UiAutomator](https://developer.android.com/training/testing/ui-automator))
* Prise en charge de l'analyse de l'interface de disposition (similaire à l'outil LayoutInspector d'Android Studio)
* Prise en charge des fonctions d'enregistrement et de lecture de l'enregistrement
* Prise en charge des captures d'écran / enregistrement des captures d'écran / détection des couleurs d'image / correspondance d'images
* Prise en charge de [E4X](https://zh.wikipedia.org/wiki/E4X) (ECMAScript pour XML) pour écrire des interfaces
* Prise en charge de l'emballage des fichiers ou projets de scripts en fichier APK
* Prise en charge des fonctions étendues utilisant les privilèges root (clic d'écran / glissement / enregistrement / Shell)
* Prise en charge en tant que plugin Tasker
* Prise en charge de VSCode pour le développement sur ordinateur (nécessite l'extension amont [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension), maintenue séparément)

Le Centre de plugins lit l'alignement dans l'index officiel et le manifest installé, et avertit avant d'installer ou d'activer des versions incompatibles sur les appareils de 16 KB. [Guide Android sur les pages de 16 KB](https://developer.android.com/guide/practices/page-sizes)

Les entrées du Centre de plugins sont des métadonnées de catalogue pointant vers des paquets distribués séparément, et non des implémentations intégrées. Une entrée d'index ou un hachage APK ne vérifie pas le code source ; voir l'[inventaire des sources et les notes de vérification](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md#plugin-center-sources).

******

### Environnement

******

- Système d'exploitation Android
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://zh.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] et au-dessus

La [page des versions de SystemHelper](https://github.com/JimsZack/systemhelper/releases) propose actuellement trois APK : arm64-v8a, armeabi-v7a et universal, selon l'architecture CPU des bibliothèques natives incluses:

- `arm64-v8a`: appareils ARM 64 bits, c'est-à-dire presque tous les téléphones et tablettes récents
- `armeabi-v7a`: appareils ARM 32 bits, surtout d'anciens téléphones, ou systèmes qui n'exécutent que des applications 32 bits
- `universal`: contient toutes les ABI ci-dessus et s'installe sur n'importe quel appareil, pour une taille à peine supérieure à celle d'un APK à ABI unique (environ 1,2 Mo de plus pour la 6.8.0)

En cas de doute, téléchargez l'APK dont le nom contient `universal`; tous les APK partagent la même signature et le même code de version, ils peuvent donc ensuite être installés les uns par-dessus les autres.

******

### Manuel

******

La documentation de l'application se trouve dans le dépôt sous app/src/main/assets-app/doc/ et est mise à jour à chaque version ; l'origine historique de la documentation AutoJs6 figure dans docs/upstream/.

* [Documentation de l'application](https://github.com/JimsZack/systemhelper/tree/master/app/src/main/assets-app/doc)
* [Dépannage](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md)
* [Compilation et construction du projet](#project-compilation-and-build)

******

### Historique des Versions

******

# v6.9.2

###### 2026/12/10 - SystemHelper 6.9.2

* `Fonctionnalité` Remplacement de l'icône Android héritée par une icône SystemHelper originale en forme de bouclier avec un signe plus.
* `Amélioration` Les README traduits distinguent désormais les manuels amont et l'extension VSCode maintenue séparément, expliquent que le Centre de plugins référence des paquets externes et fournissent les étapes de compilation de SystemHelper.
* `Amélioration` Les instantanés de protocoles versionnés sont maintenant archivés dans docs/upstream-protocol/ avec leurs notices de provenance et de licence.
* `Amélioration` Certaines dépendances ou versions de bibliothèques locales ont été ajustées _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v692)_

# v6.9.1

###### 2026/12/10 - SystemHelper 6.9.1

* `Fonctionnalité` Les paramètres du Plugin Center ajoutent une option pour activer la source intégrée de File Inspector. Elle est désactivée par défaut; son activation utilise l'implémentation incluse dans SystemHelper, tandis que sa désactivation conserve le recours au plugin autonome.
* `Amélioration` File Inspector accède uniquement en lecture au content URI choisi par l'utilisateur et utilise une lecture en flux bornée. Le code source est intégré sous licence MPL-2.0, avec la provenance amont et les mentions conservées dans NOTICE.
* `Amélioration` Certaines dépendances ou versions de bibliothèques locales ont été ajustées _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v691)_

# v6.9.0

###### 2026/12/10 - SystemHelper 6.9.0

* `Astuce` SystemHelper 6.9.0 poursuit le code source AutoJs6 6.8.1 avec sa propre identité d application.
* `Fonctionnalité` Les paramètres du Plugin Center ajoutent une option pour utiliser la source intégrée d APK Builder Template. Elle est désactivée par défaut; activée, l hôte utilise l implémentation incluse dans SystemHelper, et désactivée, le plugin autonome reste inchangé.
* `Correction` Les APK de production de l hôte incluent maintenant le modèle intégré et le magasin de clés de signature par défaut, et CI vérifie les deux ressources.
* `Amélioration` L implémentation APK Builder est partagée entre l hôte et le projet de plugin autonome; l inventaire consigne les origines des index et l état de révision de chaque entrée.
* `Amélioration` Certaines dépendances ou versions de bibliothèques locales ont été ajustées _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v690)_

##### Pour plus d'historique des versions, consultez

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-fr.md)

******

### <a id="project-compilation-and-build"></a>Compilation et construction du projet

******

Ouvrez ce dépôt dans Android Studio et installez les versions du SDK/NDK Android indiquées dans version.properties. GitHub Actions utilise JDK 21.

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

La signature locale de Release est facultative et se configure dans le fichier racine sign.properties, ignoré par Git. Sans ce fichier, les builds Release locaux ne sont pas signés. Ne publiez jamais de clés ni de mots de passe.

La CI Android exécute les tests de l'application et des modules, des vérifications de packaging et les tests URI/Intent sur émulateur API 35. Vérifiez que [GitHub Actions](https://github.com/JimsZack/systemhelper/actions) réussit avant toute publication.

******

### Contribution

******

La liste des contributeurs concerne uniquement ce dépôt. Consultez [GitHub Contributors](https://github.com/JimsZack/systemhelper/graphs/contributors) ou les [Pull Requests](https://github.com/JimsZack/systemhelper/pulls).