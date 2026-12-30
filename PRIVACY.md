# Cetra Light privacy

**Cetra Light 1.1.0 works offline.** The APK has no internet, microphone, camera, location or shared storage permission. It contains no analytics, advertising or crash reporting service. No account is required.

## What stays on your device

- The app remembers your last lighting choice, color, brightness and on/off switch locally. Android app data clearing removes the saved settings. The compact and full interfaces have separate local settings.
- While open, the app checks the Android USB device list for the wired ROG Cetra II. Android may mention audio in its USB dialog because the earbuds include a microphone. The app asks for device access to write lighting commands through the HID interface. It never reads audio or changes ANC.
- Only an explicit tap on the final action sends lighting. The app releases the HID interface immediately after the transfer. The operating system controls USB access and may ask you again after unplugging.

## What you can choose to share

**Copy diagnostics** puts a text report on the clipboard. It can contain the app version, Android API level, USB vendor and product IDs for attached ASUS devices, interface numbers, classes, endpoint counts and connection and transfer results. It omits serial numbers and audio. Review the text before posting it. GitHub issues are public.

Visiting the project website or downloading an APK uses your browser and GitHub hosting. See the [GitHub Privacy Statement](https://docs.github.com/en/site-policy/privacy-policies/github-general-privacy-statement). The project site uses local assets and includes no analytics scripts.

## 隱私說明

Cetra Light 1.1.0 在本機運作，沒有網路、麥克風、定位、相機或共用儲存空間權限，無帳號、廣告或追蹤服務。App 只在你按下最後的套用或關燈按鈕後，透過耳機的 USB HID 介面傳送燈效，不讀取音訊。上次編輯的設定會保存在手機上，清除應用程式資料即可移除。

「複製診斷資訊」會把版本、已連接的 ASUS 裝置識別碼、USB 介面和傳送狀態放到剪貼簿，不包含序號。App 不會主動上傳資料。GitHub 議題是公開的，請先檢查再貼上。
