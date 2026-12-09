# 🎮 کلاچ - پکیج Mod شده

## 📦 محتویات

- `ModMenuService.kt` - کد Kotlin برای floating menu
- `MODDING_GUIDE.md` - راهنمای مکمل (فارسی)
- `modify_prefs.py` - ابزار Python برای تغییر مقادیر
- `README_FA.md` - این فایل

---

## 🚀 شروع سریع

### گزینه ۱: استفاده از ابزار Python (ساده‌تر)

```bash
# روی PC/Mac
python3 modify_prefs.py --money 999999 --unlimited-speed

# یا با تمام تغییرات
python3 modify_prefs.py \
    --money 1000000 \
    --coins 50000 \
    --grip 100 \
    --accel 100 \
    --unlimited-speed
```

**سپس:**
1. بازی را نصب کنید
2. بازی را restart کنید

---

### گزینه ۲: ساخت APK با Overlay Menu (پیشرفته)

**نیازمند:**
- Java 11+
- apktool
- jarsigner

**مراحل:**
1. `MODDING_GUIDE.md` را دنبال کنید
2. APK را compile کنید
3. روی گوشی نصب کنید
4. منویِ floating در حین بازی استفاده کنید

---

## 📱 مقادیری که می‌تونی تغییر بدی

| مقدار | نام | مثال |
|------|------|------|
| 💰 پول | `money_value` | 999999 |
| 🪙 سکه | `coin_value` | 99999 |
| 🏎 چسبندگی | `grip_value` | 100 |
| ⚡ شتاب | `accel_value` | 100 |
| 🚀 سرعت | `speed_limit` | 999 |
| 🔓 بدون محدودیت سرعت | `speed_unlimited` | true |

---

## ⚙️ نصب و استفاده

### مرحله ۱: دانلود APK اصلی

دانلود **Clutch 3.2** از:
```
https://www.dl.farsroid.com/game/Clutch-3.2+APK(www.Farsroid.com).apk
```

### مرحله ۲: نصب بازی

```bash
adb install Clutch-3.2.apk
```

### مرحله ۳: تغییر مقادیر

**روش A (Python tool):**
```bash
python3 modify_prefs.py --money 1000000 --unlimited-speed
```

**روش B (دستی روی گوشی):**
1. بازی را اجرا کنید
2. دکمهٔ floating menu (⚙️) را ببینید
3. "Menu ON" کنید
4. مقادیر را تغییر دهید
5. بازی را restart کنید

---

## 🔧 Troubleshooting

**مشکل:** "فایل پیدا نشد"
- **حل:** بازی را یک بار اجرا کنید تا preference folder ایجاد شود

**مشکل:** تغییرات اعمال نمی‌شود
- **حل:** بازی را کامل بسته و دوباره باز کنید

**مشکل:** APK install نمی‌شود
- **حل:** نسخه قبلی را حذف کنید:
  ```bash
  adb uninstall ir.nomogame.ClutchGame
  adb install Clutch-3.2-modded.apk
  ```

---

## 📝 نکات مهم

✅ **این برای استفادهٔ شخصی است**
✅ **تغییرات در SharedPreferences ذخیره می‌شوند**
✅ **می‌تونی هر وقت reset کنی**

❌ **برای انتشار/فروش نیست**
❌ **حقوق صاحب بازی (نوموگیم) را رعایت کن**

---

## 📞 سوال و جواب

**س:** آیا بازی و اندروید تغییر کند؟
**ج:** خیر، فقط preference و overlay اضافه شده است

**س:** آیا می‌تونم دوباره بازی اصلی استفاده کنم؟
**ج:** بله، فقط APK اصلی را نصب کن (modified حذف شود)

**س:** تغییرات کی اعمال می‌شود؟
**ج:** بعد از restart بازی (crash و reopen)

---

## 🛠️ فایلها

```
out/
├── README_FA.md              ← این فایل
├── MODDING_GUIDE.md          ← راهنمای مفصل
├── ModMenuService.kt         ← کد overlay
└── modify_prefs.py           ← ابزار Python
```

---

**آخرین بروزرسانی:** ۱۴۰۵/۹/۱۸
**نسخه:** Clutch 3.2
