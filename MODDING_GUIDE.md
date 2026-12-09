# 🎮 کلاچ - راهنمای ساخت نسخه Mod شده

## متطلبات
- **Java Development Kit (JDK)** 11 یا بالاتر
- **apktool** 
- **signapk** یا **jarsigner** (برای signing APK)
- **Python 3.6+**

## گام به گام

### 1️⃣ ابزارها را نصب کنید

**Windows/Mac/Linux:**
```bash
# apktool نصب کنید
# macOS:
brew install apktool

# یا دانلود از:
# https://bitbucket.org/iBotPeaches/apktool/downloads/
```

### 2️⃣ APK را decompile کنید

```bash
apktool d Clutch-3.2.apk -o clutch_modified
cd clutch_modified
```

### 3️⃣ Overlay Service را اضافه کنید

**فایل:** `ModMenuService.kt` (در همین فولدر)

**مسیر:** `src/ir/nomogame/clutch/modmenu/ModMenuService.kt`

```bash
mkdir -p src/ir/nomogame/clutch/modmenu
cp ModMenuService.kt src/ir/nomogame/clutch/modmenu/
```

### 4️⃣ AndroidManifest.xml را تغییر دهید

**فایل:** `AndroidManifest.xml`

پیدا کنید:
```xml
<uses-permission android:name="android.permission.INTERNET" />
```

بعد اضافه کنید:
```xml
<uses-permission android:name="android.permission.SYSTEM_ALERT_WINDOW" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
```

همچنین داخل `<application>` اضافه کنید:
```xml
<service 
    android:name="ir.nomogame.clutch.modmenu.ModMenuService"
    android:enabled="true"
    android:exported="false" />
```

### 5️⃣ build.gradle را اصلاح کنید

**فایل:** `app/build.gradle` یا `build.gradle`

Kotlin support اضافه کنید:
```gradle
plugins {
    id 'kotlin-android'
}

android {
    ...
    kotlinOptions {
        jvmTarget = '1.8'
    }
}

dependencies {
    implementation "org.jetbrains.kotlin:kotlin-stdlib:1.7.0"
}
```

### 6️⃣ Compile کنید

```bash
cd ..
apktool b clutch_modified -o Clutch-3.2-modded.apk
```

### 7️⃣ Sign کنید

**keystore بسازید** (یک بار):
```bash
keytool -genkey -v -keystore my-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias my-key-alias
```

**APK را sign کنید:**
```bash
jarsigner -verbose -sigalg SHA256withRSA -digestalg SHA-256 \
    -keystore my-release-key.jks \
    Clutch-3.2-modded.apk my-key-alias
```

### 8️⃣ Zipalign کنید (اختیاری اما توصیه‌شده)

```bash
zipalign -v 4 Clutch-3.2-modded.apk Clutch-3.2-modded-aligned.apk
```

### 9️⃣ روی گوشی نصب کنید

```bash
adb install Clutch-3.2-modded.apk
```

---

## 📱 استفاده

1. بازی را نصب و اجرا کنید
2. یک floating menu (⚙️ icon) ظاهر می‌شود
3. دکمه "Menu ON" را بزنید
4. مقادیر را تغییر دهید (پول، گریپ، شتاب، سرعت)
5. بازی را restart کنید تا تغییرات اعمال شوند

---

## ⚠️ نکات مهم

- این فقط برای استفادهٔ شخصی است
- تغییرات در SharedPreferences ذخیره می‌شوند
- اگر مشکل پیش آمد، بازی را حذف و دوباره نصب کنید

---

**نیاز کمک؟** آخرین ورژن کد در فایل `ModMenuService.kt` موجود است.
