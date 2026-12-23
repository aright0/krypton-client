-dontshrink
-dontoptimize
-dontwarn **
-dontnote **
-verbose
-keepattributes Signature,Exceptions,*Annotation*,InnerClasses

-keep class dev.krypton.client.KryptonClient { *; }
-keep class dev.krypton.client.mixin.** { *; }

-repackageclasses 'dev.krypton.client'
