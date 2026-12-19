A simple native app that runs the Chrome dinosaur game in a WebView,
full screen, in any orientation and without an Internet connection.

## Installation

1. Clone the repo then Open the project folder in **Android Studio** (File > Open) and wait for the Gradle
   sync to finish. The first sync downloads everything the build needs.
2. On your phone, enable **Developer options** and **USB debugging**, then connect it
   to your computer.
3. Press **Run**. The app is installed and launched.

To build an APK and install it manually: *Build > Generate App Bundles or APKs > Generate APKs*.
The APK is written to `app/build/outputs/apk/debug/app-debug.apk`. Copy it to your phone and
open it (you will need to allow installing apps from unknown sources).

Requirements: Android Studio Panda (2025.3.1) or later, and a phone running Android 8.0 or later.
The project uses AGP 9.0.1 and Gradle 9.1.0, which run on JDK 17 to 25.

## How to play

- Tap the screen to start and to jump.
- After *game over*, tap again to restart.
- Your high score is kept between games.
- The gear button opens the settings: play in silence and theme (light, dark or auto day/night cycle). Preferences are kept between games.

## Project structure

- `app/src/main/java/com/example/dino/MainActivity.kt`: the activity hosting the WebView.
- `app/src/main/assets/dino/`: the game (HTML, JS, CSS and sprites).

## Certificate signature verification

The SHA-256 digest of the certificate used to sign the app is as follows, and remains constant regardless of the version:

`33654f6430d54f49d43c85d016f4f79a4278d5e4b68103045efbff319321abdc`

The app signature certification can be checked by the following command:

`apksigner verify --verbose --print-certs app-release.apk | grep "Signer #1 certificate SHA-256 digest"`

## Where the game comes from

The game is the standalone version of the Chromium easter egg published at
https://github.com/wayou/t-rex-runner (BSD license).
Changes made for this app:

- Removed the Google Fonts stylesheet and the "Press Space to start" banner.
- After a crash, a tap anywhere on the screen restarts the game.
- The high score is saved in `localStorage`.
- The game appears in its final position as soon as the app opens (it used to start near
  the top and then slide down). To do this, arcade mode is enabled from the start, the intro
  animation uses a clip instead of changing the width, and the CSS transition was removed.
- Rotating the screen no longer pauses the game; it keeps running.

Third-party licenses are listed in [`THIRD_PARTY_NOTICES.md`](THIRD_PARTY_NOTICES.md).

This project is not affiliated with or endorsed by Google. Chrome is a trademark of Google LLC.
