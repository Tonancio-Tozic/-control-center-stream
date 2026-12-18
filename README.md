# 🎛️ Stream Deck Mobile for Twitch & VLC

A native Android application built with **Jetpack Compose** and **Kotlin Coroutines** acting as a custom **Stream Deck**. It enables real-time stream control (Twitch / OBS) and media playback control (VLC / Song Request) via local WiFi HTTP requests.

---

## 🚀 Features

* **🎨 Responsive UI:** Designed with Jetpack Compose (Material 3), 1:1 aspect-ratio card buttons, and category color-coding (VLC / Twitch).
* **🎶 Live Now Playing:** Real-time background polling via Kotlin Coroutines fetching `/player` status every 2 seconds (song title, playback state, queue size).
* **🎚️ Dynamic Volume Slider:** Live Material 3 slider controlling VLC volume from 0% to 100%.
* **⚙️ Configurable IP:** Dynamic local server IP configuration directly from the app without recompiling.
* **⚡ Multithreaded HTTP Networking:** Non-blocking asynchronous network calls using `Dispatchers.IO` and `HttpURLConnection`.

---

## 🛠️ Tech Stack & Architecture

* **Language:** Kotlin
* **UI Framework:** Jetpack Compose + Material 3
* **Architecture:** MVVM (Model-View-ViewModel)
* **State Management:** `StateFlow` & `MutableStateFlow` (Kotlin Flow)
* **Asynchronous Networking:** Kotlin Coroutines (`viewModelScope`, `Dispatchers.IO`), `HttpURLConnection`, `JSONObject`
* **Layouts:** `LazyVerticalGrid` with `GridItemSpan`

---

## 📁 Project Structure

```text
com.tonancio.controlcenterstream/
 ├── models/            # Data Classes (DeckButtonConfig, NowPlayingState, Enums)
 ├── ui/
 │    ├── components/   # Reusable UI components (StreamDeckButton)
 │    ├── [StreamDeckScreen.kt](file:///C:/Users/tafoy/AndroidStudioProjects/ControlCenterStream/app/src/main/java/com/tonancio/controlcenterstream/ui/theme/StreamDeckScreen.kt)     # Main Screen (LazyVerticalGrid + State)
 │    └── [StreamDeckViewModel.kt](file:///C:/Users/tafoy/AndroidStudioProjects/ControlCenterStream/app/src/main/java/com/tonancio/controlcenterstream/ui/theme/StreamDeckViewModel.kt)  # Business logic, Polling & HTTP Client
 └── [MainActivity.kt](file:///C:/Users/tafoy/AndroidStudioProjects/ControlCenterStream/app/src/main/java/com/tonancio/controlcenterstream/MainActivity.kt)    # App Entry Point


🔌 Backend Server API Specification
The app connects to a local Python HTTP server (default port 5000) responding with JSON:
•
GET /player — Returns current player state (title, state, volume, queue_length).
•
GET /pause — Toggles play/pause playback.
•
GET /next — Skips to the next track.
•
GET /volume?level=X — Sets volume to level X.
•
GET /ping — Connectivity ping test.

💻 Setup & Run
1.
Clone this repository.
2.
Open the project in Android Studio.
3.
Ensure your local Python server is running on the same WiFi network.
4.
Build and run on an Android device or emulator.
5.
Enter your PC's IP address (e.g., 192.168.1.10:5000) in the app settings field.


---

### 🚀 Para subir tu README a GitHub:

Una vez guardado el archivo, abre tu terminal y ejecuta estos dos comandos:

```bash
git add README.md
git commit -m "docs: add comprehensive README with architecture overview and API spec"
git push