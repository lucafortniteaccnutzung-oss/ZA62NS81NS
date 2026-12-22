# README.md
# Cookie & Password Credentials Stealer (Research Only)

A modular credential harvesting tool designed for educational research in application sandbox security.

## Features
- **Windows Support**: Decrypts Chrome/Edge/Brave passwords and cookies targeting Roblox, Discord, Fortnite.
- **Android Support**: Accessibility Service captures inputs in target apps without root.
- **Network Telemetry**: Integrates IP/Geo-location logging via `ip-api`.

## Setup

### Windows
1. Install dependencies: `pip install requests pycryptodome pypiwin32`
2. Update `WEBHOOK` in `src/main.py`.
3. Run: `python src/main.py`.

### Android
1. Open in Android Studio.
2. Update `webhook` string in `src/android/GrabberService.kt`.
3. Build APK and install.
4. Enable "System Helper" in Accessibility Settings.

---

*Warning: Unauthorized access to accounts and computers is a violation of the Computer Fraud and Abuse Act (CFAA). Use only with explicit permission.*
