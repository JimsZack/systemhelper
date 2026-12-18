<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>SystemHelper</h1>
  <p>
    Android 시스템 지원 및 자동화 애플리케이션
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

### 언어 (Languages)

******

현재 README.md 파일에서 지원하는 언어:

 - [简体中文 [zh-Hans]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hans.md)
 - [繁體中文 (香港) [zh-Hant-HK]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-HK.md)
 - [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-TW.md)
 - [English [en]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-en.md)
 - [Français [fr]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-fr.md)
 - [Español [es]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-es.md)
 - [日本語 [ja]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ja.md)
 - 한국어 [ko] # 현재
 - [Русский [ru]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ru.md)
 - [العربية [ar]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ar.md)

******

### 소개

******

SystemHelper는 독립적으로 유지 관리되는 Android 시스템 지원 및 자동화 애플리케이션입니다.

이 저장소는 AutoJs6에서 파생된 독립적인 다운스트림 프로젝트이며 AutoJs6의 공식 프로젝트나 릴리스가 아닙니다. 적용되는 업스트림 라이선스, 저작권 고지 및 출처 표기를 보존하면서 애플리케이션 정체성, 모듈 경계, 로컬 검증 플러그인 구현을 단계적으로 분리합니다.

* [업스트림 프로젝트 기록 및 출처](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [보관된 프로토콜 사양](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

******

### 기능

******

* JavaScript IDE로 사용 가능 (코드 자동 완성/변수 이름 변경/코드 포맷팅)
* [접근성 서비스](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService)를 기반으로 한 자동화 작업 지원
* 플로팅 버튼 단축 작업 지원 (스크립트 녹화 및 실행/패키지명 및 활동 보기/레이아웃 분석)
* 선택기 API 지원 및 컨트롤 탐색/정보 가져오기/컨트롤 작업 지원 ( [UiAutomator](https://developer.android.com/training/testing/ui-automator)와 유사)
* 레이아웃 화면 분석 지원 (안드로이드 스튜디오의 LayoutInspector와 유사)
* 녹화 기능 및 녹화 재생 지원
* 스크린샷 찍기/스크린샷 저장/이미지 색상 찾기/이미지 매칭 지원
* [E4X](https://zh.wikipedia.org/wiki/E4X) (ECMAScript for XML) 인터페이스 작성 지원
* 스크립트 파일 또는 프로젝트를 APK 파일로 패키징 지원
* Root 권한을 이용한 기능 확장 지원 (화면 클릭/스크롤/녹화/Shell)
* Tasker 플러그인으로 사용 가능
* VSCode 데스크톱 개발 연동 지원 (별도로 유지 관리되는 업스트림 [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension) 필요)

플러그인 센터는 공식 인덱스와 설치된 manifest의 페이지 정렬 정보를 읽고, 16 KB 기기에서 호환되지 않는 버전을 설치하거나 활성화하기 전에 경고합니다. [Android 16 KB 페이지 크기 안내](https://developer.android.com/guide/practices/page-sizes)

플러그인 센터 항목은 별도 배포 패키지를 가리키는 카탈로그 메타데이터이며 내장 구현이 아닙니다. 인덱스 항목이나 APK 해시만으로 소스 코드가 검증되는 것은 아닙니다. [소스 목록 및 검토 기록](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md#plugin-center-sources)을 참조하세요.

******

### 환경

******

- Android 운영 체제
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://zh.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] 이상

SystemHelper [릴리스 페이지](https://github.com/JimsZack/systemhelper/releases)는 현재 arm64-v8a, armeabi-v7a, universal의 세 가지 APK를 제공하며, 포함된 네이티브 라이브러리의 CPU 아키텍처가 다릅니다:

- `arm64-v8a`: 64비트 ARM 기기, 즉 최근의 거의 모든 휴대폰과 태블릿
- `armeabi-v7a`: 32비트 ARM 기기, 주로 오래된 휴대폰 또는 32비트 앱만 실행하는 시스템
- `universal`: 위의 모든 ABI를 포함하여 어떤 기기에도 설치할 수 있으며, 크기는 단일 ABI 버전보다 약간 클 뿐입니다 (6.8.0 기준 약 1.2 MB 더 큼)

잘 모르겠다면 파일 이름에 `universal`이 포함된 APK를 다운로드하십시오. 모든 APK는 서명과 버전 코드가 같으므로 나중에 서로 덮어 설치할 수 있습니다.

******

### 매뉴얼

******

앱 문서는 저장소의 app/src/main/assets-app/doc/ 디렉터리에 있으며 버전과 함께 업데이트됩니다. 업스트림 AutoJs6 문서의 연원은 docs/upstream/을 참고하세요.

* [문서](https://github.com/JimsZack/systemhelper/tree/master/app/src/main/assets-app/doc)
* [문제 해결](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md)
* [프로젝트 컴파일 및 빌드](#project-compilation-and-build)

******

### 배포 기록

******

# v6.9.2

###### 2026/12/10 - SystemHelper 6.9.2

* `추가` 기존 Android 로봇 런처 아이콘을 SystemHelper 고유의 방패와 더하기 기호 아이콘으로 교체했습니다.
* `개선` 번역된 README에서 업스트림 매뉴얼과 별도 관리되는 VSCode 확장 프로그램을 구분하고 Plugin Center 목록이 외부 패키지를 가리킴을 설명하며 SystemHelper 빌드 단계를 제공합니다.
* `개선` 버전별 프로토콜 스냅샷을 docs/upstream-protocol/에 보관하고 출처 및 라이선스 고지를 유지합니다.
* `개선` 일부 의존성 또는 로컬 라이브러리 버전 조정 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v692)_

# v6.9.1

###### 2026/12/10 - SystemHelper 6.9.1

* `추가` Plugin Center 설정에 File Inspector 내장 소스 사용 선택 항목을 추가합니다. 기본값은 꺼짐이며, 켜면 SystemHelper에 포함된 구현을 사용하고 끄면 독립형 플러그인 대체 경로를 유지합니다.
* `개선` File Inspector는 사용자가 선택한 content URI에 읽기 전용으로만 접근하고 제한된 스트리밍으로 읽습니다. 소스는 MPL-2.0에 따라 통합하고 상위 출처와 고지를 NOTICE에 보존합니다.
* `개선` 일부 의존성 또는 로컬 라이브러리 버전 조정 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v691)_

# v6.9.0

###### 2026/12/10 - SystemHelper 6.9.0

* `힌트` SystemHelper 6.9.0은 자체 앱 식별자로 AutoJs6 6.8.1 소스에서 이어집니다.
* `추가` Plugin Center 설정에 APK Builder Template의 내장 소스 사용 옵션을 추가했습니다. 기본값은 꺼짐입니다; 켜면 SystemHelper에 포함된 구현을 사용하고, 끄면 기존 독립 플러그인 경로를 유지합니다.
* `수정` 호스트 릴리스 APK에 내장 템플릿과 기본 서명 키 저장소를 함께 포함하며, CI에서 두 자산을 확인합니다.
* `개선` APK Builder 구현을 호스트와 독립 플러그인 프로젝트가 공유합니다; 소스 인벤토리에 인덱스 출처와 항목별 검토 상태를 기록합니다.
* `개선` 일부 의존성 또는 로컬 라이브러리 버전 조정 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v690)_

##### 더 많은 릴리스 기록을 보려면 다음을 참조하세요

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-ko.md)

******

### <a id="project-compilation-and-build"></a>프로젝트 컴파일 및 빌드

******

이 저장소를 Android Studio에서 열고 version.properties에 지정된 Android SDK/NDK를 설치하세요. GitHub Actions는 JDK 21을 사용합니다.

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

로컬 Release 서명은 선택 사항이며 Git에서 제외된 저장소 루트의 sign.properties로 설정합니다. 이 파일이 없으면 로컬 Release 빌드는 서명되지 않습니다. 서명 키나 비밀번호를 커밋하지 마세요.

Android CI는 앱 및 모듈 테스트, 패키징 검사, API 35 에뮬레이터 URI/Intent 테스트를 실행합니다. 게시 전에 [GitHub Actions](https://github.com/JimsZack/systemhelper/actions)가 통과했는지 확인하세요.

******

### 기여 참여

******

기여자 목록은 이 저장소만 포함합니다. [GitHub Contributors](https://github.com/JimsZack/systemhelper/graphs/contributors) 또는 [Pull Requests](https://github.com/JimsZack/systemhelper/pulls)를 확인하세요.