# Telefon Tekshiruv

Android smartfonlar uchun diagnostika ilovasi. Birinchi bosqich Kotlin va Jetpack Compose asosida ishlab chiqilmoqda.

## Hozirgi imkoniyatlar
- Qurilma ishlab chiqaruvchisi, modeli va Android versiyasi
- Batareya zaryadi, tizim taqdim etsa harorati va zaryad holati
- RAM jami va bo‘sh hajmi
- Ichki xotira jami va bo‘sh hajmi
- Android aniqlaydigan sensorlar ro‘yxati
- Ma’lumotlarni qayta o‘qish

## Hozircha mavjud bo‘lmagan testlar
Bu boshlang‘ich versiya to‘liq apparat diagnostikasi emas. Sensor ro‘yxati sensorning ishlashini isbotlamaydi. Batareya eskirishi, sikllar soni va almashtirilgan ehtiyot qismlar ko‘plab modellarda oddiy Android API orqali olinmaydi.

Keyingi bosqichlarda ekran va touch, kamera, mikrofon, dinamik, vibratsiya, tugmalar, ulanishlar, testlar tarixi va AI tahlili ishlab chiqiladi. Natijalar real o‘lchov, taxmin yoki mavjud bo‘lmagan ma’lumot sifatida ajratiladi.

## Build
Loyihani Android Studio’da oching. JDK 17 va Android SDK 35 talab qilinadi. Gradle sinxronlashdan so‘ng app konfiguratsiyasini ishga tushiring.

## Texnologiyalar
- Kotlin
- Jetpack Compose
- Android SDK
