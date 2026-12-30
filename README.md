# Cetra Light · ROG Cetra II RGB control for Android

[**Download the signed Android APK**](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/latest/download/Cetra-Light.apk) · [Try the color preview](https://s102502549.github.io/rog-cetra-ii-rgb-android/) · [Release notes & SHA-256](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/latest) · [繁體中文](README.zh-TW.md) · [10 languages](GUIDE.md)

[English](https://s102502549.github.io/rog-cetra-ii-rgb-android/) · [繁體中文](https://s102502549.github.io/rog-cetra-ii-rgb-android/zh-tw/) · [简体中文](https://s102502549.github.io/rog-cetra-ii-rgb-android/zh-cn/) · [日本語](https://s102502549.github.io/rog-cetra-ii-rgb-android/ja/) · [한국어](https://s102502549.github.io/rog-cetra-ii-rgb-android/ko/) · [Español](https://s102502549.github.io/rog-cetra-ii-rgb-android/es/) · [Português](https://s102502549.github.io/rog-cetra-ii-rgb-android/pt/) · [Français](https://s102502549.github.io/rog-cetra-ii-rgb-android/fr/) · [Deutsch](https://s102502549.github.io/rog-cetra-ii-rgb-android/de/) · [Bahasa Indonesia](https://s102502549.github.io/rog-cetra-ii-rgb-android/id/)

[![Lights out. Sound on. Cetra Light controls the RGB LEDs on wired ROG Cetra II earbuds from Android.](docs/assets/cetra-light.png)](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/latest)

**Cetra Light** is a free, independent Android app that turns off or changes the RGB lights on **ASUS ROG Cetra II wired USB-C earbuds**. It works offline, directly from your phone. No PC, Armoury Crate, root access or account required.

## How do I turn off ROG Cetra II RGB on Android?

1. [Download Cetra-Light.apk](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/latest/download/Cetra-Light.apk) from GitHub Releases. Open the APK and follow the Android installer. If prompted, allow installs from the app you used to open the file. You can revoke that setting afterward.
2. Plug the wired Cetra II directly into USB-C. Open **Cetra Light**, tap **Allow USB access** if prompted and approve the Android dialog.
3. Switch **Lighting** off, then tap **Turn off lights**. Check both earbuds.

The switch previews your choice. Only the final tap sends it. If the lights return after you unplug the earbuds, reconnect, grant access if needed and tap **Turn off lights** again.

## Midnight blue or complete darkness

<img src="docs/assets/app-en.jpg" align="right" width="236" alt="Cetra Light showing Breathing in blue #318CFF at 72% brightness">

Try a low blue glow for a late train ride. Match your desk lights down to the hex code. Or turn both LEDs off when the room goes dark. The app leaves volume, playback and noise cancellation to your usual controls.

| Effect | What you can change |
| --- | --- |
| Static | Solid color and brightness |
| Breathing | One color that fades in and out |
| Cycle | The earbuds choose the colors and brightness |
| Strobe | One flashing color, with a confirmation step |
| Off | Both earbuds go dark |

**To change color**, switch Lighting on, select Static, choose a swatch or enter a six-digit HEX value, adjust brightness and tap **Apply lighting**. Both earbuds share one lighting zone. Skip Strobe if anyone nearby is sensitive to flashing lights.

The app remembers your last edit. Opening it or plugging in the earbuds never automatically sends a command. The screenshot shows the full interface with a simulated USB connection.

<br clear="both">

## Will it work on my phone?

| Check | Requirement |
| --- | --- |
| Earbuds | **Wired ROG Cetra II USB-C**, USB ID `0B05:195A`, HID interface 3, alternate setting 0 |
| Android | Android 5.0+ (API 21), USB Host / OTG and permission to access the lighting interface |
| Phone brand | Any brand can use the same APK. USB host support and firmware determine compatibility. |
| Other models | Cetra II Core 3.5 mm, first-generation Cetra and Cetra True Wireless models are unsupported. |

**Hardware evidence.** A Samsung Galaxy S26 Ultra owner confirmed lighting control with v1.0 and wired Cetra II. Version 1.1.0 keeps the same lighting protocol. Its broader Android support has been tested in software. Other phone and firmware combinations still need hands-on reports.

Android 5–7 and devices without a working modern WebView get compact native controls with RGB sliders. The full interface adds an animated preview and HEX entry. The app follows your device language. [Read the step-by-step instructions in all 10 languages](GUIDE.md).

## Audio works but the LEDs won't change

- **Offline or no USB prompt** — Unlock the phone, connect directly without a hub, enable OTG if available and open the connection status. Audio can work even when the lighting interface is unavailable.
- **Other model or No HID** — Check the USB ID and interface in **USB diagnostics**. The app stops when it cannot identify the supported hardware.
- **Interface busy** — Close other accessory control apps, reconnect and allow USB access again.
- **Command sent but no visible change** — Try Static red at 100% brightness. “Sent” means Android transferred 32 bytes. The earbuds do not report the resulting color back to the app.

[Report a working phone or a problem](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml). Include the phone model, Android and app versions, and what happened on both earbuds. All languages are welcome.

## Trust and source

The APK requests no network, shared storage or microphone permission. Android may mention audio in its USB prompt because the headset includes a microphone. Cetra Light only writes to the lighting interface. [Privacy details](PRIVACY.md) · [Build instructions, tests & USB protocol](DEVELOPMENT.md)

[Project summary](https://s102502549.github.io/rog-cetra-ii-rgb-android/llms.txt) · [Machine-readable compatibility & downloads](https://s102502549.github.io/rog-cetra-ii-rgb-android/app.json) · [Questions and answers in plain text](https://s102502549.github.io/rog-cetra-ii-rgb-android/llms-full.txt) · [Media kit](PRESS.md)

This community project is independent of ASUS. ASUS, ROG and Cetra are trademarks of their respective owner.
