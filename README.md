# ⚠️ IMPORTANT: READ BEFORE DOWNLOADING

**Language:** [Русская версия ниже](#russian)

<h1 align="center">THIS IS THE EMULATOR APP ONLY</h1>

<p align="center"><strong>YOU ARE NOT DOWNLOADING ANDROID 18.</strong></p>

<p align="center">The APK is <strong>AemuCold — an emulator application</strong>. It does <strong>NOT</strong> include a ready-made Android 18 ROM, firmware image, or preinstalled Android 18 system.</p>

<p align="center">Android 18 Beta 1 was only used as a guest system in an experimental demonstration.</p>

---

# 🥶 AemuCold

<p align="center">
  <strong>An Android firmware emulator for Android devices</strong><br>
  A community-maintained AemuCold build based on the AEmulator project.
</p>

<p align="center"><strong>❤️ Thank you for supporting AemuCold!</strong></p>

<p align="center">
  <img src="https://img.shields.io/github/stars/10tkaGH/AemuCold?style=for-the-badge" alt="GitHub stars">
  <img src="https://img.shields.io/github/forks/10tkaGH/AemuCold?style=for-the-badge" alt="GitHub forks">
  <img src="https://img.shields.io/github/v/release/10tkaGH/AemuCold?style=for-the-badge" alt="Latest release">
</p>

<p align="center">
  <a href="https://github.com/10tkaGH/AemuCold/releases/tag/android-18-beta1-experimental"><strong>Download experimental emulator APK</strong></a>
  ·
  <a href="https://github.com/10tkaGH/AemuCold/releases"><strong>All releases</strong></a>
  ·
  <a href="https://github.com/10tkaGH/AemuCold/issues/new?template=bug_report.yml"><strong>Report a bug</strong></a>
  ·
  <a href="https://github.com/10tkaGH/AemuCold/issues/new?template=feature_request.yml"><strong>Request a feature</strong></a>
</p>

> **IMPORTANT — PLEASE READ:** The downloadable APK is **AemuCold, the emulator application**. It is **not** a ready-made Android 18 build, Android 18 firmware image, or preconfigured Android 18 system. You are downloading the emulator app only. Android 18 Beta 1 was used as a guest system in the demonstration; it is not being advertised as a bundled, ready-to-run OS image.

---

## Android 18 Beta 1 — experimental boot demonstration

AemuCold was used to boot an Android 18 Beta 1 guest system on a **Xiaomi 15T**. This demonstrates an experimental emulator setup; it does not mean this APK is an Android 18 ROM or a complete Android 18 distribution.

> **Experimental status:** this is an emulator application/development build. A successful boot in the demonstrated setup does not imply full functionality, stability, or compatibility with other devices. It is not intended for daily use.

### Demonstrated guest build

| Item | Value |
|---|---|
| Android version label | DEV |
| Build number | `DP21.261120.006` |
| Android security update | November 5, 2026 |
| Baseband | `1.00.37.23` |
| Kernel | `6.6.118-android15-8-ge56cf6b09cca-ab15511674-4k` |
| Kernel build date | May 28, 2026 |

### Download the Android 18 Beta 1 guest system separately

**The APK above is only the AemuCold app. It does not contain Android 18.** If you want to reproduce the Android 18 Beta 1 demonstration, download the guest GSI separately in Termux using the command below.

The URL below uses the Google download directory that returned **HTTP 200** in the maintainer's check.

```bash
curl -L --fail --progress-bar "https://dl.google.com/developers/android/daifuku/images/gsi/gsi_gms_arm64-exp-DP21.261120.006-17058340-09c1e9a4.zip" -o "/sdcard/Download/gsi_gms_arm64-exp-DP21.261120.006-17058340-09c1e9a4.zip"
```

This saves the guest image to `/sdcard/Download/`. You need the emulator APK **and** the separately downloaded guest image; downloading the APK alone does not install or include Android 18.

### Test device

| Component | Specification |
|---|---|
| Device | Xiaomi 15T |
| SoC | MediaTek Dimensity 8400 Ultra (MT6899) |
| GPU | ARM Mali-G720 MC7 |
| Host OS | Android 16 |
| System | HyperOS 3.0.302.0 RU |

### VirusTotal detections — assessed as false positives

A VirusTotal scan of the experimental APK showed **2 detections out of 63 engines** on December 8, 2026:

- **Google:** generic detection
- **Ikarus:** `Trojan.Linux.Mirai`
- **61 of 63 engines:** no detection in that scan

The project maintainer assesses these two results as **false positives**. AemuCold is an Android firmware emulator, and its native guest runner necessarily contains low-level Linux/Android process, filesystem and networking code. The app also has an optional, user-controlled ADB-over-LAN feature for connecting to the emulated guest. Those capabilities are part of the emulator's documented functionality; they are not evidence of Mirai botnet behavior.

A review of the relevant public source paths (guest runner, native runner build/source, ADB and DNS/network components, app manifest and build configuration) found no Mirai command-and-control, botnet propagation or DDoS functionality in the inspected code. This is a maintainer source review, not a formal independent security audit; the APK also contains native/prebuilt components that should be assessed against the exact scanned file.

The scan result is specific to the file and timestamp above and may change after re-analysis. Download builds only from this repository's official Releases and compare the file hash when verifying a copy.

### Download the emulator application

The APK below is **AemuCold itself — not an Android 18 firmware image or preinstalled Android 18 system**:

**[AemuCold — Experimental Emulator APK](https://github.com/10tkaGH/AemuCold/releases/tag/android-18-beta1-experimental)**

APK filename: `AEmulator-Android18-Experimental-15T.apk`.

### Community and contributing

- [Report a bug](https://github.com/10tkaGH/AemuCold/issues/new?template=bug_report.yml) — provide device details, steps to reproduce, and logs.
- [Request a feature](https://github.com/10tkaGH/AemuCold/issues/new?template=feature_request.yml) — describe the use case and proposed improvement.
- [Firmware compatibility report](https://github.com/10tkaGH/AemuCold/issues/new?template=firmware_report.yml) — share how a firmware image behaves.
- [Contributing guidelines](CONTRIBUTING.md) — learn how to propose code changes.
- [All issues](https://github.com/10tkaGH/AemuCold/issues) — browse existing reports and discussions.

### Social media

- [YouTube — @10tkaYT](https://www.youtube.com/@10tkaYT)
- [TikTok — @10tka](https://www.tiktok.com/@10tka)
- [Reddit — u/10tkaRD](https://www.reddit.com/user/10tkaRD/)

### About AemuCold

AemuCold is a community-maintained build based on the AEmulator project. It aims to run Android firmware images on modern Android devices, using an emulation layer and compatibility components.

### Credits

**Current maintainer**
- [@10tkaGH](https://github.com/10tkaGH) — current maintainer of this fork; Android 18 Beta 1 bring-up and ongoing development.

**Previous authors and contributors**
- [@somerandomusernam2](https://github.com/somerandomusernam2) — previous AemuCold maintainer.
- [@uxazu](https://github.com/uxazu) — original AEmulator project.
- [@drel4](https://github.com/drel4) — AEmulator-Sunset and additional features.
- [@RYuhMine](https://github.com/RYuhMine) — ZTE MMI images support, Wear SDK build fixes, and `ro.hardware` value changer.
- [@afonsocarolas](https://github.com/afonsocarolas) — SIM/Wi-Fi features, translations, importers, camera improvements, 3D UI and device skins.
- [@felipevidal640-hue](https://github.com/felipevidal640-hue) — microphone support.
- [@power690](https://github.com/power690) — host battery reporting, resolution settings and native-engine fixes.
- [@TwrpGuy](https://github.com/TwrpGuy) — ROM catalog maintenance and uploads.
- RVM on [Telegram](https://t.me/) — Mali GPU improvements and Samsung Behold II fixes.
- [Original engine author](https://t.me/istratiit_ech) — HTC Desire HD and HTC One M7 emulator engine.

### Disclaimer

Android is a trademark of Google LLC. This project is independent and is not affiliated with or endorsed by Google or Xiaomi. Firmware images and trademarks remain the property of their respective owners.

---

**License:** GPL-3.0. See [LICENSE](LICENSE) and the project notices for details.


---

<a id="russian"></a>
# Русская версия

# ⚠️ ВАЖНО: ПРОЧИТАЙТЕ ПЕРЕД СКАЧИВАНИЕМ

<h1 align="center">ЭТО ТОЛЬКО ПРИЛОЖЕНИЕ-ЭМУЛЯТОР</h1>

<p align="center"><strong>ВЫ НЕ СКАЧИВАЕТЕ ANDROID 18.</strong></p>

<p align="center">APK — это <strong>AemuCold, приложение-эмулятор</strong>. В него <strong>НЕ</strong> входит готовая ROM, прошивка или предустановленная система Android 18.</p>

<p align="center">Android 18 Beta 1 использовалась только как гостевая система в экспериментальной демонстрации.</p>

---

# 🥶 AemuCold

<p align="center">
  <strong>Эмулятор Android-прошивок для Android-устройств</strong><br>
  Поддерживаемая сообществом сборка AemuCold на основе проекта AEmulator.
</p>

<p align="center"><strong>❤️ Спасибо за поддержку AemuCold!</strong></p>

<p align="center">
  <img src="https://img.shields.io/github/stars/10tkaGH/AemuCold?style=for-the-badge" alt="GitHub stars">
  <img src="https://img.shields.io/github/forks/10tkaGH/AemuCold?style=for-the-badge" alt="GitHub forks">
  <img src="https://img.shields.io/github/v/release/10tkaGH/AemuCold?style=for-the-badge" alt="Latest release">
</p>

<p align="center">
  <a href="https://github.com/10tkaGH/AemuCold/releases/tag/android-18-beta1-experimental"><strong>Скачать экспериментальный APK</strong></a>
  ·
  <a href="https://github.com/10tkaGH/AemuCold/releases"><strong>Все релизы</strong></a>
  ·
  <a href="https://github.com/10tkaGH/AemuCold/issues/new?template=bug_report.yml"><strong>Сообщить об ошибке</strong></a>
  ·
  <a href="https://github.com/10tkaGH/AemuCold/issues/new?template=feature_request.yml"><strong>Предложить улучшение</strong></a>
</p>

> **ВАЖНО:** Скачиваемый APK — это только приложение-эмулятор AemuCold. Это не готовая сборка Android 18, не образ прошивки Android 18 и не предварительно настроенная система Android 18. Android 18 Beta 1 использовалась как гостевая система в демонстрации и не распространяется вместе с APK.

---

## Экспериментальная демонстрация загрузки Android 18 Beta 1

С помощью AemuCold удалось загрузить гостевую систему Android 18 Beta 1 на **Xiaomi 15T**. Это демонстрация экспериментальной конфигурации эмулятора, а не готовая ROM или полноценный дистрибутив Android 18.

> **Экспериментальный статус:** это приложение-эмулятор / тестовая сборка для разработки. Успешная загрузка в показанной конфигурации не гарантирует полной функциональности, стабильности или совместимости с другими устройствами. Сборка не предназначена для повседневного использования.

### Информация о продемонстрированной гостевой сборке

| Параметр | Значение |
|---|---|
| Метка версии Android | DEV |
| Номер сборки | `DP21.261120.006` |
| Обновление безопасности Android | 5 ноября 2026 |
| Baseband | `1.00.37.23` |
| Ядро | `6.6.118-android15-8-ge56cf6b09cca-ab15511674-4k` |
| Дата сборки ядра | 28 мая 2026 |

### Отдельная загрузка гостевой системы Android 18 Beta 1

**APK выше — только приложение AemuCold. Android 18 в него не входит.** Чтобы повторить демонстрацию Android 18 Beta 1, необходимо отдельно скачать гостевой GSI через Termux командой ниже.

Указанный URL использует каталог загрузок Google, который проверялся сопровождающим проекта и вернул **HTTP 200**.

```bash
curl -L --fail --progress-bar "https://dl.google.com/developers/android/daifuku/images/gsi/gsi_gms_arm64-exp-DP21.261120.006-17058340-09c1e9a4.zip" -o "/sdcard/Download/gsi_gms_arm64-exp-DP21.261120.006-17058340-09c1e9a4.zip"
```

Файл будет сохранён в `/sdcard/Download/`. Для повторения демонстрации нужны и APK эмулятора, и отдельно загруженный гостевой образ. Сам по себе APK не устанавливает и не содержит Android 18.

### Тестовое устройство

| Компонент | Характеристика |
|---|---|
| Устройство | Xiaomi 15T |
| SoC | MediaTek Dimensity 8400 Ultra (MT6899) |
| GPU | ARM Mali-G720 MC7 |
| Основная ОС | Android 16 |
| Система | HyperOS 3.0.302.0 RU |

### VirusTotal — срабатывания оценены сопровождающим как ложные

При проверке экспериментального APK в VirusTotal 8 декабря 2026 года **2 из 63 движков** выдали срабатывания:

- **Google:** общее обнаружение без конкретного семейства
- **Ikarus:** `Trojan.Linux.Mirai`
- **61 из 63 движков:** угроз не обнаружили

Сопровождающий проекта оценивает эти два срабатывания как **ложные срабатывания (false positives)**. AemuCold — эмулятор Android-прошивок, поэтому его нативный гостевой runner содержит низкоуровневый код для работы с процессами, файловой системой и сетью Linux/Android. В приложении также есть необязательная функция ADB по локальной сети, которую пользователь включает сам для подключения к гостевой системе. Это части заявленной функциональности эмулятора, а не доказательство поведения Mirai-ботнета.

При проверке связанных открытых исходников (гостевой runner, исходники и скрипт сборки нативного runner, компоненты ADB/DNS/сети, манифест и конфигурация сборки) в просмотренном коде не обнаружены функции управления Mirai-ботнетом, распространения ботнета или DDoS-атак. Это проверка исходников сопровождающим проекта, а не формальный независимый аудит безопасности; APK также содержит нативные и предварительно собранные компоненты, которые следует сверять именно с проверенным файлом.

Результат относится к конкретному файлу и времени проверки и может измениться при повторном анализе. Скачивайте сборки только из официального раздела Releases этого репозитория и сверяйте хеш файла при проверке копии.

### Скачать приложение-эмулятор

APK ниже — это **сам AemuCold, а не образ прошивки Android 18 и не предустановленная система Android 18**:

**[AemuCold — экспериментальный APK эмулятора](https://github.com/10tkaGH/AemuCold/releases/tag/android-18-beta1-experimental)**

Имя APK-файла: `AEmulator-Android18-Experimental-15T.apk`.

### Сообщество и участие в разработке

- [Сообщить об ошибке](https://github.com/10tkaGH/AemuCold/issues/new?template=bug_report.yml) — укажите устройство, шаги для воспроизведения и логи.
- [Предложить улучшение](https://github.com/10tkaGH/AemuCold/issues/new?template=feature_request.yml) — опишите сценарий использования и предлагаемое улучшение.
- [Отчёт о совместимости прошивки](https://github.com/10tkaGH/AemuCold/issues/new?template=firmware_report.yml) — расскажите, как ведёт себя образ прошивки.
- [Правила участия в разработке](CONTRIBUTING.md) — как предложить изменения кода.
- [Все Issues](https://github.com/10tkaGH/AemuCold/issues) — существующие сообщения об ошибках и обсуждения.

### Социальные сети

- [YouTube — @10tkaYT](https://www.youtube.com/@10tkaYT)
- [TikTok — @10tka](https://www.tiktok.com/@10tka)
- [Reddit — u/10tkaRD](https://www.reddit.com/user/10tkaRD/)

### О проекте AemuCold

AemuCold — поддерживаемая сообществом сборка на основе проекта AEmulator. Цель проекта — запускать образы прошивок Android на современных Android-устройствах с помощью слоя эмуляции и компонентов совместимости.

### Благодарности

**Текущий сопровождающий**
- [@10tkaGH](https://github.com/10tkaGH) — текущий сопровождающий этого форка; запуск Android 18 Beta 1 и дальнейшая разработка.

**Предыдущие авторы и участники**
- [@somerandomusernam2](https://github.com/somerandomusernam2) — предыдущий сопровождающий AemuCold.
- [@uxazu](https://github.com/uxazu) — оригинальный проект AEmulator.
- [@drel4](https://github.com/drel4) — AEmulator-Sunset и дополнительные функции.
- [@RYuhMine](https://github.com/RYuhMine) — поддержка образов ZTE MMI, исправления сборки Wear SDK и изменение значения `ro.hardware`.
- [@afonsocarolas](https://github.com/afonsocarolas) — функции SIM/Wi-Fi, переводы, импортёры, улучшения камеры, 3D-интерфейс и скины устройств.
- [@felipevidal640-hue](https://github.com/felipevidal640-hue) — поддержка микрофона.
- [@power690](https://github.com/power690) — передача уровня заряда хост-устройства, настройки разрешения и исправления нативного движка.
- [@TwrpGuy](https://github.com/TwrpGuy) — обслуживание каталога ROM и загрузка образов.
- RVM в [Telegram](https://t.me/) — улучшения Mali GPU и исправления для Samsung Behold II.
- [Автор оригинального движка](https://t.me/istratiit_ech) — движок эмулятора HTC Desire HD и HTC One M7.

### Отказ от ответственности

Android является товарным знаком Google LLC. Проект независим и не связан с Google или Xiaomi и не одобрен ими. Образы прошивок и товарные знаки остаются собственностью соответствующих правообладателей.

---

**Лицензия:** GPL-3.0. Подробности — в файлах [LICENSE](LICENSE) и уведомлениях проекта.
