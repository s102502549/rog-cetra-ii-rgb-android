# ROG Cetra II on Android · Setup in 10 languages

[English](#en) · [繁體中文](#zh-hant) · [简体中文](#zh-hans) · [日本語](#ja) · [한국어](#ko) · [Español](#es) · [Português](#pt) · [Français](#fr) · [Deutsch](#de) · [Bahasa Indonesia](#id)

[Cetra-Light.apk](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/Cetra-Light.apk) · [SHA-256](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/SHA256SUMS) · [GitHub Releases](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/latest)

<a id="en"></a>

## How to turn off ROG Cetra II lights on Android

Cetra Light is a free Android app that turns off the RGB lights on wired ASUS ROG Cetra II USB-C earbuds or sets a color you choose. No PC, root or Armoury Crate required.

**[Download APK](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/Cetra-Light.apk)**

1. **Install Cetra Light** Download the signed APK from GitHub Releases. Open the file and follow the Android installer. If prompted, allow this installation source. You can turn that permission off afterward.
2. **Connect over USB-C** Plug the wired earbuds directly into your phone. Open Cetra Light, tap “Allow USB access” if prompted and approve the Android dialog.
3. **Make the room dark** Switch Lighting off, then tap “Turn off lights”. The switch changes the preview. The final tap sends the command to both earbuds.

Want a softer glow? Turn Lighting back on, pick Breathing and set blue #318CFF to 25% brightness. Tap “Apply lighting”. Try Static for solid color or Cycle for the earbuds’ own palette. Avoid Strobe if sensitive to flashing.

### Compatibility

Wired ASUS ROG Cetra II USB-C only. USB ID 0B05:195A, HID interface 3. Cetra II Core 3.5 mm and wireless models are incompatible.

Android 5.0+ with USB Host / OTG and access to the lighting interface. Any phone brand can use the same APK. Android 5–7 uses compact RGB controls.

An owner confirmed v1.0 on a Samsung Galaxy S26 Ultra. Version 1.1.0 retains that USB protocol and adds software tests across seven Android API levels. Other phones need hardware reports.

### Questions about Cetra II RGB

**Is there an Android app that can turn off the ROG Cetra II lights?**

Yes. Cetra Light is a free third-party Android app that turns off both RGB LEDs on the wired ASUS ROG Cetra II USB-C. Install the APK from GitHub Releases, allow USB access, switch Lighting off and tap “Turn off lights”. The 3.5 mm Cetra II Core and wireless models are incompatible.

v1.1.0 · [Release](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/tag/v1.1.0) · [Lighting code](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/main/java/tw/cetralight/CetraProtocol.java#L19-L38) · [Test](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/test/java/tw/cetralight/CetraProtocolTest.java#L24-L35)

**Can I change RGB without Armoury Crate?**

Yes. The Android app sends lighting commands directly over USB. Choose Static, pick a color and tap Apply lighting. Both earpieces share one lighting zone.

**Why does audio work when the lights don’t?**

Android handles audio and lighting on different USB interfaces. Unlock the phone, enable OTG if available, remove hubs, reconnect and allow USB access. Tap the status in Cetra Light to inspect USB diagnostics.

**Will the LEDs stay off after unplugging?**

The app remembers your preference. The earbuds may reset when disconnected. Reconnect, grant USB access if needed and tap Turn off lights again. Nothing is sent automatically.

**Does it change ANC or use my microphone?**

Cetra Light sends lighting commands only. It requests no internet or microphone permission. Android can mention audio in its USB prompt because the headset has a microphone.

**Which file should I install?**

Choose Cetra-Light.apk under the GitHub release assets. SHA256SUMS contains the checksum. Source archives are for developers.

[Report a device](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml) · [Privacy](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/main/PRIVACY.md)

Independent community app. ASUS, ROG and Cetra are trademarks of their respective owner. No ASUS affiliation.

<a id="zh-hant"></a>

## ROG Cetra II 在 Android 手機上怎麼關燈？

Cetra Light 是免費的 Android App，能關閉 ASUS ROG Cetra II USB-C 有線耳機的 RGB 燈光，也能換色、調亮度。全程離線，免電腦、免 Root。

**[免費下載 APK](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/Cetra-Light.apk)**

1. **安裝 Cetra Light** 從 GitHub Releases 下載已簽署的 APK，點開檔案並依 Android 提示安裝。若系統要求允許此來源安裝，完成後可關回原設定。
2. **接上 USB-C 耳機** 將有線版 Cetra II 直接插入手機，開啟 Cetra Light。若出現「授權 USB 連線」，按下後在 Android 視窗選「允許」。
3. **關掉最後兩盞燈** 將「燈效模式」右側開關切到關閉，預覽就會變暗。再按下方的「關閉耳機燈光」，兩耳才會收到關燈指令。

想留一點光？重新打開燈效，選「呼吸」，把藍色 #318CFF 的亮度降到 25%，再按「套用燈效」。也能選恆亮或色彩循環。若對閃光敏感，請避開閃爍模式。

### 相容性

限 ASUS ROG Cetra II USB-C 有線版，識別碼 0B05:195A、HID 介面 3。3.5 mm 的 Cetra II Core 與無線版無法使用。

Android 5.0 以上，須具備 USB Host／OTG，且能授權存取燈效介面。所有品牌共用同一個 APK。Android 5 到 7 使用原生 RGB 簡易介面。

使用者已在 Samsung Galaxy S26 Ultra 實測 1.0 版可控制燈效。1.1.0 沿用同一套 USB 協定，並通過七個 Android API 版本的軟體測試。其他機型仍待實測。

### 關於 Cetra II 的燈效

**有沒有 Android App 可以關閉 ROG Cetra II 的 RGB 燈光？**

有。Cetra Light 是免費的第三方 Android App，可以同時關掉 ASUS ROG Cetra II USB-C 有線版左右耳的燈。從 GitHub Releases 安裝 APK，允許 USB 存取，關閉「燈效模式」後再按「關閉耳機燈光」。3.5 mm 的 Cetra II Core 和無線版不適用。

v1.1.0 · [版本說明](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/tag/v1.1.0) · [關燈程式碼](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/main/java/tw/cetralight/CetraProtocol.java#L19-L38) · [測試案例](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/test/java/tw/cetralight/CetraProtocolTest.java#L24-L35)

**不用 Armoury Crate 也能換色嗎？**

可以。Cetra Light 透過 USB 直接傳送燈效。打開開關後選「恆亮」，挑選顏色並按「套用燈效」。左右耳共用一個燈區。

**耳機有聲音，為什麼燈沒反應？**

音訊和燈光走不同的 USB 介面。先解鎖手機，若有 OTG 選項請打開。移除集線器、重插並允許 USB 存取，再點連線狀態查看診斷資訊。

**拔掉耳機後還會記得關燈嗎？**

App 會記住上次編輯的設定，耳機重新插上則可能恢復預設燈效。請視需要重新授權並再按「關閉耳機燈光」。App 不會自動送出指令。

**會調整降噪或使用麥克風嗎？**

只控制燈光，無需麥克風和網路權限。耳機內建麥克風，因此 Android 的 USB 授權視窗可能會提到音訊。

**GitHub 上要下載哪個檔案？**

在版本頁面的 Assets 選 Cetra-Light.apk。SHA256SUMS 是檔案校驗值，Source code 是提供給開發者的原始碼。

[回報相容性](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml) · [隱私說明](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/main/PRIVACY.md)

社群獨立開發，與 ASUS 無隸屬關係。ASUS、ROG 與 Cetra 商標屬原權利人。

<a id="zh-hans"></a>

## 安卓手机怎么关闭 ROG Cetra II 耳机灯光？

用安卓手机直接关闭华硕 ROG Cetra II USB-C 有线耳机的 RGB 灯光，或自定义颜色和亮度。Cetra Light 离线运行，无需电脑、Root 或 Armoury Crate。

**[免费下载 APK](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/Cetra-Light.apk)**

1. **安装 Cetra Light** 从 GitHub Releases 下载已签名的 APK。打开文件并按系统提示安装。如需允许此来源安装应用，安装后可以关闭这项权限。
2. **连接 USB-C 耳机** 将有线版耳机直接插入手机。打开 Cetra Light，点击“允许 USB 访问”，然后在系统弹窗中选择允许。
3. **关掉两侧灯光** 关闭“灯效模式”旁的开关，预览会变暗。再点击“关闭耳机灯光”，将指令发送到耳机。

想留一点柔和的光？打开灯效，选择呼吸，设置蓝色 #318CFF 和 25% 亮度，点击“应用灯效”。也可以选择常亮或色彩循环。对闪光敏感时请避免闪烁模式。

### 兼容性

仅支持 ROG Cetra II USB-C 有线版，USB ID 0B05:195A，HID 接口 3。不支持 Cetra II Core 3.5 mm 和无线版。

Android 5.0 及以上，支持 USB Host / OTG 且允许访问灯效接口。所有品牌共用一个 APK。Android 5 至 7 使用简洁的原生 RGB 控件。

已有用户在三星 Galaxy S26 Ultra 上实测 1.0 版有效。1.1.0 沿用相同的 USB 协议，通过了七个 Android API 级别的软件测试。其他机型仍需实测。

### 灯效常见问题

**有没有安卓 App 能关闭 ROG Cetra II 的 RGB 灯光？**

有。Cetra Light 是一款免费的第三方安卓应用，可以同时关闭华硕 ROG Cetra II USB-C 有线版两侧的灯光。从 GitHub Releases 安装 APK，允许 USB 访问，关闭“灯效模式”后点击“关闭耳机灯光”。3.5 mm 的 Cetra II Core 和无线版不适用。

v1.1.0 · [版本说明](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/tag/v1.1.0) · [关灯代码](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/main/java/tw/cetralight/CetraProtocol.java#L19-L38) · [测试用例](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/test/java/tw/cetralight/CetraProtocolTest.java#L24-L35)

**为什么有声音却调不了灯？**

音频和灯光使用不同的 USB 接口。解锁手机，如有 OTG 开关请先打开。移除扩展坞，重新连接并授权，在连接状态中查看 USB 诊断信息。

**重新连接后灯光又亮了怎么办？**

应用会记住设置，但耳机可能重置。重新连接后按需授权，再点击“关闭耳机灯光”。应用不会自动发送指令。

**应用需要麦克风权限吗？**

不需要。应用仅控制灯光，不访问麦克风或网络，也不会调整音量和降噪。

[反馈兼容性](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml) · [隐私说明](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/main/PRIVACY.md)

本应用由社区独立开发，与华硕无隶属关系。ASUS、ROG 和 Cetra 商标归原权利人所有。

<a id="ja"></a>

## Android で ROG Cetra II のライトを消すには？

有線の ASUS ROG Cetra II USB-C のライトを消したり、好きな色に変えたり。Cetra Light なら Android だけで操作できます。PC、root 化、Armoury Crate は不要です。

**[APK をダウンロード](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/Cetra-Light.apk)**

1. **Cetra Light をインストール** GitHub Releases から署名済み APK をダウンロードし、開いて画面の案内に従います。提供元の許可が必要な場合は、インストール後に元に戻せます。
2. **USB-C で接続** イヤホンをスマートフォンに直接つなぎます。アプリで「USB アクセスを許可」をタップし、Android の確認画面で許可します。
3. **左右のライトを消す** 「ライト効果」のスイッチをオフにするとプレビューが暗くなります。最後に「消灯する」をタップするとイヤホンに反映されます。

少しだけ光を残すなら、スイッチをオンにして青 #318CFF と明るさ 25% を選び、「ライト効果を適用」をタップ。色の自動切り替えもできます。光に敏感な方は点滅を避けてください。

### 対応環境

有線の ROG Cetra II USB-C 専用です。USB ID は 0B05:195A、HID インターフェースは 3 です。Cetra II Core 3.5 mm とワイヤレス版は対象外です。

Android 5.0 以上で USB Host / OTG に対応し、ライト用の USB インターフェースにアクセスできる端末。メーカーは問いません。Android 5〜7 では簡易画面を使用します。

Galaxy S26 Ultra で v1.0 の動作報告があります。v1.1.0 は同じ USB 通信方式で、7 種類の Android API レベルでソフトウェアテストを実施しました。他の端末は実機確認が必要です。

### ライトのトラブル

**ROG Cetra II の LED を消せる Android アプリはありますか？**

はい。無料の非公式 Android アプリ Cetra Light で、有線 USB-C 版 ROG Cetra II の左右の LED を消せます。GitHub Releases から APK をインストールし、USB アクセスを許可します。「ライト効果」をオフにして「消灯する」をタップしてください。Cetra II Core とワイヤレス版は対象外です。

v1.1.0 · [リリース](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/tag/v1.1.0) · [消灯処理のコード](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/main/java/tw/cetralight/CetraProtocol.java#L19-L38) · [テスト](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/test/java/tw/cetralight/CetraProtocolTest.java#L24-L35)

**音は出るのに色が変わりません。**

音声とライトは別の USB インターフェースを使います。端末のロックを解除し、OTG 設定があればオンにします。ハブを外し、再接続して USB アクセスを許可してください。

**挿し直すとライトが戻るのはなぜですか？**

アプリは設定を保存しますが、イヤホン側はリセットされる場合があります。再接続後、必要に応じて USB アクセスを許可し、もう一度「消灯する」をタップします。

**マイクや通信の権限は必要ですか？**

どちらも不要です。アプリはオフラインでライトだけを操作します。音量やノイズキャンセリングの設定は変更しません。

[動作を報告する](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml) · [プライバシー](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/main/PRIVACY.md)

ASUS とは独立した非公式アプリです。ASUS、ROG、Cetra は各権利者の商標です。

<a id="ko"></a>

## 안드로이드에서 ROG Cetra II 조명을 끄려면?

안드로이드에서 ASUS ROG Cetra II USB-C 유선 이어폰의 RGB 조명을 끄거나 색상을 바꾸세요. Cetra Light는 PC, 루팅, Armoury Crate 없이 오프라인으로 작동합니다.

**[APK 다운로드](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/Cetra-Light.apk)**

1. **Cetra Light 설치** GitHub Releases에서 서명된 APK를 받아 열고 안내에 따라 설치하세요. 이 출처에서 설치를 허용했다면 설치 후 다시 해제할 수 있습니다.
2. **USB-C로 연결** 유선 이어폰을 휴대폰에 직접 연결하세요. 앱을 열고 ‘USB 접근 허용’을 누른 뒤 안드로이드 창에서 허용하세요.
3. **양쪽 조명 끄기** ‘조명 효과’ 스위치를 끄면 미리 보기가 어두워집니다. 마지막으로 ‘조명 끄기’를 눌러 이어폰에 적용하세요.

은은한 빛을 원한다면 스위치를 켜고 파란색 #318CFF에 밝기 25%를 설정한 뒤 ‘조명 적용’을 누르세요. 색상을 자동으로 순환할 수도 있습니다. 빛에 민감한 분은 점멸 효과를 피하세요.

### 호환성

ROG Cetra II USB-C 유선 모델 전용입니다. USB ID 0B05:195A, HID 인터페이스 3이 필요합니다. Cetra II Core 3.5 mm와 무선 모델은 지원하지 않습니다.

Android 5.0 이상, USB Host / OTG 및 조명 인터페이스 접근 권한이 필요합니다. 제조사 제한은 없습니다. Android 5~7은 간편 화면을 사용합니다.

Galaxy S26 Ultra 사용자가 v1.0의 작동을 확인했습니다. v1.1.0은 동일한 USB 프로토콜로 7개 Android API 수준에서 소프트웨어 테스트를 거쳤습니다. 다른 기기는 실물 확인이 필요합니다.

### 조명 문제 해결

**ROG Cetra II LED를 끌 수 있는 안드로이드 앱이 있나요?**

네. 무료 비공식 앱인 Cetra Light로 ROG Cetra II USB-C 유선 모델의 양쪽 LED를 끌 수 있습니다. GitHub Releases에서 APK를 설치하고 USB 접근을 허용하세요. ‘조명 효과’를 끈 뒤 ‘조명 끄기’를 누르세요. Cetra II Core와 무선 모델은 지원하지 않습니다.

v1.1.0 · [출시 정보](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/tag/v1.1.0) · [조명 제어 코드](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/main/java/tw/cetralight/CetraProtocol.java#L19-L38) · [테스트](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/test/java/tw/cetralight/CetraProtocolTest.java#L24-L35)

**소리는 나는데 조명이 바뀌지 않아요.**

오디오와 조명은 서로 다른 USB 인터페이스를 사용합니다. 잠금을 해제하고 OTG 옵션이 있다면 켜세요. 허브 없이 다시 연결하고 USB 접근을 허용하세요.

**다시 연결하면 조명이 켜져요.**

앱은 설정을 기억하지만 이어폰 설정은 초기화될 수 있습니다. 다시 연결하고 필요하면 USB 접근을 허용한 후 ‘조명 끄기’를 누르세요.

**마이크 권한이 필요한가요?**

아니요. 앱은 조명만 제어하며 인터넷이나 마이크 권한을 요청하지 않습니다.

[기기 호환성 제보](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml) · [개인정보](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/main/PRIVACY.md)

ASUS와 제휴하지 않은 독립 앱입니다. ASUS, ROG 및 Cetra 상표는 각 소유자에게 있습니다.

<a id="es"></a>

## Cómo apagar los LED de los ROG Cetra II en Android

Apaga las luces RGB de tus ASUS ROG Cetra II con cable USB-C o elige otro color desde Android. Cetra Light funciona sin conexión, PC, root ni Armoury Crate.

**[Descargar APK](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/Cetra-Light.apk)**

1. **Instala Cetra Light** Descarga el APK firmado desde GitHub Releases. Ábrelo y sigue las instrucciones de Android. Si autorizas la instalación desde esta fuente, puedes revocar el permiso al terminar.
2. **Conecta los auriculares** Enchúfalos directamente al puerto USB-C. Abre Cetra Light, pulsa «Permitir acceso USB» si aparece la opción y acepta el aviso de Android.
3. **Apaga ambas luces** Desactiva el interruptor de Iluminación para ver el cambio en pantalla. Pulsa «Apagar luces» para aplicarlo a los dos auriculares.

¿Prefieres una luz tenue? Activa la iluminación, elige el azul #318CFF, baja el brillo al 25 % y pulsa «Aplicar efecto». En modo Ciclo los colores cambian solos. Evita Destello si eres sensible a las luces intermitentes.

### Compatibilidad

Solo ROG Cetra II con cable USB-C, ID 0B05:195A e interfaz HID 3. Se excluyen los Cetra II Core de 3,5 mm y los modelos inalámbricos.

Android 5.0 o posterior con USB Host / OTG y acceso a la interfaz de iluminación. El APK sirve para cualquier marca. Android 5 a 7 usa controles simplificados.

Un usuario confirmó la versión 1.0 en un Galaxy S26 Ultra. La versión 1.1.0 conserva el protocolo USB y pasó pruebas de software en siete niveles de API de Android. Faltan pruebas físicas en otros equipos.

### Dudas sobre la iluminación

**¿Hay alguna app de Android para apagar los LED de los ROG Cetra II?**

Sí. Cetra Light es una app independiente y gratuita que apaga los LED de ambos auriculares ROG Cetra II con cable USB-C. Instala el APK de GitHub Releases, permite el acceso USB, desactiva Iluminación y pulsa «Apagar luces». Los Cetra II Core y los modelos inalámbricos quedan fuera de su alcance.

v1.1.0 · [Versión](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/tag/v1.1.0) · [Código de apagado](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/main/java/tw/cetralight/CetraProtocol.java#L19-L38) · [Prueba](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/test/java/tw/cetralight/CetraProtocolTest.java#L24-L35)

**¿Por qué tengo sonido pero no cambia el color?**

El audio y las luces usan interfaces USB diferentes. Desbloquea el móvil, activa OTG si está disponible y vuelve a conectar los auriculares sin adaptadores. Autoriza el acceso USB.

**¿Por qué vuelven a encenderse al reconectar?**

La aplicación guarda tu elección, pero los auriculares pueden restablecerse. Si ocurre, vuelve a conceder acceso USB cuando se solicite y pulsa «Apagar luces».

**¿Se necesita permiso para el micrófono?**

No. La aplicación solo controla la iluminación y funciona sin acceso a internet ni al micrófono.

[Informar sobre un dispositivo](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml) · [Privacidad](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/main/PRIVACY.md)

Aplicación independiente sin afiliación con ASUS. ASUS, ROG y Cetra son marcas de sus respectivos titulares.

<a id="pt"></a>

## Como desligar as luzes do ROG Cetra II no Android

Apague os LEDs do ASUS ROG Cetra II com fio USB-C ou escolha uma cor pelo Android. O Cetra Light funciona offline, sem PC, root ou Armoury Crate.

**[Baixar APK](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/Cetra-Light.apk)**

1. **Instale o Cetra Light** Baixe o APK assinado no GitHub Releases. Abra o arquivo e siga as instruções do Android. Se precisar liberar a instalação por essa fonte, você pode revogar a permissão depois.
2. **Conecte os fones** Conecte o cabo diretamente à porta USB-C do celular. Abra o app, toque em “Permitir acesso USB” se solicitado e confirme no Android.
3. **Apague as duas luzes** Desative a chave de Iluminação para visualizar o resultado. Toque em “Apagar luzes” para enviar o comando aos dois fones.

Para uma luz suave, ative a iluminação, escolha o azul #318CFF, ajuste o brilho para 25% e toque em “Aplicar efeito”. O modo Ciclo alterna as cores automaticamente. Evite o modo Piscar se tiver sensibilidade a luzes intermitentes.

### Compatibilidade

Apenas ROG Cetra II com fio USB-C, ID 0B05:195A e interface HID 3. Não é compatível com o Cetra II Core de 3,5 mm nem com modelos sem fio.

Android 5.0 ou superior com USB Host / OTG e acesso à interface de iluminação. O APK é o mesmo para todas as marcas. Do Android 5 ao 7, os controles são simplificados.

Um usuário confirmou a versão 1.0 no Galaxy S26 Ultra. A versão 1.1.0 mantém o protocolo USB e passou por testes de software em sete níveis de API do Android. Outros aparelhos precisam de testes físicos.

### Dúvidas sobre os LEDs

**Existe um app Android para apagar os LEDs do ROG Cetra II?**

Sim. O Cetra Light é um app independente e gratuito que apaga os LEDs dos dois fones ROG Cetra II com fio USB-C. Instale o APK do GitHub Releases, permita o acesso USB, desative Iluminação e toque em “Apagar luzes”. O Cetra II Core e os modelos sem fio são incompatíveis.

v1.1.0 · [Versão](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/tag/v1.1.0) · [Código dos LEDs](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/main/java/tw/cetralight/CetraProtocol.java#L19-L38) · [Teste](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/test/java/tw/cetralight/CetraProtocolTest.java#L24-L35)

**Por que o som funciona e a luz não muda?**

O áudio e as luzes usam interfaces USB diferentes. Desbloqueie o celular, ative o OTG se houver essa opção, reconecte os fones sem adaptadores e permita o acesso USB.

**As luzes voltaram depois de reconectar. E agora?**

O app salva sua escolha, mas os fones podem voltar ao padrão. Permita o acesso USB se necessário e toque em “Apagar luzes” novamente.

**O app usa o microfone?**

Não. Ele controla apenas os LEDs, sem pedir acesso ao microfone ou à internet.

[Relatar compatibilidade](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml) · [Privacidade](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/main/PRIVACY.md)

Aplicativo independente, sem vínculo com a ASUS. ASUS, ROG e Cetra são marcas de seus respectivos proprietários.

<a id="fr"></a>

## Comment éteindre les LED des ROG Cetra II sur Android ?

Éteignez les LED RGB de vos ASUS ROG Cetra II filaires USB-C ou changez leur couleur depuis Android. Cetra Light fonctionne hors ligne, sans PC, root ni Armoury Crate.

**[Télécharger l’APK](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/Cetra-Light.apk)**

1. **Installez Cetra Light** Téléchargez l’APK signé sur GitHub Releases. Ouvrez le fichier et suivez les instructions d’Android. Si vous autorisez cette source d’installation, vous pouvez retirer l’autorisation ensuite.
2. **Branchez les écouteurs** Branchez le câble directement au port USB-C. Ouvrez l’application, touchez « Autoriser l’accès USB » si nécessaire et confirmez dans Android.
3. **Éteignez les deux LED** Désactivez l’interrupteur Éclairage pour voir le résultat à l’écran. Touchez « Éteindre les LED » pour appliquer la commande aux deux écouteurs.

Pour une lumière douce, activez l’éclairage, choisissez le bleu #318CFF, réglez la luminosité à 25 % et touchez « Appliquer l’effet ». Le mode Cycle change automatiquement de couleur. Évitez le mode Flash en cas de sensibilité aux clignotements.

### Compatibilité

Uniquement les ROG Cetra II filaires USB-C, identifiant 0B05:195A, interface HID 3. Les Cetra II Core 3,5 mm et les modèles sans fil sont incompatibles.

Android 5.0 ou version ultérieure avec USB Host / OTG et accès à l’interface d’éclairage. Même APK pour toutes les marques. Interface simplifiée sous Android 5 à 7.

Un utilisateur a confirmé la version 1.0 sur Galaxy S26 Ultra. La version 1.1.0 conserve le protocole USB et a passé des tests logiciels sur sept niveaux d’API Android. Les autres appareils restent à tester en conditions réelles.

### Questions sur les LED

**Existe-t-il une application Android pour éteindre les LED des ROG Cetra II ?**

Oui. Cetra Light est une application indépendante et gratuite qui éteint les LED des deux écouteurs ROG Cetra II filaires USB-C. Installez l’APK depuis GitHub Releases, autorisez l’accès USB, désactivez Éclairage et touchez « Éteindre les LED ». Les Cetra II Core et les modèles sans fil sont incompatibles.

v1.1.0 · [Version](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/tag/v1.1.0) · [Code des LED](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/main/java/tw/cetralight/CetraProtocol.java#L19-L38) · [Test](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/test/java/tw/cetralight/CetraProtocolTest.java#L24-L35)

**Pourquoi le son fonctionne-t-il sans que la couleur change ?**

Le son et les LED utilisent deux interfaces USB distinctes. Déverrouillez le téléphone, activez l’OTG si possible, rebranchez sans adaptateur et autorisez l’accès USB.

**Les LED se rallument quand je rebranche les écouteurs. Que faire ?**

L’application mémorise le réglage, mais les écouteurs peuvent se réinitialiser. Autorisez de nouveau l’accès USB si nécessaire et touchez « Éteindre les LED ».

**L’application utilise-t-elle mon micro ?**

Non. Elle pilote uniquement l’éclairage, sans autorisation d’accès au micro ou à Internet.

[Signaler un appareil](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml) · [Confidentialité](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/main/PRIVACY.md)

Application indépendante sans affiliation avec ASUS. ASUS, ROG et Cetra sont des marques de leurs propriétaires respectifs.

<a id="de"></a>

## Wie schalte ich die LEDs der ROG Cetra II unter Android aus?

Schalte die RGB-Beleuchtung deiner kabelgebundenen ASUS ROG Cetra II USB-C aus oder ändere die Farbe direkt unter Android. Cetra Light läuft offline, ohne PC, Root oder Armoury Crate.

**[APK herunterladen](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/Cetra-Light.apk)**

1. **Cetra Light installieren** Lade die signierte APK von GitHub Releases herunter. Öffne sie und folge den Anweisungen von Android. Falls du die Installation aus dieser Quelle erlaubst, kannst du die Freigabe danach zurücknehmen.
2. **Ohrhörer anschließen** Stecke das Kabel direkt in den USB-C-Anschluss. Öffne Cetra Light, tippe bei Bedarf auf „USB-Zugriff erlauben“ und bestätige die Android-Abfrage.
3. **Beide LEDs ausschalten** Schalte den Lichteffekt aus. Die Vorschau wird dunkel. Tippe dann auf „Licht ausschalten“, um den Befehl an beide Ohrhörer zu senden.

Für einen sanften Schimmer schaltest du das Licht ein, wählst Blau #318CFF und 25 % Helligkeit und tippst auf „Effekt anwenden“. Im Modus Wechsel ändern sich die Farben automatisch. Verzichte bei Lichtempfindlichkeit auf Blinken.

### Kompatibilität

Nur kabelgebundene ROG Cetra II mit USB-C, USB-ID 0B05:195A und HID-Schnittstelle 3. Die Cetra II Core mit 3,5-mm-Stecker und kabellose Modelle sind inkompatibel.

Android ab 5.0 mit USB Host / OTG und Zugriff auf die Beleuchtungsschnittstelle. Dieselbe APK für alle Hersteller. Android 5 bis 7 nutzt eine kompakte Oberfläche.

Ein Nutzer hat Version 1.0 auf dem Galaxy S26 Ultra bestätigt. Version 1.1.0 behält das USB-Protokoll bei und wurde auf sieben Android-API-Stufen in Software getestet. Tests mit weiteren Geräten stehen noch aus.

### Fragen zur Beleuchtung

**Gibt es eine Android-App zum Ausschalten der ROG Cetra II LEDs?**

Ja. Mit der kostenlosen, unabhängigen Android-App Cetra Light kannst du beide LEDs der kabelgebundenen ROG Cetra II mit USB-C ausschalten. Installiere die APK aus GitHub Releases, erlaube den USB-Zugriff, deaktiviere den Lichteffekt und tippe auf „Licht ausschalten“. Die Cetra II Core und kabellose Modelle sind inkompatibel.

v1.1.0 · [Version](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/tag/v1.1.0) · [Code für die LEDs](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/main/java/tw/cetralight/CetraProtocol.java#L19-L38) · [Test](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/test/java/tw/cetralight/CetraProtocolTest.java#L24-L35)

**Warum höre ich Ton, aber die Farbe bleibt gleich?**

Ton und Licht verwenden getrennte USB-Schnittstellen. Entsperre das Handy, aktiviere bei Bedarf OTG und verbinde die Ohrhörer direkt ohne Hub. Erlaube dann den USB-Zugriff.

**Nach dem Einstecken leuchten die LEDs wieder. Was hilft?**

Die App merkt sich deine Einstellungen, die Ohrhörer können sich jedoch zurücksetzen. Erlaube bei Bedarf erneut den USB-Zugriff und tippe auf „Licht ausschalten“.

**Greift die App auf mein Mikrofon zu?**

Nein. Cetra Light steuert nur das Licht und benötigt weder Mikrofon- noch Internetzugriff.

[Gerät melden](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml) · [Datenschutz](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/main/PRIVACY.md)

Unabhängige App ohne Verbindung zu ASUS. ASUS, ROG und Cetra sind Marken der jeweiligen Rechteinhaber.

<a id="id"></a>

## Cara mematikan lampu ROG Cetra II di Android

Matikan lampu RGB ASUS ROG Cetra II berkabel USB-C atau ubah warnanya langsung dari Android. Cetra Light berfungsi secara offline tanpa PC, root, atau Armoury Crate.

**[Unduh APK](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/download/v1.1.0/Cetra-Light.apk)**

1. **Instal Cetra Light** Unduh APK yang sudah ditandatangani dari GitHub Releases. Buka berkas dan ikuti petunjuk Android. Jika perlu mengizinkan instalasi dari sumber ini, Anda bisa mencabut izinnya setelah selesai.
2. **Hubungkan lewat USB-C** Colokkan earphone langsung ke ponsel. Buka Cetra Light, ketuk “Izinkan akses USB” jika diminta, lalu setujui permintaan Android.
3. **Matikan kedua lampu** Nonaktifkan sakelar Efek lampu untuk melihat pratinjau. Ketuk “Matikan lampu” untuk mengirim perintah ke kedua sisi earphone.

Ingin cahaya redup? Nyalakan sakelar, pilih biru #318CFF, atur kecerahan ke 25%, lalu ketuk “Terapkan efek”. Mode Siklus mengganti warna secara otomatis. Hindari mode Kedip jika sensitif terhadap kilatan cahaya.

### Kompatibilitas

Khusus ROG Cetra II berkabel USB-C dengan ID 0B05:195A dan antarmuka HID 3. Cetra II Core 3,5 mm dan model nirkabel tidak didukung.

Android 5.0 ke atas dengan USB Host / OTG dan izin mengakses antarmuka lampu. Semua merek menggunakan APK yang sama. Android 5 sampai 7 menggunakan tampilan sederhana.

Pengguna Galaxy S26 Ultra mengonfirmasi versi 1.0 berfungsi. Versi 1.1.0 memakai protokol USB yang sama dan telah melalui pengujian perangkat lunak pada tujuh level API Android. Ponsel lain masih perlu diuji langsung.

### Pertanyaan seputar RGB

**Apakah ada aplikasi Android untuk mematikan lampu ROG Cetra II?**

Ada. Cetra Light adalah aplikasi Android gratis dari pengembang independen untuk mematikan kedua lampu RGB ROG Cetra II berkabel USB-C. Instal APK dari GitHub Releases, izinkan akses USB, nonaktifkan Efek lampu, lalu ketuk “Matikan lampu”. Cetra II Core dan model nirkabel tidak didukung.

v1.1.0 · [Rilis](https://github.com/s102502549/rog-cetra-ii-rgb-android/releases/tag/v1.1.0) · [Kode kontrol lampu](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/main/java/tw/cetralight/CetraProtocol.java#L19-L38) · [Pengujian](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/v1.1.0/app/src/test/java/tw/cetralight/CetraProtocolTest.java#L24-L35)

**Mengapa suara terdengar tetapi warna tidak berubah?**

Audio dan lampu memakai antarmuka USB yang berbeda. Buka kunci ponsel, aktifkan OTG jika tersedia, sambungkan kembali tanpa hub dan izinkan akses USB.

**Lampu menyala lagi saat dipasang ulang. Bagaimana solusinya?**

Aplikasi menyimpan pengaturan Anda, tetapi earphone bisa kembali ke pengaturan awal. Jika perlu, izinkan akses USB lagi lalu ketuk “Matikan lampu”.

**Apakah aplikasi menggunakan mikrofon?**

Tidak. Aplikasi hanya mengontrol lampu dan tidak meminta izin internet atau mikrofon.

[Laporkan kompatibilitas](https://github.com/s102502549/rog-cetra-ii-rgb-android/issues/new?template=compatibility.yml) · [Privasi](https://github.com/s102502549/rog-cetra-ii-rgb-android/blob/main/PRIVACY.md)

Aplikasi independen tanpa afiliasi dengan ASUS. ASUS, ROG, dan Cetra adalah merek dagang pemiliknya masing-masing.
