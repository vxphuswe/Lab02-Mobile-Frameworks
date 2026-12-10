# Lab 02 – Hello World across Mobile Frameworks

- **Họ tên:** Võ Xuân Phú
- **MSSV:** 24090006
- **Video demo:** <link YouTube/Drive>  <!-- TODO: dán link video -->

Ứng dụng bộ đếm giống nhau trên 3 framework: hiển thị *“Hello World – [Framework]”*, họ tên, MSSV, bộ đếm bắt đầu từ 0 với các nút **+**, **−**, **Reset**; mỗi thao tác cập nhật giao diện ngay.

**Thử thách tự chọn (bonus):**
- Không cho giá trị âm – nút **−** bị vô hiệu khi bộ đếm bằng 0.
- Nhấn giữ (long-press) con số để reset về 0.

| Thư mục | Framework | Ngôn ngữ | File chính | Quản lý state |
|---|---|---|---|---|
| `HelloCompose/` | Jetpack Compose | Kotlin | `app/src/main/java/com/example/hellocompose/MainActivity.kt` | `remember { mutableStateOf(0) }` |
| `hello_flutter/` | Flutter | Dart | `lib/main.dart` | `StatefulWidget` + `setState()` |
| `HelloRN/` | React Native (Expo) | JavaScript | `App.js` | `useState(0)` |

---

## 1. Môi trường

**Máy:** Windows 11 (26H2). Android SDK và máy ảo dùng chung cho cả 3 project.

| Thành phần | Phiên bản / vị trí |
|---|---|
| Android Studio | Rabbit 3 (2026.2.3) |
| Android SDK | `D:\Adroid\Sdk` (đã chuyển từ ổ C sang ổ D) |
| SDK Platform | Android 17.0 (API 37), Android 16 (API 36) |
| Build-Tools / Platform-Tools | 36.0.0 / 37.0.3 |
| Android Emulator | 37.3.10 |
| NDK | 28.2.13676358 (cần cho Flutter) |
| Máy ảo | Pixel 6 – Android 15 (API 35), Google Play x86_64, lưu tại `D:\AndroidAVD` |
| JDK | JetBrains Runtime đi kèm Android Studio |
| Gradle | 9.6.0 |
| Flutter | 3.50.2 (stable) – `D:\dev\flutter` |
| Dart / DevTools | 3.14.2 / 2.61.0 |
| Node.js / npm | v26.15.0 / 11.21.3 – `D:\nodejs` |
| Expo | SDK 58 (`create-expo-app` 5.0.0, template `blank`), chạy bằng Expo Go |
| Editor | Android Studio (Compose), VS Code + extension Flutter/Dart (Flutter, React Native) |

### Biến môi trường đã cấu hình (User variables)

| Biến | Giá trị |
|---|---|
| `ANDROID_HOME` | `D:\Adroid\Sdk` |
| `ANDROID_AVD_HOME` | `D:\AndroidAVD` |
| `PUB_CACHE` | `D:\dev\pub-cache` |
| `Path` (thêm) | `D:\Adroid\Sdk\platform-tools`, `D:\nodejs\`, `D:\dev\flutter\bin` |

---

## 2. Các bước cài đặt và chạy

### 2.1 Jetpack Compose
1. Dùng lại Android Studio + Android SDK từ Lab 01.
2. **New Project → Empty Activity** (mẫu Compose) – Name `HelloCompose`, package `com.example.hellocompose`, Language Kotlin, Min SDK 24.
3. Viết lại `MainActivity.kt`: composable `CounterScreen`, `Header`; state bằng `remember { mutableStateOf(0) }`.
4. Gradle Sync → chọn máy ảo Pixel 6 → **Run**.

### 2.2 React Native (Expo)
1. Cài **Node.js LTS** (v26.15.0) vào `D:\nodejs`, không cài “Tools for Native Modules”.
2. Tạo biến `ANDROID_HOME` và thêm `platform-tools` vào `Path` để Expo tìm thấy máy ảo.
3. Kiểm tra và tạo project:
   ```bash
   node -v
   npm -v
   cd /d D:\Lab02
   npx create-expo-app@latest HelloRN --template blank
   cd HelloRN
   npx expo-doctor        # 20/20 checks passed
   npx expo start         # nhấn "a" để mở trên máy ảo Android (Expo Go)
   ```
4. Viết lại `App.js` với `useState`, `Pressable` (`onPress`, `onLongPress`).
5. **Fast Refresh:** sửa tiêu đề trong `App.js` → lưu → máy ảo cập nhật ngay, bộ đếm giữ nguyên giá trị.

### 2.3 Flutter
1. Tải Flutter SDK bằng Git (máy đã có Git):
   ```bash
   git clone https://github.com/flutter/flutter.git -b stable D:\dev\flutter
   ```
2. Thêm `D:\dev\flutter\bin` vào `Path`, tạo biến `PUB_CACHE=D:\dev\pub-cache`.
3. Android Studio → SDK Manager → SDK Tools → cài **Android SDK Command-line Tools** và **NDK 28.2.13676358**.
4. Kiểm tra môi trường:
   ```bash
   flutter --version
   flutter config --android-sdk D:\Adroid\Sdk
   flutter doctor --android-licenses
   flutter doctor -v        # Flutter ✓, Android toolchain ✓, Connected device ✓
   ```
   (Visual Studio ✗ chỉ cần cho app Windows desktop – không bắt buộc.)
5. Cài extension **Flutter** (Dart Code) cho VS Code.
6. Tạo và chạy project:
   ```bash
   cd /d D:\Lab02
   flutter create hello_flutter
   cd hello_flutter
   flutter devices
   flutter run
   ```
7. Viết lại `lib/main.dart` với `StatefulWidget` + `setState()`; cập nhật `test/widget_test.dart`.
8. **Hot Reload:** sửa tiêu đề → lưu → nhấn `r` trong terminal → *Reloaded 1 of 757 libraries in 530ms*, bộ đếm giữ nguyên giá trị.

---

## 3. Lỗi gặp phải và cách khắc phục

### Lab 01 (Android Java) – môi trường dùng lại cho Lab 02

| # | Lỗi | Nguyên nhân | Cách khắc phục |
|---|---|---|---|
| 1 | `The path 'D:\AndroidProjects\HelloWorld' is not writable` | Ổ D không cho chương trình thường tạo thư mục ở gốc ổ | Tạo thư mục trước bằng File Explorer / chạy Android Studio bằng *Run as administrator* |
| 2 | `Project JDK is not defined` | Chưa chọn JDK cho Gradle | Settings → Build Tools → Gradle → Gradle JVM version 21 |
| 3 | `Could not install Gradle distribution … Connect timed out` | Mạng chậm khi tải `gradle-9.6.0-bin.zip` | Tải zip bằng trình duyệt, sửa `distributionUrl=file\:///D:/Downloads/gradle-9.6.0-bin.zip` |
| 4 | `Not enough space to create userdata partition` | Ổ C chỉ còn ~8 GB, máy ảo cần tối thiểu 6 GB | Tạo biến `ANDROID_AVD_HOME=D:\AndroidAVD` |
| 5 | `There is not enough space on the disk` khi tải system image | Android SDK nằm ở ổ C | Chuyển toàn bộ SDK sang `D:\Adroid\Sdk`, cập nhật *Android SDK Location* |
| 6 | Lỗi ghi `.downloadIntermediates\…asdownload` | Android Studio bị chặn quyền ghi | Chạy Android Studio bằng *Run as administrator*, tải lại qua SDK Manager |

### Lab 02

| # | Framework | Lỗi | Nguyên nhân | Cách khắc phục |
|---|---|---|---|---|
| 7 | React Native | Sau khi cài Node.js xuất hiện cửa sổ *“Tools for Native Modules”* đòi tải ~7 GB | Lỡ tick ô *Automatically install the necessary tools* | Đóng cửa sổ – Expo không cần Python/Visual Studio Build Tools |
| 8 | React Native | `npm error EPERM: operation not permitted, mkdir 'D:\npm-cache'` | Không có quyền tạo thư mục ở gốc ổ D | Tạo thư mục bằng File Explorer, chạy cmd bằng *Run as administrator* |
| 9 | React Native | `where node` trỏ tới `D:\Downloads\node.exe` | Bộ cài Node.js bị chọn nhầm *Destination Folder* là `D:\Downloads` | Chuyển các file Node sang `D:\nodejs`, sửa `Path` (xóa `D:\Downloads`, thêm `D:\nodejs\`) |
| 10 | React Native | `'node' is not recognized` sau khi sửa Path | Thay đổi biến môi trường chưa được lưu / cmd cũ chưa nhận Path mới | Bấm **OK** ở tất cả cửa sổ, mở cmd mới |
| 11 | React Native | Tải Expo Go lên máy ảo rất lâu (~15 phút) | Mạng chậm | Chờ tải xong; các lần sau không phải tải lại |
| 12 | Flutter | `Android sdkmanager did not install NDK 28.2.13676358` → `BUILD FAILED` | Flutter cần NDK đúng phiên bản nhưng không tự cài được | SDK Manager → SDK Tools → *Show Package Details* → NDK (Side by side) → tick `28.2.13676358` → Apply |

---

## 4. So sánh framework

| Tiêu chí | Android Java (Lab 01) | Jetpack Compose | Flutter | React Native (Expo) |
|---|---|---|---|---|
| **Ngôn ngữ** | Java + XML layout | Kotlin | Dart | JavaScript |
| **Công cụ** | Android Studio, Gradle, Android SDK, Emulator | Android Studio, Gradle, Android SDK, Emulator | Flutter SDK, VS Code (Flutter/Dart extension), Android SDK + NDK | Node.js, npm, VS Code, Expo CLI, Expo Go |
| **Độ khó cài đặt** | Khó nhất – SDK, Gradle, máy ảo nặng; gặp nhiều lỗi dung lượng ổ C và mạng | Dễ – dùng lại toàn bộ môi trường Lab 01 | Trung bình – thêm Flutter SDK, PATH, license, Command-line Tools, NDK | Dễ–trung bình – chỉ cần Node.js; lỗi chủ yếu do cấu hình PATH |
| **Cấu trúc dự án** | `java/` (Activity) + `res/layout/*.xml` tách riêng | Chỉ code Kotlin trong `java/`, không cần XML layout | `lib/main.dart`, `test/`, `android/`, `ios/`, `web/`, `windows/`…, `pubspec.yaml` | `App.js`, `index.js`, `app.json`, `package.json`, `assets/`, `node_modules/` |
| **Thành phần UI** | View: `TextView`, `Button`, `FloatingActionButton` | Composable: `Text`, `Button`, `OutlinedButton`, `Column`, `Row`, `Scaffold` | Widget: `Text`, `FilledButton`, `OutlinedButton`, `Column`, `Row`, `Scaffold`, `AppBar` | Component: `View`, `Text`, `Pressable`, `StyleSheet` |
| **Xử lý sự kiện** | `setOnClickListener`, `android:onClick`, `implements OnClickListener`, lambda | Tham số `onClick = { … }`, `detectTapGestures(onLongPress)` | `onPressed: …`, `GestureDetector(onLongPress: …)` | `onPress={…}`, `onLongPress={…}` |
| **Quản lý trạng thái** | Biến trong Activity + gọi `setText()` thủ công | `remember { mutableStateOf(0) }` – UI tự recompose | `StatefulWidget` + `setState()` | Hook `useState()` |
| **Hot Reload / Fast Refresh** | Không – phải build lại app | Live Edit / Compose Preview trong Android Studio | Hot Reload (`r`) ~0.5 giây, giữ nguyên state | Fast Refresh tự động khi lưu file, giữ nguyên state |
| **Nền tảng hỗ trợ** | Android | Android (Compose Multiplatform: iOS, Desktop, Web) | Android, iOS, Web, Windows, macOS, Linux | Android, iOS, Web (qua Expo) |
| **Trải nghiệm** | Code dài, phải `findViewById` và cập nhật UI thủ công; build chậm | Code gọn, UI tự cập nhật theo state; build lần đầu ~1 phút | Hot Reload rất nhanh; build Android lần đầu lâu (~12 phút, phải cài NDK) | Viết JS quen thuộc, Fast Refresh tiện; chạy bằng Expo Go không cần build native |


### Framework nào dễ cài đặt nhất? Dễ lập trình nhất?
- **Dễ cài đặt nhất:** Jetpack Compose vì dùng lại toàn bộ Android Studio + SDK từ Lab 01, không cần cài thêm gì. Nếu so các framework phải cài mới thì React Native (Expo) dễ hơn Flutter: chỉ cần Node.js, `npx expo-doctor` báo 20/20 và chạy ngay bằng Expo Go.
- **Dễ lập trình nhất:** Flutter. Toàn bộ giao diện và logic nằm trong một file `main.dart`, widget có sẵn (`FilledButton`, `OutlinedButton`, `GestureDetector`) đủ đẹp mà không phải tự viết style, chỉ cần gọi `setState()` là giao diện cập nhật. Hot Reload dưới 1 giây giúp sửa giao diện và thấy kết quả ngay mà không mất giá trị bộ đếm. Jetpack Compose cũng gọn gàng tương tự nhưng mỗi lần chạy phải chờ Gradle build lâu hơn.

### Gặp lỗi gì và khắc phục thế nào?
Xem mục 3. Lỗi của em chủ yếu đến từ **môi trường máy**, không phải từ code:
- Ổ C gần hết dung lượng → chuyển Android SDK, máy ảo, Node.js, Flutter, cache sang ổ D.
- Cấu hình **PATH / biến môi trường** sai hoặc chưa lưu → kiểm tra bằng `where node`, `echo %PATH%`, luôn mở cmd mới sau khi sửa.
- Thiếu thành phần SDK (NDK, Command-line Tools) → cài qua SDK Manager.
- Mạng chậm khi tải Gradle / Expo Go → tải thủ công hoặc chờ.

### Chọn framework nào cho đồ án cuối kỳ? Vì sao?
Em chọn **Flutter** cho đồ án cuối kỳ vì:
1. **Một mã nguồn chạy nhiều nền tảng** – Android, iOS, Web và Desktop; `flutter doctor` cho thấy máy em đã chạy được Android, Web (Chrome/Edge) và Windows.
2. **Hot Reload rất nhanh** (~0.3–0.5 giây) và giữ nguyên state, giúp thiết kế giao diện và sửa lỗi nhanh hơn nhiều so với build lại như Android Java.
3. **Bộ widget Material 3 phong phú**, giao diện đồng nhất trên mọi thiết bị; tài liệu chính thức và thư viện trên pub.dev đầy đủ.
4. Sau khi cài đặt xong, môi trường ổn định: `flutter doctor -v` kiểm tra rõ ràng từng thành phần nên dễ phát hiện và sửa lỗi.

---

## 5. Ảnh minh chứng

### Jetpack Compose
![SDK Platforms](screenshots/compose-sdk-platforms.png)
![SDK Tools](screenshots/compose-sdk-tools.png)
![Build successful](screenshots/compose-build-success.png)
![Compose app](screenshots/compose-app.png)

### React Native (Expo)
![node -v, npm -v](screenshots/node-npm.png)
![expo-doctor](screenshots/expo-doctor.png)
![expo start](screenshots/expo-start.png)
![React Native app](screenshots/rn-app.png)
![Fast Refresh đang bật](screenshots/rn-fast-refresh-on.png)

### Flutter
![flutter --version](screenshots/flutter-version.png)
![flutter doctor -v](screenshots/flutter-doctor.png)
![flutter devices](screenshots/flutter-devices.png)
![flutter run](screenshots/flutter-run.png)
![Flutter app](screenshots/flutter-app.png)
![Hot Reload](screenshots/flutter-hot-reload.png)
![Lỗi NDK](screenshots/flutter-error-ndk.png)
