# Screenshot Tests Using Dropshots

The module uses [Dropshots](https://github.com/dropbox/dropshots), a screenshot testing library that captures screenshots and compares them against baseline images on a device or emulator.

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

## Device-Specific Tests

Tests run on the connected device. A test that should run only on one type of device has one of the annotations from the `screenshot-tests-common` module:

- `@PhoneScreenshotTest`
- `@FoldableScreenshotTest`
- `@TabletScreenshotTest`

Tests without these annotations run on every device.

To skip tests that belong to other devices, pass the `notAnnotation` argument of the instrumentation runner with a comma-separated list of annotations to exclude:

| Connected device | Value of `notAnnotation`                                 |
|------------------|----------------------------------------------------------|
| Phone            | `com.alexzh.screenshottests.annotation.FoldableScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest` |
| Foldable         | `com.alexzh.screenshottests.annotation.PhoneScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest` |

## Running Visual Tests

### Capture Golden (Reference) Screenshots

To capture and save golden screenshots for all tests, run:

```bash
./gradlew :screenshot-tests-dropshots:recordDebugAndroidTestScreenshots
```

To capture golden screenshots only for the tests of the connected device, run:

**Phone**

```bash
./gradlew :screenshot-tests-dropshots:recordDebugAndroidTestScreenshots \
    -Pandroid.testInstrumentationRunnerArguments.notAnnotation=com.alexzh.screenshottests.annotation.FoldableScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest
```

**Foldable**

```bash
./gradlew :screenshot-tests-dropshots:recordDebugAndroidTestScreenshots \
    -Pandroid.testInstrumentationRunnerArguments.notAnnotation=com.alexzh.screenshottests.annotation.PhoneScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest
```

The screenshots will be saved to:

```
screenshot-tests-dropshots/src/androidTest/screenshots/
```

Screenshots from all devices are saved to the same folder. Tests that run on more than one device add the device configuration to the screenshot name (see `deviceConfigSuffix()` in the `screenshot-tests-common` module).

### Verify Screenshots Against Reference

To run all screenshot tests and compare against golden images:

```bash
./gradlew :screenshot-tests-dropshots:connectedDebugAndroidTest
```

To verify only the tests of the connected device, run:

**Phone**

```bash
./gradlew :screenshot-tests-dropshots:connectedDebugAndroidTest \
    -Pandroid.testInstrumentationRunnerArguments.notAnnotation=com.alexzh.screenshottests.annotation.FoldableScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest
```

**Foldable**

```bash
./gradlew :screenshot-tests-dropshots:connectedDebugAndroidTest \
    -Pandroid.testInstrumentationRunnerArguments.notAnnotation=com.alexzh.screenshottests.annotation.PhoneScreenshotTest,com.alexzh.screenshottests.annotation.TabletScreenshotTest
```
