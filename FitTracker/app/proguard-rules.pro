# Hilt
-keep class dagger.hilt.internal.** { *; }
-keep class * extends android.app.Application { *; }
-keep class dagger.hilt.android.internal.managers.** { *; }
-keep class * { @dagger.hilt.android.internal.lifecycle.DefaultActivityViewModelFactory *; }

# Room
-keep class androidx.room.** { *; }
-keep class * extends androidx.room.RoomDatabase { *; }