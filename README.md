# ለጌታ መምጣት የተዘጋጁ ሙሽሮች (Mushiraw Yemetal)

ለወጣት ፕሮቴስታንት ክርስቲያኖች የተዘጋጀ የቅድመ ጋብቻ ምክር፣ ጭውውትና የAndroid መተግበሪያ ይዘት Repository።

## ዋና ፋይሎች
- `app/src/main/assets/mushiraw_yemetal_content_2.json` — የ6ቱ ሞጁሎች፣ ትምህርቶች፣ የ5ቱ የፍቅር ቋንቋዎች፣ የአደገኛ ምልክቶች ዝርዝርና የዲጂታል ቃል ኪዳኖች ሙሉ የJSON ይዘት።
- `app/build.gradle.kts` — የAndroid Compose፣ Serialization እና DataStore ጥገኛ ላይብረሪዎች።
- `app/src/main/java/com/mushiraw/yemetal/MainActivity.kt` — የመተግበሪያው መነሻ Activity።
- `app/src/main/java/com/mushiraw/yemetal/model/Models.kt` — የKotlin Serialization Data Classes።
- `app/src/main/java/com/mushiraw/yemetal/data/ContentRepository.kt` — ከAssets ያለ ኢንተርኔት (Offline) ውሂብ የሚያነብ Repository።
- `app/src/main/java/com/mushiraw/yemetal/ui/screens/LoveLanguagesScreen.kt` — የ5ቱ የፍቅር ቋንቋዎች መመዘኛና ማሳያ Jetpack Compose ገጽ።
- `app/src/main/java/com/mushiraw/yemetal/ui/MainAppNavigation.kt` — የ4 ዋና ገጾች (ዛሬ፣ ትምህርቶች፣ ጉዞዬ፣ ኅብረት) አሰሳ።
- `.github/workflows/validate.yml` — የJSON ፋይል ሲቀየር ቅርጹ ትክክል መሆኑን በራስ-ሰር የሚፈትሽ GitHub Action።
