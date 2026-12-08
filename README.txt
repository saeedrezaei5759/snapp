Snapp Android project - GitHub Actions build

Requirements:
- JDK 17
- Android SDK platform 35
- Gradle 8.9 (GitHub Actions workflow installs this)
- Android Gradle Plugin 8.7.3

This project intentionally does not contain gradlew / gradle-wrapper.jar.
The included GitHub Actions workflow therefore uses the Gradle 8.9 command
installed by gradle/actions/setup-gradle, rather than running chmod ./gradlew.

To build on GitHub:
1. Upload the CONTENTS of this folder to the root of your GitHub repository.
2. Commit the files to main.
3. Open Actions and run "Build Snapp APK" (or let the push trigger it).
4. Download the Snapp-debug-apk artifact from the successful run.

The installed app label is Snapp. Application ID remains com.example.snappdemo.
