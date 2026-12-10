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

현재 매뉴얼은 호환성 참고용으로 업스트림 AutoJs6 문서를 계속 연결합니다. SystemHelper 전용 앱 문서는 단계적으로 마련할 예정입니다.

* [문서](https://supermonster003.github.io/AutoJs6-Documentation)
* [문제 해결](https://supermonster003.github.io/AutoJs6-Documentation/#/qa)
* [프로젝트 컴파일 및 빌드](#project-compilation-and-build)

******

### 배포 기록

******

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

# v6.8.1

###### 2026/12/05 - 최종 버전, 프로젝트 유지 관리 종료

* `힌트` AutoJs6는 2026년 12월 2일 유지 관리의 영구 종료를 발표했으며, 6.8.1이 마지막 버전임; 소스 코드, 문서 및 지난 논의는 GitHub에 남아 있고, 각 저장소는 2026년 12월에 읽기 전용으로 아카이브됨
* `힌트` 도메인 autojs6.com은 2027년 3월 23일 만료 후 더 이상 이 프로젝트에 속하지 않으며, 이전 버전의 온라인 문서와 단축 링크는 그때부터 작동하지 않으므로 GitHub의 주소를 사용해야 함; 문서의 새 주소는 https://supermonster003.github.io/AutoJs6-Documentation/
* `힌트` Pinyin4j 플러그인 1.4.0 과 Java Libraries 플러그인 1.0.0 은 AutoJs6 6.8.1 이 필요하며, 업그레이드 후 스크립트에서 그 안의 Java 클래스 (예: net.sourceforge.pinyin4j.PinyinHelper, org.apache.commons.lang3.StringUtils) 를 6.8.0 이전과 같은 방식으로 다시 직접 사용할 수 있고, 패키징된 앱에도 이러한 클래스를 포함할 수 있음
* `힌트` 패키징된 앱에 AutoJs6 에서만 사용하는 기능이 더 이상 포함되지 않으며, camera, gallery, terminal 등 플러그인이 필요한 모듈은 패키징된 앱에서 사용할 수 없고 호출하면 PACKAGED_APP_UNAVAILABLE 오류가 발생함
* `추가` "플러그인 필요" 대화상자, 플러그인이 없어 스크립트가 실패했을 때 없는 플러그인을 나열하며, "설치" 를 누르면 플러그인 설치 마법사가 열리고 해당 플러그인이 선택됨 (백그라운드에서 실행할 때는 대신 알림을 보내고 로그에 설치 링크를 표시)
* `추가` 플러그인 센터와 홈 플러그인 탭의 플러그인 목록에서 분류별 필터링 지원, 목록 위의 태그 행에 각 분류와 플러그인 수를 표시하며 검색, 필터, 정렬과 함께 사용 가능 (AutoJs4 Runtime 은 "스크립트 런타임" 으로, Bundled Libraries 와 Java Libraries 는 새 분류 "스크립트 라이브러리" 로 이동)
* `추가` 플러그인 센터, 홈 플러그인 탭, 플러그인 설치 마법사의 플러그인 목록에서 여러 열 표시 지원, 플러그인 센터와 플러그인 탭은 분할 표시도 지원하며 창마다 분류, 필터, 정렬, 검색을 따로 가짐 (기본값은 목록 너비에 따라 자동으로 열을 나누며, 세로 모드와 가로 모드별로 설정할 수도 있음; 열이 좁으면 버튼을 "더보기" 메뉴로 옮기고 상태는 이름의 색과 아이콘으로 표시) (위치: 플러그인 센터 메뉴 > 다중 열 표시)
* `추가` 플러그인 센터에서 업데이트할 수 있는 플러그인을 한 번에 업데이트 지원: 목록 위에 업데이트할 수 있는 플러그인 수와 전체 크기를 표시하고, "모두 업데이트" 를 탭하면 체크리스트가 열리며, 확인하면 선택한 플러그인을 차례로 다운로드하고 설치 (도중에 중지할 수 있으며 이미 다운로드한 설치 패키지는 보관; 비활성화한 플러그인은 업데이트 후에도 비활성화 상태 유지)
* `추가` 플러그인 센터와 홈 플러그인 탭의 플러그인 목록에서 길게 눌러 여러 개 선택 지원, 선택한 플러그인을 한꺼번에 활성화, 비활성화, 업데이트, 설치, 삭제, 숨기기하거나 런처 아이콘을 표시 또는 숨길 수 있음 (각 작업은 해당하는 플러그인에만 적용되며, 완료 후 처리한 수와 건너뛴 수를 알림)
* `추가` 플러그인 센터 전역 설정 페이지에 "업데이트 패키지 미리 다운로드" 스위치와 "패키지 캐시" 옵션 추가, 전자는 데이터 요금이 부과되지 않는 네트워크에서 매일 업데이트 확인에 맞춰 플러그인의 새 버전을 미리 다운로드하고, 후자는 다운로드한 설치 패키지를 확인하고 정리 (미리 다운로드하려면 "플러그인 업데이트 자동 확인" 이 켜져 있어야 함) (위치: 플러그인 센터 메뉴 > 전역 설정)
* `추가` 플러그인 센터의 플러그인 설정 페이지에 "플러그인 설정 페이지 열기", "릴리스 기록", "플러그인과 개발자에 대해" 추가, 각각 플러그인 자체의 설정 페이지 (MCP Server 의 포트와 토큰 등) 를 열고, 버전별 변경 내용을 보고, 개발자 정보를 확인하고 프로젝트 페이지를 여는 데 사용; 서드파티 플러그인은 매니페스트에서 자체 설정 페이지를 선언 가능 (참조: 프로젝트 문서 > [플러그인 설정 페이지 입구](https://supermonster003.github.io/AutoJs6-Documentation/#/plugins?id=%e6%8f%92%e4%bb%b6%e8%ae%be%e7%bd%ae%e9%a1%b5%e5%85%a5%e5%8f%a3))
* `추가` 플러그인 세부 정보 대화상자 메뉴에 "ABI 선택하여 다운로드 및 설치" 추가, 다운로드할 플러그인의 ABI 버전을 직접 선택할 수 있음 (해당하지 않는 항목은 회색으로 표시되고 이유가 적힘), 선택한 ABI 는 플러그인별로 기억되어 이후 업데이트에도 사용되며 "자동" 으로 되돌릴 수도 있음 (위치: 플러그인 센터 > 플러그인 세부 정보 > 메뉴 > ABI 선택하여 다운로드 및 설치)
* `추가` 공식 플러그인이 내보내는 Java 클래스를 6.8.0 이전과 같은 방식으로 스크립트에서 다시 직접 사용 가능 (현재는 Pinyin4j 플러그인 1.4.0 이상의 Pinyin4j, Java Libraries 플러그인 1.0.0 이상의 Apache Commons Lang3, Commons IO, Jackson); 플러그인이 설치되지 않았거나 활성화되지 않은 경우, 또는 6.8.0 부터 포함되지 않는 Java 라이브러리를 사용하는 경우 오류 메시지 뒤에 설치 안내나 대체 모듈을 표시
* `추가` 패키징된 앱에 스크립트가 사용하는 공식 플러그인의 Java 패키지 (현재는 Pinyin4j 와 Java Libraries 플러그인) 를 포함할 수 있어, 패키징된 앱을 실행하는 기기에 이러한 플러그인을 더 이상 설치할 필요가 없음 (패키징하는 기기에 해당 플러그인이 설치 및 활성화되어 있어야 함; 포함하지 못한 경우 빌드 성공 대화상자에 원인을 표시)
* `추가` alarms 모듈, 알람 생성, 수정, 삭제 및 조회, 울리고 있는 알람 제어, 타이머와 스톱워치 사용, 그리고 알람에 스크립트를 연결하거나 스크립트에서 알람 이벤트 수신 (3-Chime Alarm 플러그인 필요, 타이머와 스톱워치는 1.1.0 이상 필요)
* `추가` alarms 모듈이 공휴일과 해제 챌린지 지원: alarms.holidays 로 공휴일과 대체 근무일을 조회할 수 있고, 알람을 공휴일에 건너뛰거나 근무일에만 울리게 설정 가능; 알람을 만들 때 계산 문제를 맞히거나, 휴대폰을 흔들거나, 문구를 입력해야 해제되도록 설정 가능 (공휴일은 3-Chime Alarm 1.2.0, 해제 챌린지는 1.3.0 이상 필요)
* `추가` alarms.system, 시스템 시계 앱을 통한 알람 및 타이머 설정, 알람 또는 타이머 목록 열기, 울리고 있는 알람 해제 또는 다시 알림, 시스템의 다음 알람 조회 (플러그인 필요 없음, 실제 동작은 시스템 시계 앱에 따라 다름)
* `추가` camera 모듈, 카메라 목록 조회, 화면 또는 부동 창에서 미리보기, 프레임 단위 분석 (프레임은 ocr, barcode 등의 모듈에 바로 전달하여 인식 가능), 사진 촬영, 플래시, 줌, 노출 및 초점 제어 (3-Prism Camera 플러그인 필요) (참조: 예제 코드 > 3-Prism Camera)
* `추가` video 및 audio 모듈 ($video / $audio 로도 사용 가능), 동영상과 오디오의 자르기, 이어 붙이기, 속도 변경, 트랜스코딩, 프레임 추출, GIF 생성, 자막, 믹싱 등의 가공, Node.js 및 Bun 스크립트에서도 사용 가능 (3-Slate Studio 플러그인 필요; Bun 스크립트는 Bun Runtime 플러그인 설정에서 "Bun 동영상 및 오디오" 를 켜야 함) (참조: 예제 코드 > 3-Slate Studio)
* `추가` video.record 및 audio.record, 화면 녹화 (마이크 또는 기기에서 재생 중인 소리를 함께 녹음 가능) 및 녹음, 중지한 뒤에야 파일을 대상 경로에 저장하며 취소하거나 오류가 나면 파일이 남지 않음, Node.js 및 Bun 스크립트의 recorder 모듈도 마찬가지 (플러그인 필요 없음; 화면을 녹화하기 전에 images.requestScreenCapture 를 호출해야 함)
* `추가` xlsx 모듈 ($xlsx 로도 사용 가능), xlsx/xlsm/xls/csv/tsv/ods 스프레드시트 파일의 읽기, 쓰기, 변환, 병합, 분할 및 암호화, 셀 단위 워크시트 편집, 템플릿에 데이터를 채워 보고서 생성, 차트 추가, 스프레드시트를 이미지로 렌더링 및 뷰어에서 스프레드시트 표시 (3-Tally Sheet 플러그인 필요, 템플릿, 차트, 이미지와 ods 는 1.1.0 이상 필요) (참조: 예제 코드 > 3-Tally Sheet)
* `추가` pdf 모듈 ($pdf 로도 사용 가능), PDF 의 정보, 텍스트 및 목차 읽기, 페이지를 이미지로 렌더링, 페이지 병합, 분할 및 순서 변경, 이미지, 텍스트 또는 HTML 로 PDF 생성, 암호화, 양식 작성, 워터마크와 페이지 번호 추가, 압축, 문서 속성 변경, 그리고 스캔한 문서를 인식해 검색 가능한 PDF 로 만들기 (3-Paper PDF 플러그인 필요, 양식, 워터마크, 압축과 검색 가능한 PDF 는 1.1.0 이상 필요, 검색 가능한 PDF 는 OCR 플러그인도 하나 필요) (참조: 예제 코드 > 3-Paper PDF)
* `추가` 패키징된 앱의 xlsx 및 pdf 모듈 지원, 실행 시 3-Tally Sheet 또는 3-Paper PDF 플러그인 필요 (필요한 권한은 패키징 시 자동으로 추가; Node.js 프로젝트는 files 기능 선언, Bun 프로젝트는 hostCapabilities 에 xlsx.control 또는 pdf.control 선언 필요)
* `추가` "APK 빌드" 페이지에 "유지할 언어" 와 "시스템 서비스" 옵션 추가, 일부 화면 언어만 남겨 크기를 줄이거나, 접근성 서비스나 알림 리스너 서비스를 선언하지 않아 패키징된 앱이 시스템의 해당 목록에 나타나지 않게 할 수 있음 (APK Builder Template 플러그인 1.3.0 이상 필요)
* `추가` 프로젝트 설정 화면의 메뉴에 "정식 키 이름 사용" 추가, project.json 의 별칭 키 (package, version_code, splashText 등) 를 한 번에 정식 키 이름으로 바꾸며 각 설정은 그대로 유지됨 (참조: 프로젝트 문서 > [정식 키 이름 사용](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e6%94%b9%e7%94%a8%e8%a7%84%e8%8c%83%e9%94%ae%e5%90%8d)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_
* `추가` 공식 플러그인이 생성한 코드를 AutoJs6 편집기에서 저장되지 않은 새 스크립트로 열 수 있으며, 사용자가 확인한 뒤 저장
* `추가` "AutoJs6 설정 관리" 페이지의 내보내기, 가져오기와 주기적 백업이 공식 플러그인 설정을 지원, 키 또는 토큰을 포함한 플러그인은 기본적으로 선택 해제되며 암호화하여 저장, settings.categories 및 settings.export 로도 플러그인 설정을 나열하고 내보낼 수 있음 (플러그인 지원 필요, 첫 지원 버전은 3-Macaw Speech 1.5.0, MCP Server 1.3.0 및 3-Stove Agent 1.4.0 이상) (참조: 프로젝트 문서 > [설정](https://supermonster003.github.io/AutoJs6-Documentation/#/settings))
* `추가` 컴패니언 팩 (.aj6pack 파일), 공식 플러그인, 설정, 권한 구성, 작업 디렉터리의 스크립트를 하나의 파일로 묶어, AutoJs6 를 새로 설치한 기기에서 플러그인 설치, 설정 가져오기, 권한 요청, 파일 쓰기를 한 번에 진행 (자격 증명은 암호화하여 저장하며, 적용 전에 먼저 검사하고 확인) (위치: 설정 > AutoJs6 설정 관리 > 컴패니언 팩 내보내기 / 컴패니언 팩 적용) (참조: 프로젝트 문서 > [Companion Pack](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack))
* `추가` 컴패니언 팩을 PC 에서 adb 로 하나 이상의 기기에 배포 지원: PC 용 명령줄 autojs6-companion (npm 패키지) 과 함께 명령 하나로 AutoJs6 와 플러그인 설치, 권한 부여, 설정 가져오기, 파일 쓰기를 진행하며, 보통 기기에서 탭할 필요가 없음 (USB 디버깅을 켜야 함) (참조: 프로젝트 문서 > [Companion Pack](https://supermonster003.github.io/AutoJs6-Documentation/#/companionPack?id=从电脑部署))
* `추가` 개발자 옵션 페이지에 "플러그인 센터 캐시 정리" 옵션 추가, 온라인 인덱스, 설치된 플러그인 정보, 다운로드한 설치 패키지 및 아이콘 캐시를 정리 (위치: 설정 > 개발자 > 개발자 옵션 > 캐시와 초기화)
* `추가` 설정 페이지에 "화면 캡처 범위" 옵션 추가, Android 14 이상의 화면 캡처 권한 대화상자에서 단일 앱 또는 전체 화면을 선택할 수 있음 (기본값은 전체 화면; 단일 앱만 캡처하면 캡처 좌표가 화면 좌표와 다를 수 있음) (위치: 설정 > 스크립트 실행) _[`issue #591`](https://github.com/SuperMonster003/AutoJs6/issues/591)_
* `추가` "스크린 캡처 전경 서비스" 알림에 현재 캡처 주체 (스크립트 파일 이름, 웹 페이지 제목, MCP 클라이언트 이름 또는 플러그인 이름) 를 표시하고 "중지" 버튼을 추가하여 모든 화면 캡처 세션을 종료할 수 있음 (HyperOS 등 화면 캡처를 중지할 방법이 없는 시스템용) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `추가` 설정 페이지에 "응답 없을 때 자동 재시작" 옵션 추가, AutoJs6 의 메인 스레드가 선택한 시간 동안 계속 응답하지 않으면 (예: 스크립트가 UI 스레드에서 무한 루프) 자동으로 재시작하며, 개발자 옵션에 기록된 보고서를 볼 수 있는 "응답 없음 보고서" 추가 (기본값 60 초; 10 분 이내 자동 재시작은 최대 2 회) (위치: 설정 > 스크립트 실행)
* `추가` 3-Probe Debugger 플러그인을 통해 VS Code 등 디버그 어댑터 프로토콜 (DAP) 을 지원하는 디버거로 AutoJs6 스크립트 (TypeScript 포함) 와 Node.js 스크립트를 디버그할 수 있으며, 중단점, 로그 지점, 데이터 중단점, 단계 실행, 호출 스택과 변수 보기를 지원하고, 스크립트는 debugging 모듈로 자신이 디버그 중인지 알 수 있음 (데이터 중단점은 플러그인 1.1.0 이상 필요; VS Code 에서 디버그하려면 VSCode 플러그인 1.3.0 이상 필요; Node.js 스크립트를 디버그하려면 Node.js Runtime 플러그인 2.2.0 이상도 필요) (참조: 예제 코드 > 3-Probe Debugger) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
* `추가` 홈 서랍에 "디버그 서비스" 스위치 추가, 3-Probe Debugger 플러그인의 디버그 서비스를 시작하여 디버거가 연결할 수 있게 하며, 파일 관리자와 편집기에 "디버그 실행" 을 추가하여 스크립트가 디버거 연결을 기다린 뒤 실행되도록 함 (3-Probe Debugger 플러그인 필요)
* `추가` 코드 편집기에서 디버그하는 동안 하단에 디버그 패널을 표시, "변수", "감시", "호출 스택", "중단점" 네 페이지로 구성되며 조건부 중단점, 로그 지점, 데이터 중단점 (값이 바뀌면 일시 중지) 을 지원, 중단점과 감시 식은 파일과 함께 저장되고, 하위 스레드와 타이머 콜백 안의 중단점에서도 멈춤 (Ace 엔진에서 줄 번호를 길게 눌러 중단점을 설정하려면 Ace Editor 플러그인 2.51.0 이상 필요)
* `추가` speech 모듈이 음성 엔진을 미리 불러와 유지하기 (speech.prepare 와 keepLoaded 옵션), 백그라운드 호출어 세션, 상시 호출어 읽고 쓰기 (speech.resident) 를 지원하며, 상시 호출어가 스크립트를 실행하도록 설정할 수 있고, 인식 결과에 단어별 타임스탬프를 포함할 수 있어 자막 만들기에 사용 가능 (3-Macaw Speech 1.6.0 이상 필요, 타임스탬프는 1.7.0 이상 필요) (참조: 프로젝트 문서 > [음성](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `추가` speech.wake 메서드가 autoYield 옵션을 지원, 다른 앱 (녹음 앱, 키보드의 음성 입력 등) 이 녹음하는 동안 마이크를 양보하고 녹음이 끝나면 재개; 호출어 세션의 pause/resume 메서드와 speech.resident 객체의 pause/resume 메서드 및 paused 속성, 호출어 감지를 일시 중지하고 마이크를 놓아 주는 데 사용; speech.resident.set 메서드가 autoYield 를 지원, 다른 앱이 녹음할 때 상시 호출어가 마이크를 양보할지 설정; 다른 앱이 녹음 중이어서 플러그인이 마이크를 열지 못하거나 무음만 받을 때 오류 코드는 MICROPHONE_BUSY (3-Macaw Speech 1.7.0 이상 필요) (참조: 프로젝트 문서 > [음성](https://supermonster003.github.io/AutoJs6-Documentation/#/speech))
* `추가` 파일 관리자에 즐겨찾기와 최근 항목 추가, 자주 쓰는 디렉터리와 파일을 고정하고 최근 연 파일과 디렉터리를 나열하며, 항목은 드래그로 순서 변경, 고정, 제거가 가능하고, 항목을 탭할 때 바로 열지 파일 위치로 이동할지 설정 가능 (최근 항목의 디렉터리는 "폴더 기록" 을 켜야 함) (위치: 경로 메뉴 > 즐겨찾기 / 최근 항목, 설정 > 파일 탐색기)
* `추가` 파일 관리자의 파일 목록에서 여러 열 표시 지원, 메인 화면의 파일 페이지는 분할 창도 지원하며 분할 창마다 자체 디렉터리와 앞으로 / 뒤로 기록을 가지고, 분할 창 사이에서 파일을 바로 복사하고 이동할 수 있음 (기본값은 목록 너비에 따라 자동으로 열을 나누며, 세로 모드와 가로 모드별로 열 수와 분할 창 수를 설정할 수도 있음) (위치: 경로 메뉴 > 다중 열 표시, 설정 > 파일 탐색기 > 다중 열 표시)
* `추가` 파일 관리자 메인 화면의 파일 페이지, 플러그인 센터, 홈 플러그인 탭의 목록에서 두 손가락 확대/축소 지원: 두 손가락을 오므리면 한 열 늘어나고 벌리면 한 열 줄어들며 (분할 시에는 분할 창 수가 늘거나 줄어듦), 확대/축소하는 동안 하단의 부동 막대에서 표시 모드를 전환하고 수를 조정할 수 있음
* `추가` 파일 관리자 "메뉴 항목 사용자 지정" 페이지, 파일 메뉴와 폴더 메뉴 항목의 순서, 표시 여부, 그룹을 조정 (길게 눌러 끌어서 정렬, 한 번에 기본값으로 되돌릴 수 있음) (위치: 파일 / 폴더 메뉴 > 더보기 > 메뉴 항목 사용자 지정, 설정 > 파일 탐색기 > 메뉴 항목 사용자 지정)
* `추가` 파일 메뉴와 폴더 메뉴에 플러그인별 최상위 메뉴를 추가하여 플러그인 동작을 그 안에 모음 (예: "AutoJs4" 메뉴, AutoJs4 Runtime 플러그인이 설치된 경우에만 표시); "버전 기록", "보내다", "다른 앱으로 열립니다" 를 "더보기" 로 옮기고 "AutoJs4 Runtime 설치" 메뉴 항목 제거 (플러그인 센터에서 설치 가능)
* `추가` 파일 관리자에서 3-Tally Sheet 플러그인을 통해 xlsx/xlsm/xls/csv/tsv/ods 스프레드시트 파일 열기 지원, ods 파일에도 스프레드시트 도구 사용 가능 (플러그인이 설치되지 않았으면 플러그인 센터에서 설치하도록 안내; ods 는 3-Tally Sheet 플러그인 1.1.0 이상 필요)
* `추가` 파일 관리자에서 3-Paper PDF 플러그인을 통해 PDF 파일 열기 지원, PDF 파일의 메뉴에서 "검색 가능한 PDF 만들기" 로 스캔한 PDF 의 문자를 인식해 같은 디렉터리에 검색 가능한 사본을 생성 가능 (플러그인이 설치되지 않았으면 플러그인 센터에서 설치하도록 안내; 검색 가능한 PDF 를 만들려면 3-Paper PDF 플러그인 1.1.0 이상과 OCR 플러그인 하나가 필요)
* `수정` 일부 대화상자의 입력란이 오류 메시지를 표시할 때 밑줄이 테마 색상으로 남아 오류 색상으로 바뀐 레이블과 일치하지 않는 문제
* `수정` 앱 아이콘의 바로가기 메뉴에서 "바로가기 백업"이 "플러그인"을 대신 표시하던 문제, 플러그인 센터 진입 항목을 복원하고 아이콘과 텍스트 스타일을 통일
* `수정` 라이트 테마에서 툴바 메뉴의 사용할 수 없는 항목이 사용할 수 있는 항목과 같은 색으로 표시되어 구분하기 어려운 문제
* `수정` 야간 모드가 "시스템을 따르십시오" 로 설정된 경우, AutoJs6 가 실행되지 않는 동안 시스템의 라이트 또는 다크 테마를 전환한 뒤 다시 열면 플러그인 센터 등 화면의 일부 아이콘과 색상이 전환 전의 테마대로 표시되는 문제
* `수정` 설정 화면 등의 분류 제목이 오른쪽에서 왼쪽으로 쓰는 레이아웃에서 왼쪽에서 오른쪽으로 쓰는 텍스트를 표시할 때 왼쪽에 정렬되어 설정 항목과 정렬 방향이 반대가 되는 문제
* `수정` file:// 접두사가 없는 로컬 경로로 Intent 를 통해 스크립트를 실행할 때 "파일을 처리 할 수 없습니다" 가 표시되던 문제, 그리고 app.startActivity / app.intent 의 옵션이 런타임에 연결한 문자열이면 무시되어 대상 앱이 지정한 페이지로 이동하지 못하던 문제 _[`issue #587`](https://github.com/SuperMonster003/AutoJs6/issues/587)_
* `수정` events 모듈의 키, 터치, 알림 등의 이벤트 리스너가 UI 스레드에서 실행되어, 리스너에서 click 을 호출하면 앱이 응답하지 않고 findOne 등의 메서드를 호출하면 오류가 발생하는 문제 _[`issue #590`](https://github.com/SuperMonster003/AutoJs6/issues/590)_
* `수정` Java 인터페이스로 전달된 JS 함수 (view.setOnClickListener 의 리스너 등) 가 UI 스레드에서 예외를 던지면 AutoJs6 가 충돌하고 접근성 서비스도 함께 꺼지던 문제 (이제 오류가 난 스크립트만 종료)
* `수정` 홈 화면으로 돌아간 뒤 또는 최근 앱에서 앱으로 돌아간 뒤 currentPackage / currentActivity / currentComponent 가 한동안 이전 앱을 반환하던 문제, 그리고 Shizuku 사용자 서비스가 예기치 않게 종료된 후 예외를 던져 스크립트가 중단되던 문제 (참조: 프로젝트 문서 > [포그라운드 앱 판정](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=%e5%89%8d%e5%8f%b0%e5%ba%94%e7%94%a8%e7%9a%84%e5%88%a4%e5%ae%9a-foreground-app)) _[`issue #585`](https://github.com/SuperMonster003/AutoJs6/issues/585)_
* `수정` 리스너 실행이 느릴 때 (계속 출력하는 shell.spawn 프로세스의 output 이벤트 리스너 등) setTimeout / setInterval 타이머가 계속 실행되지 않는 문제
* `수정` 여러 스크립트나 엔진이 동시에 화면을 캡처하면 서로 중단시켜 캡처가 실패하고 권한 대화상자가 반복해서 나타나던 문제, 다른 화면 미러링이나 화면 녹화가 시작된 뒤 captureScreen 이 오래 기다린 후 이전 화면을 반환하던 문제, 그리고 비동기 화면 캡처 중 가끔 충돌하던 문제 _[`issue #551`](https://github.com/SuperMonster003/AutoJs6/issues/551)_
* `수정` Shizuku 가 실행 중이고 권한을 부여했는데도 shizuku.state 의 hasService 가 계속 false 일 수 있던 문제, 그리고 Shizuku 가 아직 연결되지 않았을 때 shizuku 명령을 실행하면 "Shizuku 에 액세스할 수 있는 권한이 없습니다" 라고 잘못 보고하던 문제 (이제 먼저 연결을 기다리고, 그래도 연결되지 않으면 "Shizuku 가 실행 중이 아니거나 아직 연결되지 않았습니다" 를 표시)
* `수정` adb 명령으로 "사용 통계 액세스" 를 부여한 뒤에도 홈 서랍과 권한 요청 마법사에서 부여되지 않은 것으로 표시되고, auto.setFlags 로 useUsageStats 를 켜면 여전히 해당 권한이 없다고 보고하던 문제
* `수정` 시스템 프록시를 켜거나 끄거나 바꾼 뒤에도 http 모듈이 이전 연결 방식을 계속 사용하던 문제, 그리고 client.proxy 를 null 로 설정하면 시스템 프록시를 따르지 않던 문제
* `수정` Rhino 엔진에서 async 함수 안의 Error 객체의 호출 스택 (new Error().stack 등) 을 읽을 때 예외가 발생할 수 있는 문제
* `수정` Node.js 프로젝트 실행 중 편집기에서 저장한 소스 파일이 실행 종료 후 실행 시작 시점의 내용으로 되돌아가던 문제
* `수정` 플러그인 센터에서 플러그인 아이콘을 시작점으로 목록을 스크롤하거나 홈 탭을 전환할 때 길게 누르기가 잘못 실행되던 문제, 홈 부동 버튼 메뉴가 닫히는 중에 다시 펼치면 항목을 누를 수 없던 문제, 홈을 연 직후 플러그인 탭으로 전환하면 충돌할 수 있던 문제, 그리고 부동 버튼 메뉴의 "플러그인 센터" 아이콘이 작고, 페이지가 다시 만들어진 뒤 다른 탭에서 부동 버튼을 길게 눌러도 플러그인 센터가 열리던 문제
* `수정` 플러그인 목록 로드가 끝난 뒤에도 플러그인 센터와 홈 플러그인 탭의 빈 상태 안내가 이미 표시된 플러그인 목록 위에 가끔 겹쳐 남아 있던 문제
* `수정` 홈에 환영 안내가 표시되는 동안 화면이 계속 다시 그려져 배터리 소모가 늘어나는 문제
* `수정` 플러그인 센터에서 새로 설치했거나 스위치를 막 켠 플러그인이 직후 AutoJs6 가 종료되면 활성화 상태가 저장되지 않던 문제, 그리고 플러그인 서명을 일시적으로 읽을 수 없을 때 (예: 덮어쓰기 설치 중) 활성화된 플러그인이 영구적으로 비활성화되던 문제
* `수정` 플러그인 센터가 일시적으로 플러그인에 연결하지 못한 후, 스크립트에서 해당 플러그인을 호출하면 "플러그인 센터에서 활성화되어 있지 않습니다" 오류가 계속 발생하거나 "플러그인 없음" 으로 잘못 보고하던 문제 (이제 먼저 플러그인에 다시 연결하고, 여전히 연결할 수 없으면 목록의 해당 플러그인에 "일시적으로 비활성화됨" 과 이유를 표시하여 직접 끈 경우와 구분)
* `수정` 플러그인 센터가 더 높은 버전의 AutoJs6 가 필요한 플러그인 업데이트를 안내하여, 업데이트 후 플러그인을 활성화할 수 없게 되던 문제 (이제 AutoJs6 버전이 요구 사항을 충족하기 전에는 이러한 업데이트를 안내하지 않으며, 설치하기 전에 필요한 버전을 알림)
* `수정` ARM 변환을 지원하는 x86_64 에뮬레이터 (MuMu Player 등) 에서 OpenCV, ImageQuant, 3-Block Compose 등의 플러그인이 AutoJs6 프로세스가 아닌 기기의 ABI 로 네이티브 라이브러리를 선택하여 로드하지 못하던 문제 (일반 휴대폰은 영향 없음)
* `수정` 플러그인 설치 마법사에서 플러그인 설치가 막 끝날 때 "설치 중지" 를 누르면, 실제로는 설치된 플러그인이 결과에서 취소된 것으로 기록되던 문제
* `수정` 기기에 APK 설치 프로그램으로 등록된 다른 앱 (MT Manager 등) 이 있으면 플러그인이나 APK 를 설치할 때마다 먼저 앱 선택 화면이 나타나던 문제 (이제 시스템 기본 설치 프로그램에 바로 넘김)
* `수정` 플러그인 업데이트 상세 내용이 앱 언어로 표시되지 않고, 릴리스 기록 내용이 비어 있거나 버전이 누락되는 문제
* `수정` MCP 서버 스위치를 시작이 완료되기 전에 끄면 이후 다시 켜도 매번 실패하던 문제, 그리고 MCP Server 플러그인이 시스템에 의해 강제 중지되면 스위치가 꺼지던 문제 (이제 플러그인을 자동으로 깨워 다시 연결하며, 당장 복구할 수 없으면 원인과 설정 안내를 표시)
* `수정` 플러그인 센터에서 MCP Server 의 스위치를 한 번도 전환하지 않았다면, 홈 서랍에서 MCP Server 설정을 열 때 플러그인 자체의 설정 페이지가 아니라 플러그인 센터의 플러그인 설정 페이지가 열리던 문제 _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `수정` 시스템이 AutoJs6 와 공식 플러그인의 연결을 차단할 때 (vivo / ColorOS / Flyme 등 시스템의 연관 실행 및 백그라운드 제한 등) MCP 서버 스위치와 플러그인 센터가 막연하거나 영어로 된 안내만 표시하던 문제, 그리고 "활성화" 를 두 번 눌러야 하던 문제 (이제 "시스템이 연결을 차단함" 과 시스템 설정에서 허용해야 하는 항목을 표시하며, 해당 설정 페이지를 바로 열 수 있음) _[`MCP Server #3`](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server/issues/3)_
* `수정` 접근성 동반 플러그인 (3-Adapt A11y 등) 을 AutoJs6 를 따르도록 설정한 경우, 플러그인이 시스템에 의해 강제 중지되면 그 접근성 서비스가 꺼져 직접 다시 켜야 했던 문제 (이제 AutoJs6 가 자체 Root, "보안 설정 쓰기" 또는 Shizuku 권한으로 다시 켬)
* `수정` 3-Stove Agent 가 연결 완료 전에 끊기거나, 압축 파일 탐색 중 일찍 돌아가거나, 패키징을 중단하거나, 플러그인을 호출하는 작업이 연결되는 순간 취소된 후 AutoJs6 와 플러그인의 연결이 계속 해제되지 않는 문제
* `수정` 3-Stove Agent 플러그인에 설정한 스크립트 디렉터리가 요구 사항에 맞지 않을 때 첫 연결에서 이유 없이 시간 초과만 표시되던 문제, 그리고 AI 플러그인을 호출하는 스크립트와 3-Stove Agent 작업이 플러그인에 연결되지 않을 때 요청 시간 제한 전체를 기다린 뒤에야 실패하던 문제 (이제 즉시 이유를 알려 주며, ai.agent.status 도 연결하지 못한 이유를 알려 줌) _[`issue #589`](https://github.com/SuperMonster003/AutoJs6/issues/589)_
* `수정` 앱 패키징 중 시스템이 APK Builder 플러그인 프로세스를 일시 중지하면 패키징 대화상자가 아무 안내 없이 계속 멈춰 있던 문제, 그리고 서명 단계에서 취소하면 패키징 실패로 처리되던 문제 (APK Builder Template 플러그인 1.3.0 이상 필요)
* `수정` 코드 편집기에서 Ace 엔진을 사용할 때 엔진 응답이 느려 수정 전의 텍스트가 저장되거나 실행되던 문제, 그리고 AutoJs6 실행 중에 Ace Editor 플러그인을 업데이트한 뒤 파일을 열 때마다 엔진이 두 번 로드되고 화면이 하얗게 깜빡이던 문제
* `수정` Android 7.x 에서 코드 편집기가 JsDroidEditor 엔진을 사용할 때 텍스트 영역을 눌러도 소프트 키보드가 나타나지 않던 문제, 그리고 스크립트를 저장하면 fchmod EPERM 오류가 발생하고 외부 저장소에 다른 이름으로 저장할 수 없던 문제
* `수정` 코드 편집기에 저장하지 않은 대량의 수정 내용이 있을 때 백그라운드로 전환하거나 로그 페이지 등 다른 페이지를 열면 앱이 비정상 종료되던 문제
* `수정` 코드 편집기가 JsDroidEditor 엔진을 사용할 때 "코드 서식 정리" 가 항상 실패를 표시하던 문제, 그리고 서식 정리가 숫자 구분자, BigInt 리터럴, 클래스 private 멤버를 쪼개어 구문 오류가 생기던 문제 (이제 서식 정리에 실패하면 원인을 표시하고 코드는 그대로 유지)
* `수정` 로그 페이지의 "복사" 가 로그가 많을 때 화면을 멈추게 하고, 일부 기기에서는 아무것도 복사하지 않던 문제 (이제 클립보드에 담을 수 있는 만큼 최근 로그를 복사하고 개수를 알리며, 공유하거나 파일로 내보낼 수도 있음)
* `수정` Android 17 이상에서 서버 모드를 켜면 스위치가 즉시 저절로 꺼지던 문제, LAN 검색 시작에 실패하면 서버 모드를 켤 수 없던 문제, 그리고 네트워크를 전환한 뒤 표시되는 주소가 갱신되지 않던 문제 (이제 "로컬 네트워크" 권한이 없으면 안내를 표시하고, 켤 수 없을 때 원인을 표시) _[`issue #600`](https://github.com/SuperMonster003/AutoJs6/issues/600)_
* `수정` VSCode 또는 JetBrains 플러그인과 큰 데이터를 주고받을 때 상대방이 응답하지 않는 것으로 잘못 판단하여 연결을 끊던 문제, VSCode 플러그인으로 실행할 때 packageName 등을 적지 않은 프로젝트가 실행되지 않던 문제, 그리고 실행이 끝난 뒤 런타임이 회수되지 않던 문제 (이제 프로젝트 압축 해제에 실패한 원인을 VSCode 출력에 표시) _[`issue #597`](https://github.com/SuperMonster003/AutoJs6/issues/597)_
* `수정` 다국어 화면에서 일부 문구가 잘못 번역되거나 번역이 누락된 문제
* `수정` 문서 소스가 "온라인 문서" 로 설정된 경우 첫 페이지 이외의 문서 페이지를 열면 404 가 표시되던 문제
* `수정` Android 7.0 에서 온라인 문서가 로드되지 않던 문제, 그리고 스크립트가 github.io 와 autojs6.com 의 HTTPS 주소에 접근할 때 인증서 검증에 실패하던 문제
* `수정` project.json 에 hideLogs, hideSplash 등으로 쓴 실행 옵션이 패키징된 앱에서 설정과 반대로 동작하고, 프로젝트 설정을 저장할 때마다 값이 반전되던 문제; 이미 반전된 값은 자동으로 되돌려지지 않으므로 한 번 확인하거나 logsVisible 등의 표기로 바꾸세요 _[`issue #596`](https://github.com/SuperMonster003/AutoJs6/issues/596)_
* `수정` project.json 에 자동으로 복구할 수 없는 형식 오류가 있을 때 일부 키 이름, 작은따옴표, 이스케이프, 따옴표 없는 값, 주석 또는 불필요한 쉼표로 쓴 옵션이 무시되고 기본값으로 처리되던 문제, 그리고 node, bun 또는 agent 안의 같은 이름의 키가 프로젝트 설정으로 잘못 읽히던 문제 (참조: 프로젝트 문서 > [키 이름과 읽기 규칙](https://supermonster003.github.io/AutoJs6-Documentation/#/projectConfig?id=%e9%94%ae%e5%90%8d%e4%b8%8e%e8%af%bb%e5%8f%96%e8%a7%84%e5%88%99))
* `수정` 프로젝트 설정 화면에서 저장한 뒤 파일 관리자에서 프로젝트의 상위 디렉터리로 돌아가면 프로젝트 폴더가 알 수 없는 유형의 파일 (물음표 아이콘과 크기가 표시되고 "실행" 및 "편집하다" 버튼이 없음) 로 표시되는 문제
* `수정` 화면 언어를 바꾼 뒤 파일 관리자 메뉴의 플러그인 동작이 이전 언어의 이름으로 계속 표시되던 문제, 그리고 플러그인 목록을 새로 고치는 동안 이러한 동작을 탭하면 실행되지 않던 문제
* `수정` 파일 관리자의 "복사 위치" 로 디렉터리를 자기 자신이나 하위 디렉터리로 복사하면 끝없이 중첩 복사되는 문제 (이제 그렇게 복사하거나 이동할 수 없다고 알려 줌)
* `수정` 파일 관리자와 플러그인 센터에서 다중 선택 중 아래쪽에 나타나는 안내가 다중 선택 도구 모음을 가려 도구 모음의 버튼을 누를 수 없던 문제
* `수정` 파일 관리자에서 이전 디렉터리로 돌아가거나, 화면 분할을 시작 또는 종료하거나, 페이지가 다시 만들어진 뒤 목록의 스크롤 위치가 어긋나던 문제, 그리고 접어 둔 분류가 다시 펼쳐지던 문제
* `수정` 파일 관리자, 코드 편집기 등에서 Shizuku 를 사용하도록 선택한 뒤 권한 대화상자에서 거부하면 아무 설명이 없던 문제, 그리고 다시 묻지 않음으로 거부한 뒤 다시 선택해도 아무 반응이 없던 문제
* `수정` 파일 관리자에서 Shizuku 또는 Root 로 Android/data 등 제한된 디렉터리를 읽지 못했을 때 페이지에 Shizuku 또는 Root 를 사용하라는 안내만 있고 실패 원인이 표시되지 않던 문제
* `수정` 한 입력란의 커서와 선택 핸들에 테마 색상을 적용하면 이후에 여는 다른 입력란 (스크립트 UI 의 입력란 등) 의 커서와 선택 핸들도 그 색상이 되던 문제 (Android 10 이상)
* `수정` 패키징된 앱의 project.json 에 포그라운드 서비스, 화면 캡처 또는 부팅 시 실행에 필요한 권한이 없을 때, "전경 서비스" 를 켜면 바로 충돌하거나, 화면 캡처 권한을 허용한 뒤에야 실패하거나, 부팅 시 실행되지 않고 아무 안내도 없던 문제 (이제 패키징 시 이 권한들을 항상 유지하며, 없으면 바로 원인을 표시; 이미 패키징된 앱은 APK Builder Template 플러그인 1.3.0 이상으로 다시 패키징해야 함) _[`issue #594`](https://github.com/SuperMonster003/AutoJs6/issues/594)_
* `수정` Android 11 이상에서 패키징된 앱이 다른 앱을 볼 수 없어 app.launch / launchApp 가 설치된 앱에 대해 false 를 반환하던 문제, 그리고 같은 이름의 앱이 여러 개일 때 app.launchApp 가 실행 진입점이 있는 앱을 실행하지 않던 문제 (이미 패키징된 앱은 APK Builder Template 플러그인 1.3.0 이상으로 다시 패키징해야 함) (참조: 프로젝트 문서 > [app.launchApp](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=app-launchapp-appname))
* `수정` 패키징된 앱의 접근성 서비스가 꺼져 있을 때 패키징된 앱 자체가 아니라 AutoJs6 를 선택하라고 안내하던 문제, useFeatures 를 읽지 않아 continuation 을 사용할 수 없던 문제, 그리고 "시작 시 공유 저장소 접근 필요" 를 켜면 저장소 접근 대화상자가 나타나자마자 비정상 종료되던 문제 (이미 패키징된 앱은 APK Builder Template 플러그인 1.3.0 이상으로 다시 패키징해야 함) (참조: 프로젝트 문서 > [auto.waitFor](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-waitfor))
* `개선` 런타임에 dex / jar / aar 를 로드한 뒤 Java 패키지와 클래스에 처음 접근하는 시간, 그리고 JavaAdapter 등 런타임에 생성되는 Java 클래스의 객체를 처음 만드는 시간이 크게 단축
* `개선` 화면 캡처 세션을 AutoJs6 프로세스 안에서 공유: 스크립트, 하위 스크립트, Node.js 및 Bun 스크립트, 웹 페이지와 MCP Server 등의 화면 캡처가 한 번의 권한 허용을 함께 사용하여 더 이상 서로 중단시키지 않으며, images.getScreenCaptureOptions 로 공유 여부와 참여자 수를 알 수 있음 (설정에서 끌 수 있음) (위치: 설정 > 스크립트 실행 > 화면 캡처 세션 공유)
* `개선` 여러 스크립트가 화면 캡처 세션을 공유하는 동안 동시에 하나의 화면 녹화만 허용: 다른 스크립트가 녹화를 시작하면 녹화 중인 쪽을 알려 주는 오류가 발생하며, 녹화 중에는 다른 스크립트의 captureScreen 이 녹화 중인 화면을 반환
* `개선` images.captureScreen 속도 향상: 정지된 화면에서는 최신 프레임을 거의 즉시 반환하고, 여러 스크립트가 동시에 화면을 캡처해도 더 이상 차례를 기다리지 않으며, 새 화면을 얻을 수 없을 때 (화면이 꺼진 경우 등) 는 이전 스크린샷을 더 빨리 반환; Node.js 및 Bun 스크립트의 캡처에도 동일하게 적용
* `개선` images.captureScreen 의 화면 캡처 자동 요청이 거부되거나 시간이 초과되면, 같은 실행 중에는 더 이상 허용 창을 반복해서 표시하지 않고 이유를 밝힌 예외를 던짐 (images.requestScreenCapture 를 명시적으로 호출하면 다시 요청할 수 있음) _[`issue #601`](https://github.com/SuperMonster003/AutoJs6/issues/601)_
* `개선` 프로젝트의 메인 스크립트가 프로젝트 루트 디렉터리에 없을 때, 메인 스크립트에서 상대 경로로 require 한 모듈을 먼저 프로젝트 루트 디렉터리에서 찾고, 없으면 메인 스크립트가 있는 디렉터리에서 찾음
* `개선` app.launch / launchPackage / launchApp 는 실행에 실패하거나 시스템에 의해 차단될 수 있을 때 콘솔에 경고를 출력하여 원인과 해결 방법을 알려 주며 (예: "다른 앱 위에 표시" 권한 없음), 반환값은 바뀌지 않음 (참조: 프로젝트 문서 > [실행 실패와 화면이 열리지 않는 경우](https://supermonster003.github.io/AutoJs6-Documentation/#/app?id=%e5%90%af%e5%8a%a8%e5%a4%b1%e8%b4%a5%e6%88%96%e7%95%8c%e9%9d%a2%e6%9c%aa%e6%89%93%e5%bc%80-launch-failures))
* `개선` http 모듈의 client.proxy 를 "host:port", "socks5://host:port", "direct" 등의 문자열로 쓸 수 있으며, 현재 요청에만 적용되는 요청 옵션 proxy 를 추가하고, 값이 잘못되면 사용할 수 있는 형식을 나열한 오류를 표시 (참조: 프로젝트 문서 > [HttpRequestBuilderOptions](https://supermonster003.github.io/AutoJs6-Documentation/#/httpRequestBuilderOptionsType?id=p-proxy))
* `개선` gallery.convert 의 targetBytes 와 quality 옵션을 PNG 출력에도 사용하여 손실 압축 PNG 를 얻을 수 있음 (3-Maple Image 3.5.0 이상 필요)
* `개선` 플러그인 다운로드 안정성 향상: raw.githubusercontent.com 에 연결할 수 없으면 jsDelivr 미러에서 플러그인 목록을 가져오고, 다운로드가 중단되면 자동으로 다시 시도하며 이어받기를 하고, 그래도 실패하면 실패 세부 정보를 표시하며 다운로드 링크를 복사하거나 브라우저, 시스템 다운로드 관리자로 다운로드할 수 있음
* `개선` 플러그인 센터의 설치와 업데이트를 백그라운드 다운로드로 변경하여 진행 상황을 목록 항목에 표시하고, 여러 플러그인을 동시에 다운로드할 수 있으며, 플러그인 센터를 떠나도 중단되지 않음; 설치 전에 설치 패키지의 크기, 패키지 이름, 버전과 서명을 확인하고, 확인된 설치 패키지는 보관하여 취소하거나 실패한 뒤 다시 설치할 때 다시 다운로드할 필요가 없음
* `개선` 플러그인 센터 목록 항목을 더 간결하게 변경: 오른쪽에 주 작업 (설치 버튼 또는 활성화 스위치) 과 "더보기" 두 버튼을 고정으로 표시하고, 플러그인 제목의 색으로 새로 설치됨, 활성화 실패, 비활성화됨 등의 상태를 나타내며, 목록 항목의 다른 곳을 탭하면 세부 정보를 볼 수 있음
* `개선` 플러그인 센터에서 기기에 설치되어 있지만 플러그인 인덱스에 등록되지 않은 구형 SDK 플러그인 (Auto.js Pro 시절의 플러그인 등) 의 설명 위치에 "[ 알 수 없는 설명 ]" 대신 "[ 구형 SDK 플러그인 ]"을 표시
* `개선` 플러그인 센터의 플러그인 설정 페이지 조정: 런처 진입점이 없는 플러그인은 "런처 아이콘 표시" 를 켤 수 없고, "플러그인 숨기기" 를 "플러그인 표시" 스위치로 바꾸며, 그룹 순서를 조정하고, 3-Adapt A11y 의 "고급 보호" 는 Android 17 이상에서만 표시
* `개선` 플러그인 사용 설명 페이지에서 내용, Markdown 또는 선택한 코드 블록을 각각 복사할 수 있으며, 릴리스 기록 페이지는 플러그인 이름을 부제목으로 표시하고, 오프라인일 때 플러그인에 포함된 릴리스 기록을 표시
* `개선` TypeScript Engine 플러그인이 컴파일을 거부할 때 (시스템 WebView 버전이 낮은 경우 등) 콘솔 첫 줄과 toast 에 플러그인이 알려 준 이유를 표시하며, 더 이상 일률적으로 TypeScript 컴파일러 플러그인을 사용할 수 없다고 표시하지 않음
* `개선` 플러그인 설치 마법사의 플러그인 설명 스위치를 기본적으로 켜고 선택을 기억하며, 어떤 사전 설정에서도 다른 플러그인을 선택할 수 있고, 수동으로 조정하면 "사용자 지정" 을 표시
* `개선` 플러그인 센터 메뉴와 플러그인 설치 마법사에 "6.7에서 6.8로 업그레이드" 옵션을 추가하여 프로젝트 문서의 업그레이드 안내 (플러그인이 제공하게 된 기능과 해당 플러그인, 자주 발생하는 오류의 의미, 플러그인 설치 실패 시 해결 방법 등) 를 열 수 있음
* `개선` 코드 생성 모델과 편집기 글꼴 다운로드가 중단되면 자동으로 다시 시도하고 이어받기를 하며, 다운로드 URL 하나가 실패하면 다음 URL 을 사용
* `개선` 색상이 따로 지정되지 않은 대화상자의 버튼, 체크박스, 라디오 버튼, 입력란과 링크가 테마 색상을 따르며 (이전에는 파란색으로 고정), 대화상자 배경에 맞춰 잘 보이도록 자동 조정 (스크립트가 dialogs 모듈로 만드는 대화상자는 변경 없음)
* `개선` 설정 페이지에 "개발자" 분류를 추가하여 이전에 숨겨져 있던 "개발자 옵션" 항목을 표시; 개발자 옵션을 다시 분류하고, "AI 서비스 설정" 과 "메일 설정" 은 3-Stone AI 와 3-Stamp Mail 플러그인 자체 화면에서 설정하도록 변경하며, "GitHub Token" 을 플러그인 센터 설정 > 온라인 플러그인 소스로 이동
* `개선` "정보" 페이지의 "피드백" 버튼을 "GitHub" 로 변경 (프로젝트 홈페이지를 엶); "앱과 개발자에 대해" 설정의 길게 누르기 설명에서 "그룹 가입" 버튼을 제거하고, 이 설명과 "문서 소스" 설정의 길게 누르기 설명에 AutoJs6 유지 관리가 중단되었음을 명시
* `개선` "정보" 페이지의 "라이센스" 목록에 AutoJs6 가 실제로 사용하는 오픈 소스 라이브러리와 그 라이센스를 모두 추가 (기존 21 개, 43 개 추가)
* `개선` 접근성 설정 제한을 Shizuku 또는 Root 로 자동 해제할 수 있으며, 접근성 서비스 관리자는 제한이 확인된 경우에만 강조 표시하고, 해제할 수 없으면 수동 해결 방법을 안내
* `개선` auto(mode) (auto("fast") 등) 가 auto() 와 마찬가지로 접근성 서비스가 켜져 있는지 확인하며, 켜져 있지 않고 자동으로 켤 수 없으면 접근성 설정을 열고 스크립트를 중지 (참조: 프로젝트 문서 > [auto](https://supermonster003.github.io/AutoJs6-Documentation/#/automator?id=auto-mode))
* `개선` 로그 페이지의 로그를 앱을 다시 시작하거나 시스템에 의해 종료된 후에도 볼 수 있으며, 페이지가 다시 생성된 후에도 스크롤 위치와 글자 크기를 유지하고, 로그 항목을 길게 누르면 다중 선택하여 복사하거나 공유할 수 있음
* `개선` 로그의 "런타임이 회수되지 않았습니다" 경고에 메모리 진단 페이지의 위치를 표시하며, 탭하면 바로 열림
* `개선` 클라이언트 모드와 서버 모드가 AutoJs6 JetBrains 플러그인 (IntelliJ IDEA, WebStorm 등에서 사용) 을 인식하여, 알림과 관리자에 IDE 이름과 버전을 표시하고, 스크립트의 시작과 종료를 IDE 에 알려 IDE 의 중지 버튼으로 스크립트를 중지할 수 있음
* `개선` 앱을 패키징할 때 프로젝트 또는 출력 위치가 공유 저장소에 있는데 AutoJs6 에 "모든 파일에 액세스" 권한이 없으면, 설명 대화상자를 띄우고 바로 권한을 부여할 수 있음
* `개선` "APK 빌드" 페이지의 서명 스킴에서 "V1" 만 선택한 경우, 패키징 실패 대화상자에 이유 (V1 서명만 있는 앱은 Android 11 이상에 설치할 수 없음) 를 설명하고 V2 를 포함하는 스킴을 다시 선택하도록 안내
* `개선` 패키징된 앱이 더 이상 AutoJs6 자체의 페이지와 진입점 (홈, 설정, 편집기, 플러그인 센터, 홈 화면 위젯, Tasker 플러그인 등) 을 선언하지 않으며, app.startActivity 등은 패키징된 앱 자체의 설정 페이지와 로그 페이지만 열 수 있고, 레이아웃 분석에서 더 이상 "코드를 생성합니다" 를 제공하지 않음
* `개선` 패키징된 앱이 더 이상 DEX 컴파일러를 포함하지 않으며, 프로젝트 안의 jar 와 aar 는 패키징할 때 미리 DEX 로 변환됨; 런타임에야 얻는 jar 는 "APK 빌드" 페이지에서 "런타임 DEX 컴파일" 옵션을 선택해야 함
* `개선` 패키징된 앱이 AutoJs6 에서만 사용하는 화면, 컴패니언 팩, 파일 관리자, 플러그인 센터, 패키징 및 컴파일 코드와 관련 라이브러리, 그리고 Python, Lua, QuickJS, AutoJs4, Java 및 Kotlin Runtime 플러그인의 클라이언트 코드를 더 이상 포함하지 않아, DEX 컴파일러를 포함하지 않게 된 것과 합쳐 약 17 MB 작아짐; 스크립트가 이러한 기능이나 라이브러리를 사용하면 AutoJs6 에서만 사용할 수 있다는 오류를 표시 (참조: 프로젝트 문서 > [패키징된 앱에 없는 AutoJs6 페이지와 클래스](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb)) (참조: 프로젝트 문서 > [패키징된 앱에 포함되지 않는 라이브러리](https://supermonster003.github.io/AutoJs6-Documentation/#/scriptingJava?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%8d%e5%8c%85%e5%90%ab%e7%9a%84%e5%ba%93))
* `개선` 패키징된 앱에서 camera, gallery, terminal, yolo, installer, plugins.tools, 그리고 alarms, video, audio, files.batchRename, ai.agent 중 플러그인이 필요한 부분을 사용할 수 없음: 상태 조회는 사용 불가를 반환하고, 그 밖의 호출은 코드 PACKAGED_APP_UNAVAILABLE 오류를 던짐 (alarms.system, video.record, audio.record 는 이전처럼 사용 가능) (참조: 프로젝트 문서 > [패키징된 앱에 없는 AutoJs6 페이지와 클래스](https://supermonster003.github.io/AutoJs6-Documentation/#/qa?id=%e6%89%93%e5%8c%85%e5%ba%94%e7%94%a8%e4%b8%ad%e6%b2%a1%e6%9c%89%e7%9a%84-autojs6-%e9%a1%b5%e9%9d%a2%e4%b8%8e%e7%b1%bb))
* `개선` 프로젝트 설정 화면에서 효과가 없는 "안정적인 모드" 확인란을 제거하고, 예제 코드의 "레이아웃" 아래 프로젝트 3 개의 project.json 을 정식 키 이름으로 변경 (by [X-SCI-TECH](https://github.com/X-SCI-TECH)) _[`issue #598`](https://github.com/SuperMonster003/AutoJs6/issues/598)_ _[`pr #599`](https://github.com/SuperMonster003/AutoJs6/pull/599)_
* `개선` 프로젝트 설정 화면에서 직접 편집할 수 있는 항목 추가 (프로젝트 유형, 실행 설정, 시작 화면 슬로건 및 기본적으로 접혀 있는 "APK 빌드 옵션"), 메뉴에 "project.json 편집" 추가, 편집기에서 돌아오면 화면이 파일을 다시 읽음
* `개선` 프로젝트 설정 화면과 패키징 화면에서 project.json 을 저장할 때 화면이 다루지 않는 키와 그 원래 위치를 유지하며, abis 에 적은 arm64 를 arm64-v8a 로 인식
* `개선` 기본 스크립트 작업 디렉터리를 저장소 권한이 있으면 자동으로 생성하여 더 이상 "디렉터리가 없음" 을 표시하지 않음; 권한이 없으면 파일 관리자에서 필요한 권한을 설명하고 "권한 부여" 버튼을 제공
* `개선` 파일 관리자의 "디렉터리 접근" 대화상자를 아이콘이 있는 선택 목록으로 변경하고 각 항목에 용도 설명과 상태를 표시하며, 사용할 수 없는 항목은 회색으로 표시하고 이유를 설명
* `개선` 파일 관리자의 경로 메뉴 재배치: 버튼을 두 줄로 배치하고 레이블을 줄이며, Android/data 등을 기본적으로 접힌 "더보기" 로 옮기고, 대화상자나 설정 페이지를 열어도 메뉴가 열린 상태를 유지하며, 넓은 화면의 기기에서는 경로 표시줄 끝에 표시
* `개선` 파일 관리자 상단 경로 표시줄의 아무 구간이나 길게 누르면 루트부터 그 구간까지의 전체 경로를 복사
* `개선` 파일 관리자의 "편집 백업" 을 "특권 편집 백업" 으로 바꾸고 용도 (Shizuku / Root 로 편집하기 전에 자동 저장된 사본) 를 설명하며, 권한이 없으면 해당 항목을 회색으로 표시하고 이유를 명시
* `개선` 파일 관리자의 항목 내 버튼 조정: 설치 패키지, 이미지, 오디오 / 동영상 파일을 탭하면 정보를 표시하고, 보기와 재생은 항목 내 버튼을 사용하며, 이미지 항목에 "편집하다", 프로젝트 폴더 항목에 "실행" 과 "편집하다" 를 추가하고, 파일 항목에 더 이상 플러그인 아이콘을 표시하지 않음
* `개선` 파일 관리자에서 플러그인이 제공하는 동작이나 압축 파일 작업이 실패하면, 영어 내부 오류 메시지 대신 화면 언어로 원인과 해결 방법을 안내; 압축 파일 안의 폴더를 읽을 수 없을 때 압축 파일을 바로 다시 열 수 있음
* `개선` 일부 의존성 또는 로컬 라이브러리 버전 조정 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v681)_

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