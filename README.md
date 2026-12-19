# WOLF PLANNER — Android project (MVP)

Personal offline-first planner with a dark navy/blue theme and English + Tamil reminder text.

## Included
- Local SQLite task storage; tasks remain on the device.
- Add tasks and mark them complete.
- Daily 6:00 AM reminder.
- Sunday 8:00 PM weekly review reminder.
- Reminder rescheduling after device reboot or time/time-zone changes.
- Weekly progress poster generated as a PNG in `Pictures/WolfPlanner`.
- Starter missions on first install.

## Build an APK
1. Install Android Studio (Giraffe or newer) and Android SDK Platform 35.
2. Open this `WolfPlanner` folder in Android Studio.
3. Allow Gradle sync to download Android Gradle Plugin 8.6.1.
4. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. The debug APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

## Install and enable reminders
- Install the APK on Android 8.0 or newer.
- Allow notification permission when prompted.
- On Android 12+, allow **Alarms & reminders** exact-alarm access if Android prompts for it. If denied, reminders fall back to inexact delivery and may be delayed by Android battery policies.
- Keep the app installed. Reminders are rescheduled after reboot.

## Notes / current MVP scope
- No account, cloud sync, ads, analytics, or network permission.
- Tasks and progress are stored locally. Uninstalling the app clears its private database.
- Weekly poster currently reports task completion count and percentage. It is automatically generated and saved to `Pictures/WolfPlanner` when the Sunday 8:00 PM reminder fires; it can also be generated from the app button. Study-hour, finance, habit, and career modules are planned next.
- This source project is prepared, but this environment does not have Android SDK/Gradle installed, so a compiled APK cannot be verified here. Build the APK with Android Studio using the steps above.

## Build without owning a computer (GitHub Actions)
This project includes `.github/workflows/build-apk.yml`. You can upload the project folder to a GitHub repository from a browser, open the repository's **Actions** tab, run **Build WOLF PLANNER APK**, then download the `wolf-planner-debug-apk` artifact when the workflow completes. The artifact contains `app-debug.apk`.
