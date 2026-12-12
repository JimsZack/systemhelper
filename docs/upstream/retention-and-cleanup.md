# Upstream retention and cleanup inventory

This checklist records which inherited identifiers are intentional compatibility
surfaces and which project-facing material should be replaced as SystemHelper
continues to separate its identity and implementation.

## Current state

| Area | Observed state | Decision |
| --- | --- | --- |
| Gradle root project | `SystemHelper` | Keep |
| Installed application ID | `com.securitycenter.systemhelper` | Keep; verify it in packaged artifacts |
| Android app label | `SystemHelper` | Keep |
| Launcher icon | Original SystemHelper shield-and-plus vector assets | Keep; remove inherited AutoJs6 artwork |
| Android namespace | `com.securitycenter.systemhelper` | Migrated; generated `R`/`BuildConfig` imports, manifests, and test fixtures now use the SystemHelper namespace |
| Java/Kotlin package names | Primarily `org.autojs.autojs` | Retain temporarily; move functionality behind module APIs before package migration |
| Plugin AIDL and protocol identifiers | Existing upstream-compatible contracts | Preserve until a versioned compatibility plan and conformance tests permit changes |
| Signing input | Root `sign.properties`, ignored by Git | Keep secret material out of source; confirm signing-key ownership and upgrade continuity outside this document |
| Gradle modules | Separate `plugin-api`, `plugins`, and test-app projects exist; the main app still owns broad legacy packages | Keep existing module boundaries; extract one cohesive capability at a time |
| Device identity | `deviceid` package migrated to `org.autojs.autojs.manager.deviceid` (provider, Android ID reader, unit test, manifest entry, inrt allowlist) | First `manager` module extraction; pattern established for capability-by-capability moves |

## Preserve

- The repository license, source-file copyright notices, and each vendored
  component's license and provenance notice.
- Versioned protocol snapshots in [`../upstream-protocol/`](../upstream-protocol/),
  without silently rewriting the archived copies.
- Protocol and plugin identifiers used by installed plugins, AIDL services,
  manifests, settings transfers, or other compatibility consumers.
- The source and license inventory for Plugin Center entries in
  [`../plugins/source-inventory.json`](../plugins/source-inventory.json).
- Upstream history where it explains source lineage; identify it as history or
  attribution rather than presenting it as SystemHelper's current identity.

## Clean or migrate

- Replace inherited logos, release badges, issue links, and introductory copy in
  the generated README with SystemHelper-owned project information.
- Keep upstream lineage explicit and link to the archived source/protocol notes;
  do not imply that inherited code was newly authored.
- Avoid broad package-name substitutions. Migrate classes only alongside their
  manifest entries, resource references, AIDL consumers, tests, and compatibility
  documentation.
- Review signing ownership separately. Do not rotate a release key without
  confirming how existing installations will receive updates.
- Keep third-party Plugin Center entries external unless their implementation,
  license, dependencies, and runtime behavior have been reviewed and vendored.

## Checkpoint order

1. Keep this inventory and the protocol archive current with each migration.
2. Make SystemHelper the primary identity in generated, localized project
   documentation while retaining required upstream attribution.
3. Extract cohesive runtime capabilities behind stable local module contracts.
4. Migrate internal namespaces only after the relevant extraction and
   compatibility tests are in place.
5. Verify the packaged application ID, install/launch path, protocol
   compatibility, targeted tests, and release artifacts in CI.
