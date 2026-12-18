<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>SystemHelper</h1>
  <p>
    تطبيق Android للمساعدة في مهام النظام والأتمتة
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

### اللغات

******

ملف README.md الحالي يدعم اللغات التالية:

 - [简体中文 [zh-Hans]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hans.md)
 - [繁體中文 (香港) [zh-Hant-HK]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-HK.md)
 - [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-TW.md)
 - [English [en]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-en.md)
 - [Français [fr]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-fr.md)
 - [Español [es]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-es.md)
 - [日本語 [ja]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ja.md)
 - [한국어 [ko]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ko.md)
 - [Русский [ru]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ru.md)
 - العربية [ar] # حالي

******

### المقدمة

******

SystemHelper تطبيق Android مستقل للمساعدة في مهام النظام والأتمتة.

هذا المستودع مشروع مستقل مشتق من AutoJs6، وليس مشروعًا أو إصدارًا رسميًا له. نحتفظ بالتراخيص وإشعارات حقوق النشر ومعلومات المصدر المنطبقة، مع فصل هوية التطبيق وحدود الوحدات وتطبيقات الإضافات التي خضعت لمراجعة محلية تدريجيًا.

* [تاريخ المشروع الأصلي ومعلومات المصدر](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [مواصفات البروتوكول المؤرشفة](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

******

### الوظائف

******

* يمكن استخدامه كبيئة تطوير تكاملية (IDE) لـ JavaScript (إكمال الكود / إعادة تسمية المتغيرات / تنسيق الكود)
* دعم تشغيل الأتمتة باستناد إلى [خدمة الوصول](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService)
* دعم الإجراءات السريعة لزر الطفو (تسجيل وتشغيل السكربت / عرض حزمة النشاط / تحليل التخطيط)
* دعم واجهة برمجة التطبيقات الخاصة بالموصل وتوفير التصفح/استرجاع المعلومات/تشغيل الموصلات (مشابه لـ [UiAutomator](https://developer.android.com/training/testing/ui-automator))
* دعم تحليل واجهة التخطيط (مشابه لـ LayoutInspector في Android Studio)
* دعم ميزة التسجيل وتشغيل التسجيل
* دعم لقطة الشاشة/حفظ لقطة الشاشة/البحث عن اللون في الصورة/مطابقة الصورة
* دعم كتابة الواجهة باستخدام [E4X](https://zh.wikipedia.org/wiki/E4X) (ECMAScript for XML)
* دعم تجميع ملفات أو مشاريع السكربت إلى ملفات APK
* دعم توسيع الميزات باستخدام صلاحيات الروت (النقر, السحب, التسجيل, أوامر shell)
* دعم الاستخدام كمكون إضافي لـ Tasker
* يدعم الاتصال بـ VSCode للتطوير على الحاسوب (يتطلب الامتداد الأصلي [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension) الذي تتم صيانته بشكل منفصل)

يقرأ مركز الملحقات محاذاة الصفحات من الفهرس الرسمي و manifest المثبت، ويحذر قبل تثبيت أو تفعيل إصدارات غير متوافقة على أجهزة 16 KB. [دليل Android لأحجام الصفحات 16 KB](https://developer.android.com/guide/practices/page-sizes)

إدخالات مركز الملحقات هي بيانات فهرس تشير إلى حزم موزعة بشكل مستقل، وليست تطبيقات مضمّنة. لا يثبت إدخال الفهرس أو تجزئة APK مراجعة الشيفرة المصدرية؛ راجع [جرد المصادر وملاحظات المراجعة](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md#plugin-center-sources).

******

### البيئة

******

- نظام تشغيل Android
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://zh.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] وما بعده

توفر [صفحة إصدارات SystemHelper](https://github.com/JimsZack/systemhelper/releases) حاليًا ثلاثة ملفات APK: arm64-v8a وarmeabi-v7a وuniversal، وفق معمارية المعالج للمكتبات الأصلية المضمنة:

- `arm64-v8a`: أجهزة ARM بنظام 64 بت, أي معظم الهواتف والأجهزة اللوحية الحديثة
- `armeabi-v7a`: أجهزة ARM بنظام 32 بت, غالبًا الهواتف الأقدم, أو الأنظمة التي لا تشغل إلا تطبيقات 32 بت
- `universal`: يحتوي على جميع ABI السابقة ويُثبَّت على أي جهاز, وحجمه أكبر قليلًا فقط من إصدار ABI واحد (نحو 1.2 MB إضافية في 6.8.0)

إذا لم تكن متأكدًا, فنزّل ملف APK الذي يحتوي اسمه على `universal`; جميع ملفات APK لها التوقيع ورمز الإصدار نفسيهما, لذا يمكن لاحقًا تثبيت أحدها فوق الآخر.

******

### الدليل

******

توجد وثائق التطبيق في المستودع ضمن app/src/main/assets-app/doc/ وتُحدَّث مع كل إصدار؛ وللاطلاع على أصل وثائق AutoJs6 التاريخي، راجع docs/upstream/.

* [وثائق التطبيق](https://github.com/JimsZack/systemhelper/tree/master/app/src/main/assets-app/doc)
* [استكشاف الأخطاء وإصلاحها](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md)
* [تجميع وبناء المشروع](#project-compilation-and-build)

******

### سجل الإصدارات

******

# v6.9.2

###### 2026/12/10 - SystemHelper 6.9.2

* `إضافة جديدة` استُبدل رمز روبوت Android الموروث برمز أصلي لـ SystemHelper على شكل درع وعلامة زائد.
* `تحسين` توضح ملفات README المترجمة الفرق بين أدلة المشروع الأصلي وامتداد VSCode الذي تتم صيانته بشكل منفصل, وتشرح أن قوائم مركز الملحقات تشير إلى حزم خارجية, وتوفر خطوات بناء SystemHelper.
* `تحسين` أُرشفت لقطات البروتوكول ذات الإصدارات في docs/upstream-protocol/ مع الاحتفاظ بإشعارات المصدر والترخيص.
* `تحسين` تعديلات على إصدارات بعض التبعيات أو المكتبات المحلية _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v692)_

# v6.9.1

###### 2026/12/10 - SystemHelper 6.9.1

* `إضافة جديدة` تضيف إعدادات Plugin Center خيارا لتفعيل مصدر File Inspector المضمن. الخيار متوقف افتراضيا; عند تفعيله يستخدم التطبيق المضيف التنفيذ المضمن في SystemHelper, وعند إيقافه يبقى مسار الإضافة المستقلة متاحا.
* `تحسين` يصل File Inspector إلى content URI الذي اختاره المستخدم للقراءة فقط, ويستخدم تدفقا محدودا. تم دمج المصدر بموجب MPL-2.0, مع الاحتفاظ بمصدره وإشعاراته في NOTICE.
* `تحسين` تعديلات على إصدارات بعض التبعيات أو المكتبات المحلية _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v691)_

# v6.9.0

###### 2026/12/10 - SystemHelper 6.9.0

* `تلميح` يواصل SystemHelper 6.9.0 الشيفرة المصدرية لـ AutoJs6 6.8.1 بهوية تطبيق مستقلة.
* `إضافة جديدة` أُضيف إلى إعدادات Plugin Center خيار استخدام المصدر المضمّن لـ APK Builder Template. يكون معطّلًا افتراضيًا; عند تفعيله يستخدم المضيف التنفيذ المضمّن في SystemHelper, وعند تعطيله يبقى مسار الإضافة المستقلة كما هو.
* `تصليح` تتضمن ملفات APK الخاصة بإصدار المضيف الآن القالب المضمّن ومخزن مفاتيح التوقيع الافتراضي معًا, ويتحقق CI من وجود الموردين.
* `تحسين` يشترك المضيف ومشروع الإضافة المستقلة في تنفيذ APK Builder; ويسجل جرد المصادر أصول الفهارس وحالة مراجعة كل بند.
* `تحسين` تعديلات على إصدارات بعض التبعيات أو المكتبات المحلية _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v690)_

##### للاطلاع على المزيد من سجل الإصدارات، راجع

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-ar.md)

******

### <a id="project-compilation-and-build"></a>تجميع وبناء المشروع

******

افتح هذا المستودع في Android Studio وثبّت إصدارات Android SDK/NDK المحددة في version.properties. يستخدم GitHub Actions الإصدار JDK 21.

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

توقيع إصدار Release محليًا اختياري، ويُضبط في ملف sign.properties بجذر المستودع وهو مستثنى من Git. من دون هذا الملف تكون إصدارات Release المحلية غير موقعة. لا تضع مفاتيح التوقيع أو كلمات المرور في المستودع.

تشغّل CI الخاصة بـ Android اختبارات التطبيق والوحدات وفحوصات الحزم واختبارات URI/Intent على محاكي API 35. تأكد من نجاح [GitHub Actions](https://github.com/JimsZack/systemhelper/actions) قبل النشر.

******

### المشاركة بالإسهام

******

تعرض قائمة المساهمين هذا المستودع فقط. راجع [GitHub Contributors](https://github.com/JimsZack/systemhelper/graphs/contributors) أو [Pull Requests](https://github.com/JimsZack/systemhelper/pulls).