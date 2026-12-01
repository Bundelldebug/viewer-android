<div align="center">

<img src="docs/images/icon.png" width="96" alt="Viewer icon">

# Viewer

**A Liquid Glass document, image, and PDF viewer for Android**

Java · Android 8.0+ · AGSL Liquid Glass · PDFBox · Tesseract OCR

[![Latest release](https://img.shields.io/github/v/release/Bundelldebug/viewer-android?label=latest)](https://github.com/Bundelldebug/viewer-android/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/Bundelldebug/viewer-android/total)](https://github.com/Bundelldebug/viewer-android/releases)
[![License](https://img.shields.io/github/license/Bundelldebug/viewer-android)](LICENSE)

[**Download APK**](https://github.com/Bundelldebug/viewer-android/releases/latest) · [All releases](https://github.com/Bundelldebug/viewer-android/releases) · [한국어](README-ko.md)

<table>
<tr>
<td width="30%"><img src="docs/images/preview-home-phone.png" alt="Viewer phone home screen"></td>
<td width="70%"><img src="docs/images/preview-home-fold.png" alt="Viewer foldable home layout"></td>
</tr>
</table>

</div>

> These captures are rendered from the Robolectric UI test suite (`ViewerUiTest`) using sample files (`Aurora_Art`, `Viewer_Guide.pdf`). PDF page bitmaps appear blank in the headless host renderer and have not been verified on physical devices.

## Contents

[Features](#features) · [Install](#install) · [Privacy and network](#privacy-and-network) · [Known limits](#known-limits) · [Build](#build)

## Features

### Home, Shared Inbox and Browse

<table>
<tr>
<td width="33%"><img src="docs/images/preview-home-phone.png" alt="Recent documents grid"></td>
<td width="33%"><img src="docs/images/preview-shared-phone.png" alt="Shared files inbox"></td>
<td width="33%"><img src="docs/images/preview-home-fold.png" alt="Foldable split layout"></td>
</tr>
<tr>
<td align="center">Recent items</td>
<td align="center">Shared inbox</td>
<td align="center">Foldable split view</td>
</tr>
</table>

- Floating glass home layout with quick **New Document** and **Scan Document** actions, grid/list switching, search, and recent history.
- **Shared** tab collects files opened or shared from other apps in one inbox.
- Adaptive layouts across phones, unfolded foldables (right-hand vertical rail), and wide tablets (collapsible sidebar).

### PDF, Images, Rich Documents and Markup

<table>
<tr>
<td width="33%"><img src="docs/images/preview-pdf-phone.png" alt="PDF document viewer"></td>
<td width="33%"><img src="docs/images/preview-image-markup-phone.png" alt="Image markup palette"></td>
<td width="33%"><img src="docs/images/hwpx-rich-rendered.png" alt="Rich HWPX document rendering"></td>
</tr>
<tr>
<td align="center">PDF toolbar &amp; sidebar</td>
<td align="center">Markup palette</td>
<td align="center">HWP / HWPX rich rendering</td>
</tr>
</table>

- **Images**: full-resolution tiling for large images, crop/rotate/flip/adjustments, undo/redo, and vector markup (pen, highlighter, shapes, text, redaction, signature).
- **PDF**: single/continuous/two-page viewing, sidebar thumbnails, page reorder/insert/rotate/delete, password prompt support, search, and clean export.
- **Documents & Media**: HWP / HWPX rich formatting (tables, images, shading, text boxes), DOCX/XLSX/PPTX/CSV/TXT/Markdown, plus native audio/video playback with a floating transport bar.
- **OCR & Printing**: bundled Tesseract 5.5.1 (`eng`/`kor`) text recognition and multi-page Android print adapter.

### Appearance and Themes

<img src="docs/images/phone-settings-g-dark.png" width="320" alt="Dark settings with Glass and Flat styles">

- Choose **A Style** (AGSL Liquid Glass refraction) or **G Style** (flat rounded cards), 8 accent presets including system dynamic color, glass transparency slider, and dark mode.

## Install

**Requires:** Android 8.0 (API 26) or newer

1. Download `Viewer_Android.apk` from the [latest release](https://github.com/Bundelldebug/viewer-android/releases/latest) (or update directly via **State**).
2. Allow installing from your browser or file manager if Android prompts.

> **Self-signed APK.** Play Protect may ask you to confirm installation because the APK is signed with the project's own key. In-app updates verify the download URL (`Bundelldebug/viewer-android`) and match the installed signing certificate SHA-256 before launching the installer.

## Privacy and network

Files, recent history, backups, and preferences remain on your device. There is no telemetry server. Network access is used only when you check for updates:

- **Updates:** GitHub Releases API (`Bundelldebug/viewer-android`) over HTTPS.
- Document/HTML rendering blocks WebView file access and external network requests (`about:blank` + CSP isolation).

## Known limits

- Built cleanly and verified with Robolectric host tests, **not yet tested on physical Android devices** (actual camera scan, SAF file pickers, inter-app drag-and-drop permissions, PDF rasterization output, OCR execution, and Android Print Service are unverified on hardware).
- Please report issues in [Issues](https://github.com/Bundelldebug/viewer-android/issues) with your Android version and reproduction steps.

## Build

Requires JDK 21 and Android SDK Build-Tools 35 (`aapt2`, `d8`, `zipalign`, `apksigner`). Pinned dependencies are verified by checksum inside [`vendor/`](vendor/).

```powershell
powershell -ExecutionPolicy Bypass -File build.ps1
```

Outputs `dist/Viewer_Android.apk`.

## License

[MIT License](LICENSE)

An independent open-source project, not affiliated with Samsung Electronics or Apple Inc. All trademarks and formats mentioned belong to their respective owners.
