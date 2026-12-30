# Cetra Light ｜ 用 Android 關閉或調整 ROG Cetra II RGB 燈效

[**下載 Android 安裝檔**](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/latest/download/Cetra-Light.apk) · [線上試色與關燈教學](https://s102502549.github.io/rog-cetra-ii-rgb-android/zh-tw/) · [版本說明與 SHA-256](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/latest) · [English](README.md) · [十種語言使用指南](GUIDE.md)

[![關掉燈光，繼續聽歌。Cetra Light 讓你直接用 Android 控制 ROG Cetra II 的 RGB 燈效。](docs/assets/cetra-light-zh.png)](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/latest)

房間的燈都關了，耳機還在亮。現在，手機就能把最後兩盞燈關掉。

**Cetra Light** 是專為 **ASUS ROG Cetra II USB-C 有線耳機**設計的免費 Android 燈效控制器。插上耳機，就能用手機關燈、換色、調亮度。全程離線，免電腦、免 Root、免登入，也不用安裝 Armoury Crate。

## ROG Cetra II 在 Android 手機上怎麼關燈？

1. 從 GitHub Releases [下載 Cetra-Light.apk](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/latest/download/Cetra-Light.apk)，開啟檔案並依 Android 提示安裝。若需要允許此來源安裝，完成後可關回原設定。
2. 將有線版 Cetra II 直接接上 USB-C，打開 **Cetra Light**。看到「授權 USB 連線」時按下它，並在系統視窗選擇「允許」。
3. 把「燈效模式」右側開關切到關閉，再按下方的 **「關閉耳機燈光」**。確認左右耳都熄燈。

開關會先改變預覽，最後按一次才會送到耳機。如果下次插入時耳機又亮起來，重新授權後再按關燈即可。

## 想留一點光，也能調到剛好

<img src="docs/assets/app-zh-Hant.jpg" align="right" width="236" alt="Cetra Light 繁中介面，呼吸燈設為藍色 #318CFF，亮度 72%">

搭末班車時，把呼吸燈調成低亮度的深藍。回到桌前，直接輸入和鍵盤一樣的色碼。要睡了，就讓兩耳一起熄燈。

| 模式 | 可以調整的項目 |
| --- | --- |
| 恆亮 | 固定顏色、亮度 |
| 呼吸 | 單色漸亮漸暗 |
| 色彩循環 | 由耳機自動配色與控制亮度 |
| 閃爍 | 單色閃爍，套用前會再次確認 |
| 關燈 | 左右耳同時熄燈 |

打開燈效開關，選「恆亮」，點選色票或輸入六位數 HEX 色碼，調整亮度後按 **「套用燈效」**。兩耳共用同一個燈區。若你或身邊的人對閃光敏感，請避開閃爍模式。

App 會記住上次編輯的設定，開啟或插入耳機時不會自動送出。圖為使用模擬連線狀態的完整介面。

<br clear="both">

## 哪些 Android 手機可以用？

- **手機或平板**須為 Android 5.0 以上，支援 USB Host／OTG，且系統允許存取耳機燈效介面。所有品牌使用同一個 APK。
- **耳機**限 USB-C 有線版 ROG Cetra II，識別碼為 `0B05:195A`，HID 介面 3、替代設定 0。3.5 mm 的 Cetra II Core、第一代 Cetra 和無線系列均不適用。
- **實機紀錄**為使用者已在 Samsung Galaxy S26 Ultra 搭配 1.0 版確認燈效控制有效。1.1.0 沿用相同燈效協定，擴充的系統相容性已通過軟體測試。其他手機及韌體組合仍需更多實測。

Android 5 到 7 或無法正常使用新版 WebView 的裝置，會改用原生簡易介面，提供 RGB 滑桿、模式、亮度和關燈功能。完整介面另有動畫預覽與 HEX 編輯器。App 隨系統語言切換，共支援十種語言。

## 耳機有聲音，為什麼燈光沒反應？

- **未連接或沒有授權視窗**　解鎖手機、移除轉接器或集線器、重新插入。若有 OTG 開關請先打開，再點選連線狀態查看診斷。音訊與燈光使用不同的 USB 介面。
- **型號或介面不符**　查看 USB 診斷資訊，確認型號與介面。App 會在無法辨識時停止傳送。
- **介面忙碌**　關閉其他配件控制程式，拔插耳機後重新授權。
- **已送出但燈色不變**　試試恆亮紅色、亮度 100%。「已送出」表示 Android 完整傳送了 32 位元組，App 無法讀回耳機實際燈色。

[回報成功機型或使用問題](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml) 時，請附上手機型號、Android 與 App 版本，以及兩耳的實際反應。歡迎使用中文。

## 隱私與原始碼

App 不需要網路、麥克風或共用儲存空間權限。耳機內建麥克風，Android 的 USB 授權視窗可能因此提到音訊。Cetra Light 只控制燈效，音量、播放和主動降噪由原有的控制方式操作。

[隱私說明](PRIVACY.md) · [建置、測試和 USB 協定](DEVELOPMENT.md)

[專案摘要](https://s102502549.github.io/rog-cetra-ii-rgb-android/llms.txt) · [機器可讀的相容性與版本資料](https://s102502549.github.io/rog-cetra-ii-rgb-android/app.json) · [純文字問答](https://s102502549.github.io/rog-cetra-ii-rgb-android/llms-full.txt) · [宣傳圖與分享文案](PRESS.md)

本專案由社群獨立開發，與 ASUS 沒有隸屬或代言關係。ASUS、ROG 與 Cetra 商標均屬原權利人。
