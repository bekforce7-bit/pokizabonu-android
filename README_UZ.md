# Pokizabonu — Android loyiha

Ushbu loyiha Android 14 (targetSdk 34) uchun boshlang‘ich Android ilova skeletidir.

## Bulutda APK yig‘ish (GitHub Actions)
1. GitHub.com saytida yangi repository yarating: `pokizabonu-android`.
2. Ushbu ZIP ichidagi barcha fayllarni repository'ga yuklang.
3. `Actions` bo‘limiga kiring va `Build Pokizabonu APK` workflow'ini tanlang.
4. `Run workflow` tugmasini bosing.
5. Yig‘ilish tugagach, workflow sahifasining pastidagi `Artifacts` qismidan `Pokizabonu-Android-14-APK` faylini yuklab oling.
6. ZIP ichidagi `app-debug.apk` faylini Android telefoningizga yuboring va o‘rnating.

## Muhim
Bu hozircha ishlaydigan boshlang‘ich interfeys va bulutli build konfiguratsiyasi. Vitamin/emlash yozuvlarini Room bazasida saqlash, buyurtma CRUD, haqiqiy signal rejalashtirish, PIN va backup funksiyalari keyingi ishlab chiqish bosqichida qo‘shilishi kerak. Hozirgi APKni to‘liq tayyor mahsulot deb hisoblamang.
