# Building and testing Cetra Light

The Android app uses Java, Android USB Host and a locally bundled WebView. On Android 5–7, or if WebView cannot initialize, a native Android controller provides RGB sliders, effect selection, power, brightness and USB diagnostics. All ten translations live in [assets/locales](app/src/main/assets/locales).

## Build

Use JDK 17 or 21, Android SDK Platform 36 and Build Tools 36.0.0. Set `ANDROID_HOME` or open the root directory in Android Studio. Windows users can run `gradlew.bat`.

```sh
./gradlew testDebugUnitTest lintDebug assembleDebug
```

First build downloads the Gradle distribution, dependencies and Robolectric platform images. Find the debug APK under `app/build/outputs/apk/debug/`. Use `./gradlew assembleRelease` for an unsigned release. Sign your own build with your own key. Android requires matching signing certificates for an in-place upgrade.

## Tests

- [JVM tests](app/src/test/java/tw/cetralight) check report encoding, modes, color order, brightness, USB selection, permission state, short writes and cleanup. Robolectric exercises the native screens on API 23 and 25 and the WebView lifecycle on API 26, 30, 32, 33 and 36.
- [Playwright checks](tests/ui.cjs) simulate the Android bridge and verify all ten languages, portrait and landscape layouts, color edits, light control, permission handling, disconnects and strobe confirmation. Use a local Chromium path via `CHROMIUM` if needed.

```sh
npm install --no-save --package-lock=false playwright
npx playwright install chromium
node tests/ui.cjs
```

Neither test suite talks to physical earbuds. For a hardware check, put the earbuds on a desk, grant USB access, apply solid red, green and blue individually, then turn lighting off. Observe both earpieces. Disconnect and reconnect to check permission recovery. Record the app version, Android version, model and observed effects in a [compatibility report](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml).

## USB behavior

[CetraUsb](app/src/main/java/tw/cetralight/CetraUsb.java) accepts one USB device with VID:PID `0B05:195A` and HID interface 3, alternate setting 0. Android handles device permission. The app claims that interface, sends one 32-byte HID output report, releases it and closes the connection. USB audio interfaces stay outside the transaction.

[CetraProtocol](app/src/main/java/tw/cetralight/CetraProtocol.java) uses HID SET_REPORT (`21 09 02CC 0003`). The payload begins `CC 51 28 00 00 mode animated 00 FF 00 R G B` followed by zeros. Modes 1 to 4 are Static, Breathing, Strobe and Cycle. Only Static has the animated byte cleared. Off sends static black. Cycle leaves color to the firmware. Other effects use RGB channels scaled by brightness. A full write confirms transport only. The app has no hardware color readback.

## References and credits

- [ASUS ROG Cetra II product page](https://rog.asus.com/headsets-audio/in-ear-headphone/rog-cetra-ii-model/) lists the lighting effects.
- Device and report behavior was checked against the Cetra II support in [ASUS ROG Phone 5 system update](https://www.asus.com/supportonly/rog%20phone%205%20(zs673ks)/helpdesk_bios/) 33.0210.0210.200. No ASUS software or firmware is bundled.
- [Android USB host documentation](https://developer.android.com/develop/connectivity/usb/host).
- Chakra Petch by The Chakra Petch Project Authors is distributed under the [SIL Open Font License 1.1](app/src/main/assets/OFL.txt).
- ASUS, ROG and Cetra are trademarks of their respective owner. This independent project has no ASUS affiliation or endorsement.
