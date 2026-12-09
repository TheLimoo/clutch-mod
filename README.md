# 🎮 Clutch Modded - GitHub Auto-Build

Automated APK builder for Clutch game with floating mod menu overlay.

## Features

✅ Floating overlay mod menu (in-game)
✅ Modify: Money, Coins, Grip, Acceleration, Speed Limit
✅ Automatic APK build & sign via GitHub Actions
✅ Python tool for quick modifications
✅ Full documentation (English + Farsi)

## Quick Start

### Option 1: Use Python Tool (Easiest)

```bash
python3 modify_prefs.py --money 999999 --unlimited-speed
```

### Option 2: Download Pre-built APK

Go to **Releases** → Download `Clutch-3.2-modded.apk`

```bash
adb install Clutch-3.2-modded.apk
```

## Build Locally

```bash
# Prerequisites: Java 11+, apktool, jarsigner
apktool d Clutch-3.2.apk -o clutch_modified
# ... (follow MODDING_GUIDE.md steps)
apktool b clutch_modified -o Clutch-3.2-modded.apk
jarsigner -keystore key.jks Clutch-3.2-modded.apk alias
```

## GitHub Actions Workflow

This repo includes automated build workflow:

1. **On push/PR**: Runs APK decompile, modify, compile, sign
2. **On tag/release**: Creates GitHub Release with APK
3. **Artifacts**: Available in Actions tab

## Files

```
├── app/src/main/java/.../ModMenuService.kt  ← Overlay service (Kotlin)
├── .github/workflows/build-apk.yml          ← GitHub Actions config
├── modify_prefs.py                          ← Quick mod tool
├── README_FA.md                             ← Farsi guide
├── MODDING_GUIDE.md                         ← Detailed steps
└── SUMMARY.txt                              ← Overview
```

## Mod Menu Usage

1. Launch Clutch
2. Tap floating menu (⚙️ button)
3. Toggle "Menu ON"
4. Enter values:
   - 💰 Money: `999999`
   - 🪙 Coins: `50000`
   - 🏎 Grip: `100`
   - ⚡ Acceleration: `100`
   - 🚀 Speed: unlimited
5. Restart game

## Supported

- **Game**: Clutch 3.2 (ir.nomogame.ClutchGame)
- **Android**: 5.0+ (API 21+)
- **Architectures**: arm64-v8a, armeabi-v7a

## License

Personal use only. Respect Clutch game rights (NomogGame).

---

**Build Status**: [![Build APK](https://github.com/YOUR_USERNAME/clutch-mod/actions/workflows/build-apk.yml/badge.svg)](https://github.com/YOUR_USERNAME/clutch-mod/actions)

