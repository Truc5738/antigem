# AntiGem Lite build (arm64)

This local profile keeps AntiGem's app features intact and reduces the APK's native payload for modern 64-bit ARM phones. It compiles against SDK 36 so GitHub runners do not need the not-yet-published SDK 37 package:

- only packages `arm64-v8a` libraries (the regular build also supports `armeabi-v7a`)
- leaves out the optional Ubuntu chroot bridge
- leaves the optional Network Interceptor engine to its on-demand download path

Build from this repository root with:

```sh
./gradlew :app:assembleRelease -PliteArm64=true -Pchroot=false -Pnetcap=download
```

The APK is produced under `app/build/outputs/apk/release/`. This profile is not for 32-bit ARM devices. It does not remove UI features, and it does not stop future upstream releases from changing. Keep the regular build profile if you need compatibility with older 32-bit phones.

The GitHub workflow `.github/workflows/lite-build.yml` builds the APK on GitHub Actions and uploads it as a seven-day artifact. It uses a separate package ID (`ai.antlite`) so it can install alongside the official app. The workflow creates a one-run signing key, so a later build cannot update this installation; uninstall the old Lite app before installing a later artifact.
