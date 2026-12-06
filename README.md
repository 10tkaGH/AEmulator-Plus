# AEmulator Plus

<p align="center">
  <strong>Experimental Android 18 Beta 1 boot support</strong><br>
  A community-maintained fork of AEmulator Plus.
</p>

<p align="center">
  <a href="https://github.com/10tkaGH/AEmulator-Plus/releases/tag/android-18-beta1-experimental"><strong>Download experimental APK</strong></a>
  ·
  <a href="https://github.com/10tkaGH/AEmulator-Plus/releases"><strong>All releases</strong></a>
  ·
  <a href="https://github.com/10tkaGH/AEmulator-Plus/issues/new?template=bug_report.yml"><strong>Report a bug</strong></a>
  ·
  <a href="https://github.com/10tkaGH/AEmulator-Plus/issues/new?template=feature_request.yml"><strong>Request a feature</strong></a>
</p>

---

## Android 18 Beta 1 — boot confirmed

Android 18 Beta 1 has successfully booted as a guest system in AEmulator Plus on a **Xiaomi 15T**. The guest reaches the Android version screen and exposes its build information.

> **Experimental status:** this is a proof-of-concept development build. A successful boot on the test device does not imply full functionality, stability, or compatibility with other devices. It is not intended for daily use.

### Verified guest build

| Item | Value |
|---|---|
| Android version label | DEV |
| Build number | `DP21.261120.006` |
| Android security update | November 5, 2026 |
| Baseband | `1.00.37.23` |
| Kernel | `6.6.118-android15-8-ge56cf6b09cca-ab15511674-4k` |
| Kernel build date | May 28, 2026 |

### Test device

| Component | Specification |
|---|---|
| Device | Xiaomi 15T |
| SoC | MediaTek Dimensity 8400 Ultra (MT6899) |
| GPU | ARM Mali-G720 MC7 |
| Host OS | Android 16 |
| System | HyperOS 3.0.302.0 RU |

### Download

Get the experimental APK from the GitHub release:

**[AEmulator Plus — Android 18 Beta 1 Experimental](https://github.com/10tkaGH/AEmulator-Plus/releases/tag/android-18-beta1-experimental)**

The release contains `AEmulator-Android18-Experimental-15T.apk`.

### Community and contributing

- [Report a bug](https://github.com/10tkaGH/AEmulator-Plus/issues/new?template=bug_report.yml) — provide device details, steps to reproduce, and logs.
- [Request a feature](https://github.com/10tkaGH/AEmulator-Plus/issues/new?template=feature_request.yml) — describe the use case and proposed improvement.
- [Firmware compatibility report](https://github.com/10tkaGH/AEmulator-Plus/issues/new?template=firmware_report.yml) — share how a firmware image behaves.
- [Contributing guidelines](CONTRIBUTING.md) — learn how to propose code changes.
- [All issues](https://github.com/10tkaGH/AEmulator-Plus/issues) — browse existing reports and discussions.

### About AEmulator Plus

AEmulator Plus is a fork of the AEmulator project. It aims to run Android firmware images on modern Android devices, using an emulation layer and compatibility components.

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
