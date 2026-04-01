# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in the SDK directory.

# Keep network related classes
-keep class com.example.ipinfoapp.network.** { *; }
-keep class okhttp3.** { *; }
-keep class okio.** { *; }
