# R8 / ProGuard rules for the release build.
# Game files (game.json) are read and written with Jackson, which uses reflection on
# the data classes below, so they must keep their names, fields and constructors.
-keepattributes Signature,InnerClasses,EnclosingMethod,*Annotation*,RuntimeVisibleAnnotations,RuntimeVisibleParameterAnnotations,AnnotationDefault
-keep class kotlin.Metadata { *; }

-keep class com.bulrog59.ciste2dot0.gamedata.** { *; }
-keep class com.bulrog59.ciste2dot0.game.management.GameMetaData { *; }
-keep class com.bulrog59.ciste2dot0.scenes.**.*Option* { *; }
-keep class com.bulrog59.ciste2dot0.scenes.detector.DetectorReferences { *; }
-keep class com.bulrog59.ciste2dot0.scenes.rules.Rule { *; }
-keep class com.bulrog59.ciste2dot0.scenes.rules.RuleKey { *; }
-keepclassmembers enum com.bulrog59.ciste2dot0.** { *; }

# ResourceManager looks up raw resources by name through reflection on R.raw.
-keep class com.bulrog59.ciste2dot0.R$raw { *; }

# OpenCV's native code calls back into these Java classes by name.
-keep class org.opencv.** { *; }

# Optional Jackson dependencies that do not exist on Android.
-dontwarn java.beans.**
-dontwarn javax.xml.**
-dontwarn org.w3c.dom.bootstrap.**
