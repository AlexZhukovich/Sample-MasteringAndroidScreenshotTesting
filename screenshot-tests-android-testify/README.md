# Screenshot Tests Using Android Testify

The module uses [Android Testify](https://ndtp.github.io/android-testify/), a screenshot testing library that captures screenshots on a device or emulator and compares them against baseline images.

> All test cases in this module were verified and executed on:
> - **Phone**: Pixel 4 emulator, API Level 29
> - **Foldable**: Pixel Fold emulator, API Level 34

## Module Dependencies

The following feature modules are included for testing:

- `design-system`
- `feature-action-management`
- `feature-home`
- `feature-settings`
- `feature-statistics`

## Prerequisites

Before running screenshot tests, ensure you:

- Disable animations on the connected device (you can do it in *Developer Options*):
  - Window animation scale: Off
  - Transition animation scale: Off
  - Animator duration scale: Off

## Device-Specific Tests

Tests run on the connected device. A test that should run only on one type of device has one of the annotations from the `screenshot-tests-common` module:

- `@PhoneScreenshotTest`
- `@FoldableScreenshotTest`
- `@TabletScreenshotTest`

Tests without these annotations run on every device type.

The Android Testify tasks (`screenshotRecord` and `screenshotTest`) always run all tests. To skip tests that belong to other devices, run the tests with the `connectedDebugAndroidTest` task and pass the `notAnnotation` argument of the instrumentation runner with a comma-separated list of annotations to exclude:

| Connected device | Value of `notAnnotation`                                 |
|------------------|----------------------------------------------------------|
| Phone            | `com.alexzh.screenshottests.annotation.FoldableScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest` |
| Foldable         | `com.alexzh.screenshottests.annotation.PhoneScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest` |

## Running Visual Tests

### Capture Golden (Reference) Screenshots

To capture and save golden screenshots for all tests, run:

```bash
./gradlew :screenshot-tests-android-testify:screenshotRecord
```

This command will:
1. Build and install the test APK on the connected device
2. Run all screenshot tests
3. Capture screenshots for each test
4. Pull the screenshots from the device using the `./gradlew :screenshot-tests-android-testify:screenshotPull` command
5. Save them as reference images in `screenshot-tests-android-testify/src/androidTest/assets/`

To capture golden screenshots only for the tests of the connected device, run the tests in record mode and pull the screenshots from the device:

**Phone**

```bash
./gradlew :screenshot-tests-android-testify:connectedDebugAndroidTest \
    -Pandroid.testInstrumentationRunnerArguments.notAnnotation=com.alexzh.screenshottests.annotation.FoldableScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest \
    -Pandroid.testInstrumentationRunnerArguments.isRecordMode=true \
    -Pandroid.injected.androidTest.leaveApksInstalledAfterRun=true
./gradlew :screenshot-tests-android-testify:screenshotPull
```

**Foldable**

```bash
./gradlew :screenshot-tests-android-testify:connectedDebugAndroidTest \
    -Pandroid.testInstrumentationRunnerArguments.notAnnotation=com.alexzh.screenshottests.annotation.PhoneScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest \
    -Pandroid.testInstrumentationRunnerArguments.isRecordMode=true \
    -Pandroid.injected.androidTest.leaveApksInstalledAfterRun=true
./gradlew :screenshot-tests-android-testify:screenshotPull
```

- `isRecordMode=true` tells Android Testify to save screenshots instead of comparing them.
- `leaveApksInstalledAfterRun=true` keeps the test APK on the device after the tests. Android Testify stores screenshots in the private folder of the test APK, so they would be deleted together with the APK before the `screenshotPull` command can copy them.

Android Testify saves screenshots of every device to a separate folder:

```
screenshot-tests-android-testify/src/androidTest/assets/screenshots/<api level>-<resolution>@<density>-<locale>/
```

### Verify Screenshots Against Reference

To run all screenshot tests and compare against golden images:

```bash
./gradlew :screenshot-tests-android-testify:screenshotTest
```

To verify only the tests of the connected device, run:

**Phone**

```bash
./gradlew :screenshot-tests-android-testify:connectedDebugAndroidTest \
    -Pandroid.testInstrumentationRunnerArguments.notAnnotation=com.alexzh.screenshottests.annotation.FoldableScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest \
    -Pandroid.injected.androidTest.leaveApksInstalledAfterRun=true
```

**Foldable**

```bash
./gradlew :screenshot-tests-android-testify:connectedDebugAndroidTest \
    -Pandroid.testInstrumentationRunnerArguments.notAnnotation=com.alexzh.screenshottests.annotation.PhoneScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest \
    -Pandroid.injected.androidTest.leaveApksInstalledAfterRun=true
```

When tests fail, pull the screenshots and the report from the device to check the differences:

```bash
./gradlew :screenshot-tests-android-testify:screenshotPull :screenshot-tests-android-testify:reportPull
```

> The `screenshotPull` command replaces the golden screenshots of the failed tests with the screenshots from the device.
