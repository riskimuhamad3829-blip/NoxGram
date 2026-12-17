# NoxGram

**NoxGram** is a custom open-source third-party Telegram client for Android (based on [Nagram](https://github.com/NextAlone/Nagram) / NekoX / Telegram for Android, licensed under GPLv3), connected directly to Telegram's official servers with dark-first defaults, privacy controls, and anti-scam evidence tools.

## Key Features (v1)

- **Distinct Identity & Side-by-Side Install:** Package ID `com.noxgram.messenger` with custom obsidian dark paper-plane icon and **Nox Settings** menu—installs alongside official Telegram and Nekogram without conflicts.
- **Nox Dark & Clean UI (Default):** Launches in Dark (Night) theme by default, hides phone number in drawer, disables Stories clutter, and displays User ID & Data Center (DC) on profiles.
- **Nox Privacy Toggle (Stealth / Ghost Mode):** Quick Ghost Mode toggle directly in the side drawer to control read receipts, online status, and typing/recording indicators.
- **Anti-Kepencet Protection (Default):** Confirmation dialogs enabled by default before placing calls or sending voice/video notes.
- **Allow Screenshots (Bypass `FLAG_SECURE`):** Enabled by default (toggleable in **Nox Settings -> Experimental**) along with **Forced Copy**, allowing screenshots and text copy in protected chats/channels/stories for scam evidence.
- **Zero Telemetry:** Sentry telemetry disabled.

## Building the APK with GitHub Actions

1. Obtain your free Telegram API credentials (`API_ID` and `API_HASH`) from [https://my.telegram.org](https://my.telegram.org).
2. In this GitHub repository, open **Settings → Secrets and variables → Actions** and add:
   - `TELEGRAM_APP_ID`
   - `TELEGRAM_APP_HASH`
3. Go to the **Actions** tab → **Build NoxGram APK** → click **Run workflow**.
4. Once complete, download **`NoxGram-APK-arm64-v8a`** from the workflow run's **Artifacts** section and install the `.apk` on your Android phone.

## License

Licensed under the [GNU General Public License v3.0](LICENSE). Based on [NextAlone/Nagram](https://github.com/NextAlone/Nagram) and [TelegramMessenger/Telegram-Android](https://github.com/TelegramMessenger/Telegram-Android).
