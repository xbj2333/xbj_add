## TemplateDevEnv
_For Kotlin see [TemplateDevEnvKt](https://github.com/CleanroomMC/TemplateDevEnvKt)_

Template workspace for modding Minecraft 1.12.2. Licensed under MIT, it is made for public use.

This project builds with **Java 21**, **Gradle 8.12** + **[RetroFuturaGradle](https://github.com/GTNewHorizons/RetroFuturaGradle) 1.4.2** + **Forge 14.23.5.2847**. Minecraft and mod sources are compiled with a separate **Java 8** toolchain, provisioned automatically when needed.

With **coremod and mixin support** that is easy to configure.

### Instructions:

1. Click `use this template` at the top.
2. Clone the repository that you have created with this template to your local machine.
3. Install JDK 21 and make sure IDEA is using it for Gradle before you sync the project. Verify this by going to IDEA's `Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JVM`. The Gradle daemon JVM criteria also select Java 21 for command-line builds.
4. Open the project folder in IDEA. When prompted, click "Load Gradle Project" as it detects the `build.gradle`, if you weren't prompted, right-click the project's `build.gradle` in IDEA, select `Link Gradle Project`, after completion, hit `Refresh All` in the gradle tab on the right.
5. Run gradle tasks such as `runClient` and `runServer` in the IDEA gradle tab, or use the auto-imported run configurations like `1. Run Client`.

### Building:

Set `JAVA_HOME` to your JDK 21 installation, then run the checked-in Gradle wrapper:

```powershell
.\gradlew.bat build
```

On Linux/macOS, use `./gradlew build`. The distributable mod is `build/libs/gmmmod-1.0.0.jar`; the `-dev` and `-sources` jars are development artifacts. Run `clean build` for a clean rebuild. If Windows reports a locked build file, run `gradlew.bat --stop` before retrying.

### Notes:
- Dependencies script in [gradle/scripts/dependencies.gradle](gradle/scripts/dependencies.gradle), explanations are commented in the file.
- Publishing script in [gradle/scripts/publishing.gradle](gradle/scripts/publishing.gradle).
- When writing Mixins on IntelliJ, it is advisable to use latest [MinecraftDev Fork for RetroFuturaGradle](https://github.com/eigenraven/MinecraftDev/releases).
