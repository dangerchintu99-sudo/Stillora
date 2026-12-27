# Stillora ProGuard Rules

# Keep Hilt generated classes
-keep class dagger.hilt.** { *; }
-keep class com.stillora.camera.**Hilt*.class { *; }

# Keep Room entities and DAOs
-keep class com.stillora.camera.data.** { *; }

# Keep Compose related
-keep class androidx.compose.** { *; }

# Keep CameraX
-keep class androidx.camera.** { *; }

# Keep ML Kit
-keep class com.google.mlkit.** { *; }

# Keep Coil
-keep class coil.** { *; }

# Keep Okio
-keep class okio.** { *; }

# Keep Kotlin coroutines
-keep class kotlinx.coroutines.** { *; }

# Keep DataStore
-keep class androidx.datastore.** { *; }

# Keep navigation
-keep class androidx.navigation.** { *; }

# Keep Material3
-keep class androidx.compose.material3.** { *; }

# Suppress warnings
-dontwarn dagger.hilt.**
-dontwarn androidx.compose.**
-dontwarn androidx.camera.**
-dontwarn com.google.mlkit.**
-dontwarn coil.**
-dontwarn okio.**
-dontwarn kotlinx.coroutines.**
-dontwarn androidx.datastore.**
-dontwarn androidx.navigation.**

# Preserve annotations
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod

# Keep Parcelable implementations
-keep class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}

# Keep Serializable
-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    !static !transient <fields>;
    !private <fields>;
    !private <methods>;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}