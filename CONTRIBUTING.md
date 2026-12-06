# Contributing to AEmulator Plus

Thanks for your interest in improving AEmulator Plus!

> **Project scope:** AEmulator Plus is an emulator application. The downloadable APK is the emulator app itself; it is **not** a ready-made Android 18 build, ROM, or bundled Android 18 firmware image. Android 18 Beta 1 was used as a guest system in an experimental demonstration.

## Android 18 Beta 1 guest image

The AEmulator Plus APK is the emulator application only. It does not bundle Android 18. To download the same Android 18 Beta 1 guest GSI used in the demonstration, run this in Termux:

```bash
curl -L --fail --progress-bar "https://dl.google.com/developers/android/daifuku/images/gsi/gsi_gms_arm64-exp-DP21.261120.006-17058340-09c1e9a4.zip" -o "/sdcard/Download/gsi_gms_arm64-exp-DP21.261120.006-17058340-09c1e9a4.zip"
```

The image is saved in `/sdcard/Download/`. The guest image is a separate download; it is not included in the emulator APK.

## Before you start

- Check existing [issues](https://github.com/10tkaGH/AEmulator-Plus/issues) and pull requests to avoid duplicate work.
- For a major change, open an issue first so the approach can be discussed.
- Keep changes focused. Avoid unrelated formatting or refactoring in bug-fix pull requests.

## Reporting bugs

Use the [Bug report](https://github.com/10tkaGH/AEmulator-Plus/issues/new?template=bug_report.yml) form to report problems with the emulator application.

Please include:
- AEmulator Plus app version or build identifier;
- host device, chipset (if known), and Android version;
- guest firmware used, if applicable (firmware is not bundled as a ready-made Android 18 system in the APK);
- reproducible steps, expected behavior, and actual behavior;
- relevant logs or screenshots, with private information removed.

For firmware compatibility results, use the existing **Firmware report** issue form instead.

## Suggesting features

Use the [Feature request](https://github.com/10tkaGH/AEmulator-Plus/issues/new?template=feature_request.yml) form. Describe the use case and the problem the feature would solve in the emulator app.

## Pull requests

1. Fork the repository and create a branch for your change.
2. Keep the patch focused and follow the existing code style.
3. Explain what changed and why in the pull request description.
4. Include steps used to test the change and the result. If it cannot be tested, say so clearly.
5. Link related issues where applicable.
6. Do not include generated build outputs, signing keys, credentials, or unrelated files.

## Build and testing

Use the project's existing Gradle build setup and follow the instructions in the repository. Run the relevant build or checks for the area you changed, and report the exact command and outcome in your pull request.

Please do not claim a change is tested if it has not been run on a device or in the relevant environment.

## Be respectful

Keep discussions constructive and welcoming. Different devices and firmware versions may behave differently; include technical details when possible.

Thank you for helping improve AEmulator Plus!
