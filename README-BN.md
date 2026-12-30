# SIX-6 Investment — UI v1

এই ZIP-এ Android Studio / GitHub Codespaces-এ খোলার মতো Kotlin + Jetpack Compose প্রজেক্টের প্রথম UI সংস্করণ আছে।

## এই সংস্করণে আছে
- Login screen-এর UI (এখনো Firebase authentication নয়)
- Dashboard
- নির্ধারিত ৬ সদস্যের তালিকা
- কৃষি, গবাদি পশু, পণ্য/স্টক ও অন্যান্য প্রজেক্টের স্ক্রিন
- বিনিয়োগ, মাসিক জমা, আয়-ব্যয়, গ্রুপ ফান্ড ও পাওনার হিসাবের বিভাগ

## এখনো চালু হয়নি
- Firebase login ও username/password যাচাই
- Firestore-এ ডেটা সংরক্ষণ ও সব ফোনে sync
- Admin-only write permission ও audit log
- প্রকৃত হিসাবের যোগফল, লাভ-ক্ষতি ও বছরশেষে বিনিয়োগ অনুপাতে লাভ বণ্টন
- APK build

`google-services.json` এই ZIP-এ নেই। Firebase সংযোগের পর Firebase Console থেকে পাওয়া ফাইলটি `app/` ফোল্ডারে রাখতে হবে। Service account key বা Admin SDK secret কখনো Android app-এ রাখবেন না।

`firestore.rules` ইচ্ছাকৃতভাবে সব access বন্ধ রেখেছে; নিরাপদ role-based rules যাচাই করে না দেওয়া পর্যন্ত এটি production-এ deploy করবেন না।
