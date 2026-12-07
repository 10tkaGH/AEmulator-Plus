# ⚠️ IMPORTANT: READ BEFORE DOWNLOADING

<h1 align="center">THIS IS THE EMULATOR APP ONLY</h1>

<p align="center"><strong>YOU ARE NOT DOWNLOADING ANDROID 18.</strong></p>

<p align="center">The APK is <strong>AemuCold — an emulator application</strong>. It does <strong>NOT</strong> include a ready-made Android 18 ROM, firmware image, or preinstalled Android 18 system.</p>

<p align="center">Android 18 Beta 1 was only used as a guest system in an experimental demonstration.</p>

---

# AemuCold

<p align="center">
  <strong>An Android firmware emulator for Android devices</strong><br>
  A community-maintained continuation of the AEmulator project.
</p>

<p align="center">
  <a href="https://github.com/10tkaGH/AemuCold/releases"><strong>Download experimental emulator APK</strong></a>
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


### Android version and API detection

When importing a firmware image, AemuCold reads its Android build properties and determines the guest API level. Android 18 preview images that report SDK 37 while identifying the preview codename as `Daifuku` are recognised as **API 38**. The app keeps the firmware's reported Android release/build information while displaying the detected API level.

### Test device

| Component | Specification |
|---|---|
| Device | Xiaomi 15T |
| SoC | MediaTek Dimensity 8400 Ultra (MT6899) |
| GPU | ARM Mali-G720 MC7 |
| Host OS | Android 16 |
| System | HyperOS 3.0.302.0 RU |

### Download the emulator application

The APK below is **AemuCold itself — not an Android 18 firmware image or preinstalled Android 18 system**:

**[AemuCold — Experimental Emulator APK](https://github.com/10tkaGH/AemuCold/releases/tag/android-18-beta1-experimental)**

APK filename: `AemuCold-Android18-Experimental-15T.apk`.

### Community and contributing

- [Report a bug](https://github.com/10tkaGH/AemuCold/issues/new?template=bug_report.yml) — provide device details, steps to reproduce, and logs.
- [Request a feature](https://github.com/10tkaGH/AemuCold/issues/new?template=feature_request.yml) — describe the use case and proposed improvement.
- [Firmware compatibility report](https://github.com/10tkaGH/AemuCold/issues/new?template=firmware_report.yml) — share how a firmware image behaves.
- [Contributing guidelines](CONTRIBUTING.md) — learn how to propose code changes.
- [All issues](https://github.com/10tkaGH/AemuCold/issues) — browse existing reports and discussions.

### About AemuCold

AemuCold is a community-maintained continuation of the AEmulator project. It aims to run Android firmware images on modern Android devices, using an emulation layer and compatibility components.

### Credits

**Current maintainer**
- [@10tkaGH](https://github.com/10tkaGH) — current maintainer of this fork; Android 18 Beta 1 bring-up and ongoing development.

**Previous authors and contributors**
- [@somerandomusername2](https://github.com/somerandomusernam2) — previous AEmulator Plus maintainer.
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
