# Horizontal Cylinder Chess

A chess variant where the top and bottom ranks are adjacent. An additional row of pawns protects your King in the other side of the play area.

This game is built using Kotlin Multiplatform + Compose Multiplatform, and it runs on Android, iOS, Web, and Desktop.

## Play

The WASM build of the game can be played at https://deanalvero.github.io/horizontal-cylinder-chess/.

## Build

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Android app: `./gradlew :androidApp:assembleDebug`
- Desktop app:
  - Hot reload: `./gradlew :desktopApp:hotRun --auto`
  - Standard run: `./gradlew :desktopApp:run`
- Web app:
  - Wasm target (faster, modern browsers): `./gradlew :webApp:wasmJsBrowserDevelopmentRun`
  - JS target (slower, supports older browsers): `./gradlew :webApp:jsBrowserDevelopmentRun`
- iOS app: open the [/iosApp](./iosApp) directory in Xcode and run it from there.