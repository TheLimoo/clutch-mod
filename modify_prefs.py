#!/usr/bin/env python3
"""
کلاچ Mod - تغییر مقادیر بازی (پول، گریپ، شتاب، سرعت)
استفاده: python3 modify_prefs.py --money 1000000 --grip 100
"""

import json
import os
import sys
import argparse
from pathlib import Path

class ClutchModifier:
    def __init__(self, android_data_dir=None):
        """
        android_data_dir: مسیر data folder گوشی
        اگر None باشد، از محل جاری شروع می‌کند
        """
        if android_data_dir is None:
            # جستجو در مسیرهای معمول
            possible_paths = [
                os.path.expanduser("~/.android/data"),
                "/sdcard/Android/data",
                "/mnt/user/0/emulated/0/Android/data",
                "./prefs"
            ]
            self.data_dir = None
            for path in possible_paths:
                if os.path.exists(path):
                    self.data_dir = path
                    break
            if not self.data_dir:
                self.data_dir = "./prefs"
        else:
            self.data_dir = android_data_dir
        
        self.clutch_prefs_dir = os.path.join(self.data_dir, "ir.nomogame.ClutchGame/shared_prefs")
        self.prefs_file = os.path.join(self.clutch_prefs_dir, "clutch_mods.xml")
    
    def read_prefs(self):
        """خواندن preference فعلی"""
        if os.path.exists(self.prefs_file):
            try:
                with open(self.prefs_file, 'r') as f:
                    content = f.read()
                return content
            except Exception as e:
                print(f"⚠ خطا در خواندن: {e}")
                return None
        else:
            print(f"⚠ فایل پیدا نشد: {self.prefs_file}")
            print(f"   می‌تونید دستی اضافه کنید")
            return None
    
    def create_prefs(self, **values):
        """ایجاد فایل preference جدید"""
        os.makedirs(self.clutch_prefs_dir, exist_ok=True)
        
        xml_content = '''<?xml version="1.0" encoding="utf-8"?>
<map>
'''
        
        for key, val in values.items():
            if isinstance(val, bool):
                xml_content += f'    <boolean name="{key}" value="{str(val).lower()}" />\n'
            elif isinstance(val, int):
                xml_content += f'    <int name="{key}" value="{val}" />\n'
            else:
                xml_content += f'    <string name="{key}">{val}</string>\n'
        
        xml_content += '</map>'
        
        try:
            with open(self.prefs_file, 'w') as f:
                f.write(xml_content)
            print(f"✓ ذخیره شد: {self.prefs_file}")
            return True
        except Exception as e:
            print(f"⚠ خطا در نوشتن: {e}")
            return False
    
    def modify(self, **values):
        """تغییر مقادیر موجود"""
        prefs = self.read_prefs()
        if not prefs:
            print("ایجاد فایل جدید...")
            return self.create_prefs(**values)
        
        # XML modification (ساده‌تر شده)
        import re
        for key, val in values.items():
            # جستجو و جایگزینی
            pattern = f'<int name="{key}" value="\\d+" />'
            replacement = f'<int name="{key}" value="{val}" />'
            prefs = re.sub(pattern, replacement, prefs)
        
        try:
            with open(self.prefs_file, 'w') as f:
                f.write(prefs)
            print(f"✓ تغییر شد: {self.prefs_file}")
            return True
        except Exception as e:
            print(f"⚠ خطا: {e}")
            return False

def main():
    parser = argparse.ArgumentParser(
        description="کلاچ Modifier - تغییر مقادیر بازی",
        formatter_class=argparse.RawTextHelpFormatter
    )
    
    parser.add_argument('--money', type=int, help='مقدار پول (مثال: 1000000)')
    parser.add_argument('--coins', type=int, help='مقدار سکه (مثال: 50000)')
    parser.add_argument('--grip', type=int, help='چسبندگی (0-100, مثال: 100)')
    parser.add_argument('--accel', type=int, help='شتاب (مثال: 100)')
    parser.add_argument('--speed-limit', type=int, help='محدودیت سرعت (مثال: 999)')
    parser.add_argument('--unlimited-speed', action='store_true', help='برداشتن محدودیت سرعت')
    parser.add_argument('--data-dir', help='مسیر Android data folder')
    parser.add_argument('--reset', action='store_true', help='پاک کردن همه تغییرات')
    
    args = parser.parse_args()
    
    mod = ClutchModifier(args.data_dir)
    
    if args.reset:
        print("بازنشانی تمام مقادیر...")
        try:
            os.remove(mod.prefs_file)
            print("✓ تمام مقادیر پاک شدند")
        except:
            print("⚠ فایل قابل حذف نبود")
        return
    
    changes = {}
    if args.money:
        changes['money_value'] = args.money
        print(f"💰 پول: {args.money}")
    if args.coins:
        changes['coin_value'] = args.coins
        print(f"🪙 سکه: {args.coins}")
    if args.grip:
        changes['grip_value'] = args.grip
        print(f"🏎 چسبندگی: {args.grip}")
    if args.accel:
        changes['accel_value'] = args.accel
        print(f"⚡ شتاب: {args.accel}")
    if args.unlimited_speed:
        changes['speed_unlimited'] = True
        changes['speed_limit'] = 999
        print(f"🚀 سرعت نامحدود")
    elif args.speed_limit:
        changes['speed_limit'] = args.speed_limit
        print(f"🚀 محدودیت سرعت: {args.speed_limit}")
    
    if changes:
        mod.modify(**changes)
    else:
        print("✓ استفاده: python3 modify_prefs.py --money 1000000 --grip 100")
        print("برای راهنمای کامل: python3 modify_prefs.py --help")

if __name__ == '__main__':
    main()
