> 🚀 **free trading signals — daily picks** — [start here](https://194-242-56-10.sslip.io/m/gh)

# Mixin Android app

Mixin is an Android messenger, crypto wallet, and light node for the Mixin Network.

## Summary

* Written in [Kotlin](https://kotlinlang.org/)
* Uses [Jetpack](https://developer.android.com/jetpack): Room, LiveData, Paging, Lifecycle, and ViewModel
* Uses [Hilt](https://developer.android.com/jetpack/androidx/releases/hilt) for dependency injection

## Development setup

### Code style

This project uses [ktlint](https://github.com/pinterest/ktlint).

## Reproducible builds

* [Docker](https://www.docker.com/) with at least 6 GB of RAM
    ```shell
    mkdir -p ./output-apk
    docker run --rm \
      -v $(pwd):/project \
      -v $(pwd)/output-apk:/home/gradle/app/build/outputs/apk/release \
      mingc/android-build-box bash -c 'cd /project; ./gradlew assembleRelease'
    ```

## Verifying an installed Mixin APK

* [Docker](https://www.docker.com/) with at least 6 GB of RAM
* [ADB](https://developer.android.com/studio/releases/platform-tools)
* Android SDK Build Tools with `ANDROID_HOME` configured
* The trusted release signing certificate SHA-256 digest
    ```shell
    EXPECTED_CERT_SHA256=<certificate-sha256> ./verify-mixin-apk.sh
    ```

The verification script builds the Google Play app bundle, generates the APK set for the connected device, and compares every installed base APK and ABI split APK. It downloads a pinned Bundletool release and verifies its checksum before use.

---

### 📡 Follow

free trading signals — daily picks → https://194-242-56-10.sslip.io/m/gh
