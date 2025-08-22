# FitTracker

تطبيق أندرويد أصلي بـ Kotlin وJetpack Compose لتتبع اللياقة.

## البناء والتشغيل

- المتطلبات: Android Studio Hedgehog+، JDK 17، Android SDK 34
- فتح المشروع في Android Studio وتشغيل Gradle Sync
- تشغيل التطبيق على جهاز/محاكي بنظام Android 7.0+ (API 24+)

## الأذونات المطلوبة
- ACTIVITY_RECOGNITION
- POST_NOTIFICATIONS (Android 13+)
- FOREGROUND_SERVICE

## ملاحظات
- تم تضمين خدمة Foreground بسيطة لعداد الخطوات.
- لاحقًا سيتم إضافة قاعدة بيانات Room وDataStore والميزات الأخرى.