# Contributing to AemuCold

Thanks for your interest in improving AemuCold!

AemuCold is a community-maintained emulator application based on the AEmulator project. Contributions should preserve the upstream license notices and clearly distinguish original work from modifications made in this fork.

> **Important:** The downloadable APK is the emulator application only. It does not include an Android 18 ROM, firmware image, or preinstalled guest operating system. Android 18 Beta 1 was used as a separately downloaded guest system in an experimental demonstration.

## Android 18 Beta 1 guest image

To reproduce the demonstration, download the guest GSI separately in Termux:

```bash
curl -L --fail --progress-bar "https://dl.google.com/developers/android/daifuku/images/gsi/gsi_gms_arm64-exp-DP21.261120.006-17058340-09c1e9a4.zip" -o "/sdcard/Download/gsi_gms_arm64-exp-DP21.261120.006-17058340-09c1e9a4.zip"
```

The image is saved in `/sdcard/Download/`. It is a separate Google download and is not bundled with the AemuCold APK.

## Before you start

- Check the [existing issues](https://github.com/10tkaGH/AemuCold/issues) and pull requests to avoid duplicate work.
- For a major change, open an issue first so the approach can be discussed.
- Keep changes focused. Avoid unrelated formatting or refactoring in bug-fix pull requests.
- Do not remove or replace existing emulator components without understanding their role and testing the impact.

## Reporting bugs

Use the [Bug report](https://github.com/10tkaGH/AemuCold/issues/new?template=bug_report.yml) form to report problems with the emulator application.

Please include:

- AemuCold app version or build identifier;
- host device, chipset (if known), and Android version;
- guest firmware and build, if applicable;
- reproducible steps, expected behavior, and actual behavior;
- relevant logs or screenshots, with private information removed.

For firmware compatibility results, use the [Firmware report](https://github.com/10tkaGH/AemuCold/issues/new?template=firmware_report.yml) form.

## Suggesting features

Use the [Feature request](https://github.com/10tkaGH/AemuCold/issues/new?template=feature_request.yml) form. Describe the use case and the problem it would solve in the emulator app.

## Pull requests

1. Fork the repository and create a branch for your change.
2. Keep the patch focused and follow the existing code style.
3. Explain what changed and why in the pull request description.
4. Include the checks or tests you ran and their results. If a change cannot be tested, state that clearly.
5. Link related issues where applicable.
6. Do not include generated build outputs, signing keys, credentials, or unrelated files.

## Build and testing

Use the repository's existing Gradle build setup and follow the instructions in the project documentation. Run the relevant build or checks for the area you changed, and report the exact command and outcome in your pull request.

Do not claim a change has been tested unless it has actually been run in the relevant environment or on a device.

## Project scope and licensing

AemuCold is a fork with its own modifications; it also incorporates work from upstream projects and contributors. Preserve applicable copyright notices, license files, and attribution when modifying or redistributing code.

Please make it clear in contributions and release notes which parts are new, modified, or inherited from upstream.

## Be respectful

Keep discussions constructive and welcoming. Different devices and firmware versions may behave differently, so include technical details when possible.

Thank you for helping improve AemuCold!
