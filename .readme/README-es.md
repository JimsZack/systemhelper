<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>SystemHelper</h1>
  <p>
    Aplicación Android de asistencia del sistema y automatización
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

### Idiomas

******

El archivo actual `README.md` admite los siguientes idiomas:

 - [简体中文 [zh-Hans]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hans.md)
 - [繁體中文 (香港) [zh-Hant-HK]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-HK.md)
 - [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-TW.md)
 - [English [en]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-en.md)
 - [Français [fr]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-fr.md)
 - Español [es] # actualmente
 - [日本語 [ja]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ja.md)
 - [한국어 [ko]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ko.md)
 - [Русский [ru]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ru.md)
 - [العربية [ar]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ar.md)

******

### Introducción

******

SystemHelper es una aplicación Android independiente de asistencia del sistema y automatización.

Este repositorio es un proyecto derivado independiente de AutoJs6, no un proyecto ni una versión oficial de AutoJs6. Se conservan las licencias, los avisos de copyright y la procedencia aplicables, mientras que la identidad de la aplicación, los límites entre módulos y las implementaciones de plugins revisadas localmente se separan de forma gradual.

* [Historial y procedencia del proyecto original](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [Especificaciones de protocolo archivadas](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

******

### Funciones

******

* Puede utilizarse como IDE de JavaScript (autocompletado/renombrado de variables/formateo de código)
* Soporte para operaciones automatizadas basadas en el [servicio de accesibilidad](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService)
* Soporte para acciones rápidas con botón flotante (grabación y ejecución de scripts/visualización del nombre del paquete y actividad/análisis de diseño)
* Soporte para la API de selectores proporcionando recorridos y acciones de control sobre los elementos (similar a [UiAutomator](https://developer.android.com/training/testing/ui-automator))
* Soporte para análisis de interfaz de diseño (similar al LayoutInspector de Android Studio)
* Soporte para grabación y reproducción de grabaciones
* Soporte para captura de pantalla/guardar capturas/búsqueda de color en imágenes/matching de imágenes
* Soporte para escribir interfaces usando [E4X](https://zh.wikipedia.org/wiki/E4X) (ECMAScript para XML)
* Soporte para empaquetar archivos o proyectos de scripts en archivos APK
* Soporte para funcionalidades extendidas utilizando permisos Root (clic y deslizamiento de pantalla/grabar/Shell)
* Soporte para su uso como un complemento de Tasker
* Permite usar VSCode para desarrollo de escritorio (requiere la extensión original [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension), mantenida por separado)

El Centro de complementos lee la alineación del índice oficial y del manifest instalado, y avisa antes de instalar o activar versiones incompatibles en dispositivos de 16 KB. [Guía de Android sobre páginas de 16 KB](https://developer.android.com/guide/practices/page-sizes)

Las entradas del Centro de complementos son metadatos de catálogo que apuntan a paquetes distribuidos por separado, no a implementaciones integradas. Una entrada del índice o el hash de un APK no verifica el código fuente; consulta el [inventario de fuentes y las notas de revisión](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md#plugin-center-sources).

******

### Entorno

******

- Sistema operativo Android
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://zh.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] o superior

La [página de versiones de SystemHelper](https://github.com/JimsZack/systemhelper/releases) ofrece actualmente tres APK: arm64-v8a, armeabi-v7a y universal, según la arquitectura de CPU de las bibliotecas nativas incluidas:

- `arm64-v8a`: dispositivos ARM de 64 bits, es decir, casi todos los teléfonos y tabletas recientes
- `armeabi-v7a`: dispositivos ARM de 32 bits, sobre todo teléfonos antiguos, o sistemas que solo ejecutan aplicaciones de 32 bits
- `universal`: contiene todas las ABI anteriores y se instala en cualquier dispositivo, y solo es un poco más grande que un APK de una sola ABI (unos 1,2 MB más en la 6.8.0)

Si no está seguro, descargue el APK cuyo nombre contiene `universal`; todos los APK tienen la misma firma y el mismo código de versión, por lo que después se pueden instalar uno sobre otro.

******

### Manual

******

La documentación de la aplicación se encuentra en el repositorio, en app/src/main/assets-app/doc/, y se actualiza con cada versión; el origen histórico de la documentación de AutoJs6 está en docs/upstream/.

* [Documentación de la aplicación](https://github.com/JimsZack/systemhelper/tree/master/app/src/main/assets-app/doc)
* [Solución de problemas](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md)
* [Compilación y construcción del proyecto](#project-compilation-and-build)

******

### Historial de Versiones

******

# v6.9.2

###### 2026/12/10 - SystemHelper 6.9.2

* `Nuevo` Se reemplazó el icono Android heredado por un icono original de SystemHelper con un escudo y un signo más.
* `Mejora` Los README traducidos ahora distinguen los manuales originales y la extensión VSCode mantenida por separado, explican que el Centro de complementos enlaza paquetes externos y ofrecen pasos de compilación de SystemHelper.
* `Mejora` Las instantáneas de protocolos versionadas ahora se archivan en docs/upstream-protocol/ conservando sus avisos de origen y licencia.
* `Mejora` Ajustes en algunas dependencias o versiones de bibliotecas locales _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v692)_

# v6.9.1

###### 2026/12/10 - SystemHelper 6.9.1

* `Nuevo` Los ajustes del Plugin Center añaden una opción para activar la fuente integrada de File Inspector. Está desactivada de forma predeterminada; al activarla se usa la implementación incluida en SystemHelper y, al desactivarla, se conserva la alternativa del plugin independiente.
* `Mejora` File Inspector solo accede en modo de solo lectura al content URI elegido por el usuario y usa lectura por flujo acotada. El código fuente se integra bajo la licencia MPL-2.0, y la procedencia y los avisos originales se conservan en NOTICE.
* `Mejora` Ajustes en algunas dependencias o versiones de bibliotecas locales _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v691)_

# v6.9.0

###### 2026/12/10 - SystemHelper 6.9.0

* `Sugerencia` SystemHelper 6.9.0 continúa desde el código fuente de AutoJs6 6.8.1 con su propia identidad de aplicación.
* `Nuevo` La configuración de Plugin Center añade una opción para usar la fuente integrada de APK Builder Template. Está desactivada de forma predeterminada; al activarla, el host usa la implementación incluida en SystemHelper, y al desactivarla, la ruta del plugin independiente no cambia.
* `Corrección` Los APK de publicación del host ahora incluyen la plantilla integrada y el almacén de claves de firma predeterminado, y CI verifica ambos recursos.
* `Mejora` La implementación de APK Builder se comparte entre el host y el proyecto del plugin independiente; el inventario registra el origen de los índices y el estado de revisión de cada entrada.
* `Mejora` Ajustes en algunas dependencias o versiones de bibliotecas locales _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v690)_

##### Para obtener más información sobre el historial de versiones, consulte

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-es.md)

******

### <a id="project-compilation-and-build"></a>Compilación y construcción del proyecto

******

Abre este repositorio en Android Studio e instala las versiones del SDK/NDK de Android indicadas en version.properties. GitHub Actions usa JDK 21.

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

La firma local de Release es opcional y se configura en el archivo raíz sign.properties, ignorado por Git. Sin ese archivo, las compilaciones Release locales no están firmadas. No publiques claves ni contraseñas.

La CI de Android ejecuta pruebas de la aplicación y los módulos, comprobaciones de empaquetado y pruebas URI/Intent en un emulador API 35. Confirma que [GitHub Actions](https://github.com/JimsZack/systemhelper/actions) pase antes de publicar.

******

### Contribución

******

La lista de colaboradores corresponde únicamente a este repositorio. Consulta [GitHub Contributors](https://github.com/JimsZack/systemhelper/graphs/contributors) o las [Pull Requests](https://github.com/JimsZack/systemhelper/pulls).