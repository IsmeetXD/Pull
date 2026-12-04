<div align="center">

<img src="Pull.png" width="160" height="160" align="center">

# Pull

### A powerful, modern video/audio downloader for Android

[![GitHub release (latest by date)](https://img.shields.io/github/v/release/IsmeetXD/Pull?color=black&label=Stable&logo=github)](https://github.com/IsmeetXD/Pull/releases/latest/)
[![GitHub Repo stars](https://img.shields.io/github/stars/IsmeetXD/Pull?style=flat&logo=github&color=%23f8e444)](https://github.com/IsmeetXD/Pull/stargazers)
[![Supported-Sites](https://img.shields.io/badge/Sites-9cf?style=flat&label=Supported)](https://github.com/yt-dlp/yt-dlp/blob/master/supportedsites.md)

</div>

## 📖 Features

- **Broad Platform Support:** Download from YouTube, Twitter, Instagram, Reddit, and thousands of other websites supported by [yt-dlp](https://github.com/yt-dlp/yt-dlp).
- **High-Speed Downloads:** Accelerated multi-connection downloading via [aria2c](https://github.com/aria2/aria2).
- **Media Conversion:** Automatically extract audio or convert video formats post-download using bundled FFmpeg.
- **Modern UI:** Built from the ground up using Kotlin, Jetpack Compose, and [Material Design 3](https://m3.material.io/) for a beautiful, responsive user experience.
- **Customizable:** Wide array of settings for download formats, quality preferences, and naming templates.

## ⬇️ Download

For most devices, it is recommended to install the **arm64-v8a** version of the APK.

- Download the latest stable version from [GitHub releases](https://github.com/IsmeetXD/Pull/releases/latest)

## 🛠 Building the Project

To build Pull locally, you will need **JDK 21** and the latest version of Android Studio.

1. **Clone the repository:**
   ```bash
   git clone https://github.com/IsmeetXD/Pull.git
   cd Pull
   ```

2. **Build the APK (Fdroid Debug):**
   ```bash
   ./gradlew assembleFdroidDebug
   ```
   The compiled APK will be available in the `app/build/outputs/apk/fdroid/debug/` directory.

## 🧱 Dependencies

Pull relies on a custom fork of `youtubedl-android` to handle media extraction and downloading:
- [IsmeetXD/youtubedl-android](https://github.com/IsmeetXD/youtubedl-android)
- [yt-dlp/yt-dlp](https://github.com/yt-dlp/yt-dlp)

*Custom Maven Artifacts used in this project:*
- `io.github.ismeetxd.youtubedl-android:library`
- `io.github.ismeetxd.youtubedl-android:ffmpeg`
- `io.github.ismeetxd.youtubedl-android:aria2c`

## 📃 License

This project is open-source and available under the standard open-source licenses corresponding to its upstream dependencies.

<div align="right">
<table><td>
<a href="#start-of-content">👆 Scroll to top</a>
</td></table>
</div>
