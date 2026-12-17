# NoxGram v2.0

**NoxGram** is a clean, lightweight, open-source third-party Telegram client for Android built directly on the official [Telegram for Android](https://github.com/TelegramMessenger/Telegram-Android) (v13.4.6, GPLv2/GPLv3), designed for fast startup on all Android devices (Android 6.0–16, both 32-bit `armeabi-v7a` and 64-bit `arm64-v8a`).

## Features

- **Separate Package ID (`com.noxgram.messenger`):** Installs side-by-side with official Telegram & Nekogram.
- **Custom Obsidian Icon & Dark Splash Screen:** Clean matte-black paper plane design.
- **Nox Settings** (accessible right at the top of Settings):
  - **Ghost Mode (Stealth):** Suppresses read receipts (`readHistory`), typing indicators (`setTyping`), story views (`readStories`), and keeps your status offline.
  - **Allow Screenshots (Anti-Scam):** Disables `FLAG_SECURE` in chats, Photo Viewer, Secret Media Viewer, and Story Viewer so you can capture scam evidence.
  - **Forced Copy:** Allows copying text from protected chats and channels.
  - **Confirm Before Call (Anti-Kepencet):** Prompts before placing voice or video calls.

## License

Licensed under the GNU General Public License. Based on [TelegramMessenger/Telegram-Android](https://github.com/TelegramMessenger/Telegram-Android).
