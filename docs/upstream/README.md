# Upstream materials

This directory keeps reference snapshots from the upstream-based project separate
from the downstream application identity and ongoing work.

The protocol specifications are copied unchanged from `docs/dev/` into
[`protocols/`](protocols/). Keep their original notices and attribution intact.
The copies are archival; update the working specifications under `docs/dev/`
when maintaining protocol behavior.

The application continues to use the original internal Java/Kotlin namespace and
protocol identifiers where they are part of compatibility contracts. Its Android
application ID is `com.securitycenter.systemhelper`.

The repository contains one installable plugin implementation,
`plugins/apk-builder-template-impl`, as a shared Android library. Both the host
application and the standalone plugin project
`plugins/apk-builder-template` consume it. The standalone distribution remains
a separate APK; the host can use the same implementation in its dedicated
`:apkBuilderTemplate` process. Other catalog entries are external plugin
packages and are not source projects in this repository.

## Plugin Center sources

The Plugin Center gets official entries from the generated
`plugins.official.generated.json` index in
`SuperMonster003/AutoJs6-Official-Plugins-Index`, and third-party entries from
`plugins.generated.json` in `SuperMonster003/Auto.js-SDK-Plugins-Garage`.
`PluginInstallWizardCatalog` supplies local categories and install profiles; it
does not contain plugin implementations. The `plugin-api` modules likewise
define contracts, not implementations. `PluginInProcessCatalog` identifies
packages whose code is loaded into the host process, but those packages are
still separately distributed plugins.

The index snapshot inspected on 2026-12-09 listed 86 official packages, each
with a linked GitHub repository, and 7 third-party packages. The third-party
garage stores APKs and metadata for those entries; its package directories do
not contain Kotlin, Java, native C/C++, or Gradle implementation sources. Index
metadata and APK hashes are not substitutes for reviewing and locally building
the corresponding source. A machine-readable package/source snapshot, pinned by
index blob hashes and with per-entry localization status, is kept in
[`docs/plugins/source-inventory.json`](../plugins/source-inventory.json).

`plugins/apk-builder-template-impl` is the only complete plugin implementation
currently available locally. Its AIDL service provides template delivery, APK
build sessions, and keystore operations; the host can opt into it in the
dedicated `:apkBuilderTemplate` process while the standalone plugin remains
supported. The remaining packages need individual source, license, dependency,
and ABI reviews before they can be embedded; the index alone is not sufficient
evidence to vendor them.

See the repository [`LICENSE`](../../LICENSE) for license terms.
