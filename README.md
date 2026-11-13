# Ibn Sina Academy

Ibn Sina Academy uchun soddalashtirilgan ilova manba kodi.

## Saqlangan qismlar
- Bosh sahifa
- Hijriy / milodiy taqvim konvertori
- Google orqali kirish va Google Drive sinxroni
- Profil ma'lumotlari
- Mavzu va til sozlamalari
- Fayllar ombori

## Olib tashlangan eski Madeena modullari
- Vazifalar, statistika, faoliyat va bloklar
- Zikr hisoblagichi va mutolaa / Qur'on kutubxonasi
- Budilnik, sekundomer va taymer
- Tracker jadvallari
- Focus / strict mode
- Eski ruxsatlar oynalari va ularga bog'langan Android native kodlari

## Keyin sozlanadigan joylar
1. `capacitor.config.json` -> `appId` (`uz.ibnsina.academy`)
2. Google Cloud -> Android OAuth Client ID (paket nomi = `appId`)
3. `index.html` -> `GCID` (faqat brauzerda sinash uchun Web Client ID; Android uchun kerak emas)
4. `privacy.html` -> aloqa email'i

## Yig'ish
GitHub -> Actions -> `APK yigish` -> `Run workflow`.
