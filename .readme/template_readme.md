<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>SystemHelper</h1>
  <p>
    {{ text_systemhelper_synopsis }}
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

### {{ h3_languages_with_ascii }}

******

{{ p_languages_all_supported_for_readme }}:

{{ placeholder_ul_languages_all_supported }}

******

### {{ h3_introduction }}

******

{{ p_systemhelper_identity }}

{{ p_systemhelper_lineage }}

* [{{ text_upstream_history }}](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [{{ text_upstream_protocol_specs }}](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

******

### {{ h3_functions }}

******

* {{ li_function_ide_features }}
* {{ li_function_accessibility_service_support }}
* {{ li_function_floating_button_quick_actions }}
* {{ li_function_selector_api_support }}
* {{ li_function_layout_analysis_support }}
* {{ li_function_recording_and_playback_support }}
* {{ li_function_screenshot_and_image_matching_support }}
* {{ li_function_e4x_support }}
* {{ li_function_packaging_to_apk_support }}
* {{ li_function_root_features_support }}
* {{ li_function_tasker_plugin_support }}
* {{ li_function_vscode_integration_support }}

{{ text_plugin_native_alignment }}

{{ text_plugin_catalog_source }}

******

### {{ h3_environment }}

******

- {{ li_environment_android_os }}
- {{ li_environment_api_requirement }}

{{ p_environment_apk_choice }}:

- `arm64-v8a`: {{ li_environment_apk_arm64_v8a }}
- `armeabi-v7a`: {{ li_environment_apk_armeabi_v7a }}
- `universal`: {{ li_environment_apk_universal }}

{{ p_environment_apk_unsure }}.

******

### {{ h3_manual }}

******

{{ p_systemhelper_upstream_manual }}

* [{{ li_manual_documentation }}](https://github.com/JimsZack/systemhelper/tree/master/app/src/main/assets-app/doc)
* [{{ li_manual_troubleshooting }}](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md)
* [{{ h3_project_compilation_and_build }}](#project-compilation-and-build)

******

### {{ h3_release_history }}

******

{{ placeholder_latest_three_release_history }}

##### {{ h5_for_more_release_history }}

* {{ placeholder_read_more_in_changelog_md }}

******

### <a id="project-compilation-and-build"></a>{{ h3_project_compilation_and_build }}

******

{{ p_systemhelper_build_prerequisites }}

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

{{ p_systemhelper_build_signing }}

{{ p_systemhelper_build_ci }}

******

### {{ h3_contribution }}

******

{{ p_systemhelper_contribution }}
