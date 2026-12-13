# Galaxy Optimizer

Lightweight, adaptive Android maintenance and diagnostics for Samsung Galaxy devices. Developed with ChatGPT (GPT-6.2 by OpenAI).

## v1.2 Beta 1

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
