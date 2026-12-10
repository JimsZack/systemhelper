# Android release signing

Version-tag builds (`v*`) are signed with a SystemHelper-owned Android signing key. The workflow fails before building if signing secrets are absent or malformed, removes the temporary key files after the build, and verifies all three release APK signatures before publishing.

## Required repository secrets

Configure these Actions secrets in the `JimsZack/systemhelper` repository:

- `SYSTEMHELPER_SIGNING_KEYSTORE_B64`: base64-encoded Java keystore.
- `SYSTEMHELPER_SIGNING_PROPERTIES_B64`: base64-encoded Java properties file containing `storeFile=sm003.jks`, `keyAlias`, `keyPassword`, and `storePassword`.

The decoded properties file is written to the ignored repository-root `sign.properties`; the decoded keystore is written to the ignored `app/sm003.jks`. Keep the signing key and passwords out of source control and logs. A key must be explicitly owned and authorized for SystemHelper releases; do not assume an upstream key is available for reuse. Back up the release key securely outside the repository and GitHub Actions.

An authorized maintainer can set the secrets from protected local files without putting their contents in shell arguments:

```sh
base64 -w0 /secure/path/systemhelper-release.jks | gh secret set SYSTEMHELPER_SIGNING_KEYSTORE_B64 --repo JimsZack/systemhelper
base64 -w0 /secure/path/systemhelper-sign.properties | gh secret set SYSTEMHELPER_SIGNING_PROPERTIES_B64 --repo JimsZack/systemhelper
```

The properties file must use Unix line endings and set `storeFile=sm003.jks`. Validate the key locally before configuring the secrets. Do not generate a replacement key casually: changing the signing identity prevents Android from treating future builds as updates to existing installations.

## Existing unsigned release

The `v6.9.2` APKs were built without a signing key and are not suitable for installation or upgrade. Adding secrets does not retroactively sign those assets; a new release must be built and verified using the authorized SystemHelper key.
