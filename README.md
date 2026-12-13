# Galaxy Optimizer

Lightweight, adaptive Android maintenance and diagnostics for Samsung Galaxy J2 Prime, J2 Core, A02, A11 and other compatible Android 6.0+ devices (including non-Samsung phones). Developed with ChatGPT (GPT-6.2 by OpenAI).

Herramienta ligera de mantenimiento y diagnóstico para Samsung Galaxy J2 Prime, J2 Core, A02, A11 y otros dispositivos compatibles con Android 6.0 o superior, incluidas otras marcas.

**[Changelog / Historial de cambios](CHANGELOG.md)** · **[Releases / Descargas](https://github.com/d3elusionn/Galaxy-Optimizer/releases)**

## Supported devices / Dispositivos compatibles

| Device / Dispositivo | Minimum OS / Sistema mínimo de la app | Validation / Validación |
| --- | --- | --- |
| Samsung Galaxy J2 Prime (SM-G532 series) | Android 6.0 | Intended / Prevista |
| Samsung Galaxy J2 Core (SM-J260 series) | Android 8.1 | Intended / Prevista |
| Samsung Galaxy A02 (SM-A022 series) | Android 10 | Intended / Prevista |
| Samsung Galaxy A11 (SM-A115 series) | Android 10 | Intended / Prevista |
| Other Samsung Galaxy and other Android brands | Android 6.0+ | Potential / Potencial |

Minimum Android version for the APK is 6.0 (API 23). The listed phone models are design targets, not a certified device list. Android version and OEM restrictions determine which features work. Physical tests on these models are not yet confirmed.

La versión mínima del APK es Android 6.0 (API 23). Los modelos indicados son objetivos de diseño, no una lista certificada. Las funciones dependen de la versión de Android y de las restricciones del fabricante. Aún no se han confirmado pruebas físicas en estos modelos.

## v1.4 Beta 1

- Eight selectable accent colors plus the original palette. The selected color is saved locally and applies to app controls and widget action/text. Widget progress tint follows the accent on Android 12+ and stays neutral on older versions.
- Color selection uses readable light/dark variants where supported.
- Expanded bilingual device compatibility information.

## v1.3 Beta 1 (retained features)

- Native home-screen widget: used RAM, percentage, refresh and RAM management, plus battery level, temperature and used storage.
- Widget values are snapshots updated manually, on app entry and by Android approximately every 30 minutes. No persistent service or continuous polling.
- Optional one-tap background process cleanup on Android 13 and older, limited to explicitly saved, non-system apps. Configure the selection inside the app. Without a saved selection, the widget opens RAM management. On Android 14+, the button opens management instead. Closing processes may interrupt tasks or notifications; RAM changes do not prove improved performance.
- Interactive My device dashboard with six large summary cards. Tap CPU/GPU, RAM, storage, battery, display or system to see detailed readings; RAM, storage and battery detail screens also link to relevant maintenance actions.
- Spanish and English language selection retained, including widget text.

## v1.2 Beta 1 (retained features)

- Complete Spanish and English app interface, including confirmation dialogs. Follow the system language (Spanish or English fallback) or select a language manually; the preference is stored locally.
- My device dashboard: manufacturer/model, Android version, security patch, build, reported SoC when available, hardware identifier, available CPU cores, supported ABIs, readable CPU maximum frequencies, GPU renderer and OpenGL ES information, RAM, data partition, battery charge/temperature/voltage/current and reported cycles (Android 14+), active display resolution, refresh rate and logical density.
- Hardware readings are snapshots, not live monitoring. Restricted or unavailable data is labeled as such. Older Android versions may provide only a hardware identifier rather than the commercial SoC name. No additional permissions for hardware diagnostics.

## v1.1 Beta 1 (retained features)

- Select individual non-system apps and request background-process termination on Android 6–13, with before/after available RAM measurements. Android may ignore requests or restart processes. The observed difference does not prove a performance improvement.
- Find APK installers, possible .tmp/.temp files or files of at least 5 MB in a selected folder. Preview and select files individually, then confirm bulk deletion. Nothing is selected by default.
- Optional local usage access to measure cache per visible application on Android 8+ and open settings to clear it manually. Android 6–7 offers manual settings instead of cache-size measurements.
- Clear the optimizer's own cache and report the result.
- Automatic model identification, adaptive recommendations, Performance/Balanced/Battery Life profiles, light and dark themes.
- RAM, storage, battery level and temperature diagnostics.
- No root, ads, network permission, third-party runtime libraries or background services.

## Compatibility / Compatibilidad

Minimum Android 6.0 (API 23); target API 35. Intended for Galaxy J2 Prime, J2 Core, A02, A11 and other compatible devices. Physical device testing is pending.

Android 14+ restricts background-process termination to the caller's own app; manual settings are offered instead. Android 11+ may limit the app list and accessible folders. The app cannot directly clear other apps' caches or change CPU settings. Closing processes can interrupt tasks or notifications. APK installers and temporary files may be useful; review them before deleting. The app supports Spanish and English. Optional usage access is used locally only.

## Download / Descargar

Download the APK directly from [Releases](https://github.com/d3elusionn/Galaxy-Optimizer/releases). Beta APKs use a debug signing key; if Android reports a signature conflict, uninstall the previous beta before installing this one (local preferences may be lost).

[GitHub Actions](https://github.com/d3elusionn/Galaxy-Optimizer/actions) builds the APK and runs Android Lint. J2 Core Optimizer remains a separate experimental project.
