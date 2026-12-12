# Galaxy Optimizer

Lightweight, adaptive Android maintenance and diagnostics for Samsung Galaxy devices. Developed with ChatGPT (GPT-6.2 by OpenAI).

## Features / Funciones

- Automatic device identification, Android version and actual available memory/storage readings.
- RAM, storage, battery charge and battery temperature diagnostics.
- Performance, Balanced and Battery Life profiles: guided recommendations, not automatic system modifications.
- Installed user app and APK size listing with links to Android app settings.
- Large file scanner for a user-selected folder (up to 3,000 entries), with explicit confirmation before deleting.
- Light and dark themes and locally stored preferences.
- Native Java, no third-party runtime libraries, no root, ads, network permission or background services.

La interfaz de esta primera versión está en español. Los perfiles recomiendan ajustes según los recursos del equipo. No aumentan la memoria RAM, no cambian la frecuencia del procesador ni eliminan cachés de otras aplicaciones automáticamente.

## Compatibility / Compatibilidad

Minimum Android 6.0 (API 23); target API 35. Intended for the Galaxy J2 Prime, J2 Core, A02, A11 and other devices running a compatible Android version. Physical device testing is pending.

On Android 11 and newer, the local app manager lists visible applications, including apps with launcher activities, using Android package visibility rules. No broad package visibility permission is requested. No app inventory or diagnostic data is transmitted. The file scanner uses Android's Storage Access Framework; some folders are restricted on newer Android versions.

## Download / Descargar

Open [GitHub Actions](https://github.com/d3elusionn/Galaxy-Optimizer/actions), select a successful **Compilar APK** run and download **Galaxy-Optimizer-APK** under Artifacts. Extract the ZIP and install the debug APK. Builds are for testing; a stable release signing key is not yet configured.

## Build

GitHub Actions uses Java 17, Gradle 8.9 and Android SDK 35 to assemble the APK and run Android Lint. Passing a build is not equivalent to testing on physical devices.

J2 Core Optimizer remains a separate experimental project.
