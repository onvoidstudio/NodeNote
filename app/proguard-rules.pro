# NodeNote ProGuard Rules

# Release 빌드에서 디버그 로그 제거
-assumenosideeffects class android.util.Log {
    public static int v(...);
    public static int d(...);
}

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *

# Hilt
-keep class dagger.hilt.** { *; }
