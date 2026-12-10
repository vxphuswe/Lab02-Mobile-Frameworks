# Lab 02 – Hello World across Mobile Frameworks

<p>
  <img alt="Jetpack Compose" src="https://img.shields.io/badge/Jetpack%20Compose-Kotlin-7F52FF?logo=jetpackcompose&logoColor=white">
  <img alt="Flutter" src="https://img.shields.io/badge/Flutter-3.50.2-02569B?logo=flutter&logoColor=white">
  <img alt="React Native" src="https://img.shields.io/badge/React%20Native-Expo%20SDK%2058-61DAFB?logo=react&logoColor=black">
  <img alt="Android" src="https://img.shields.io/badge/Android-15%20(API%2035)-3DDC84?logo=android&logoColor=white">
</p>

| | |
|---|---|
| **Môn học** | Mobile Programming – Lập trình di động |
| **Bài** | Lab 02 – Hello World trên nhiều nền tảng di động (bài tập cá nhân) |
| **Họ tên** | Võ Xuân Phú |
| **MSSV** | 24090006 |
| **Video demo** | [▶ Xem video trên Google Drive](https://drive.google.com/file/d/12LJPRzEEXK4sv2iaydcAfxbUOGJCdtRj/view?usp=sharing) |
| **Repository** | [github.com/vxphuswe/Lab02-Mobile-Frameworks](https://github.com/vxphuswe/Lab02-Mobile-Frameworks) |

---

## Mục lục
1. [Giới thiệu](#1-giới-thiệu)
2. [Cấu trúc repository](#2-cấu-trúc-repository)
3. [Môi trường phát triển](#3-môi-trường-phát-triển)
4. [Cài đặt và chạy từng project](#4-cài-đặt-và-chạy-từng-project)
5. [Mã nguồn chính](#5-mã-nguồn-chính)
6. [Lỗi gặp phải và cách khắc phục](#6-lỗi-gặp-phải-và-cách-khắc-phục)
7. [So sánh framework](#7-so-sánh-framework)
8. [Trả lời câu hỏi](#8-trả-lời-câu-hỏi)
9. [Ảnh minh chứng](#9-ảnh-minh-chứng)
10. [Video demo](#10-video-demo)

---

## 1. Giới thiệu

Cùng một ứng dụng **bộ đếm** được xây dựng trên 3 framework. Tất cả chạy trên **máy tính cá nhân** và **máy ảo Android**, không dùng môi trường online (DartPad, Expo Snack).

**Yêu cầu chung (đã hoàn thành ở cả 3 app):**
- ✅ Hiển thị **“Hello World – [Tên framework]”**, họ tên và MSSV
- ✅ Bộ đếm bắt đầu từ **0**
- ✅ Nút **+** (tăng 1), **−** (giảm 1), **Reset** (về 0)
- ✅ Giao diện cập nhật ngay sau mỗi thao tác
- ✅ Chạy trên máy ảo Android (Pixel 6 – Android 15, API 35)

**Thử thách tự chọn (bonus):**
- ⭐ **Không cho giá trị âm**: nút **−** tự vô hiệu khi bộ đếm bằng 0
- ⭐ **Nhấn giữ (long-press)** vào con số để reset về 0

---

## 2. Cấu trúc repository

```
Lab02-Mobile-Frameworks/
├── HelloCompose/                 # Jetpack Compose (Kotlin) – Android Studio
│   └── app/src/main/java/com/example/hellocompose/MainActivity.kt
├── hello_flutter/                # Flutter (Dart)
│   ├── lib/main.dart
│   └── test/widget_test.dart
├── HelloRN/                      # React Native + Expo (JavaScript)
│   └── App.js
├── screenshots/                  # Ảnh minh chứng cài đặt và chạy app
├── .gitignore
└── README.md
```

| Thư mục | Framework | Ngôn ngữ | File chính | Quản lý state | Sự kiện |
|---|---|---|---|---|---|
| `HelloCompose/` | Jetpack Compose | Kotlin | `MainActivity.kt` | `remember { mutableStateOf(0) }` | `onClick`, `detectTapGestures(onLongPress)` |
| `hello_flutter/` | Flutter | Dart | `lib/main.dart` | `StatefulWidget` + `setState()` | `onPressed`, `GestureDetector(onLongPress)` |
| `HelloRN/` | React Native (Expo) | JavaScript | `App.js` | `useState(0)` | `onPress`, `onLongPress` |

---

## 3. Môi trường phát triển

**Máy:** Windows 11 (26H2). Android SDK và máy ảo **dùng chung** cho cả 3 project.

| Thành phần | Phiên bản / vị trí |
|---|---|
| Android Studio | Rabbit 3 (2026.2.3) |
| Android SDK | `D:\Adroid\Sdk` (đã chuyển từ ổ C sang ổ D) |
| SDK Platform | Android 17.0 (API 37), Android 16 (API 36) |
| Build-Tools / Platform-Tools | 36.0.0 / 37.0.3 |
| Android Emulator | 37.3.10 |
| NDK | 28.2.13676358 (bắt buộc cho Flutter) |
| Máy ảo | Pixel 6 – Android 15 (API 35), Google Play x86_64, lưu tại `D:\AndroidAVD` |
| JDK | JetBrains Runtime đi kèm Android Studio |
| Gradle | 9.6.0 |
| Flutter / Dart / DevTools | 3.50.2 (stable) / 3.14.2 / 2.61.0 – `D:\dev\flutter` |
| Node.js / npm | v26.15.0 / 11.21.3 – `D:\nodejs` |
| Expo | SDK 58 (`create-expo-app` 5.0.0, template `blank`), chạy bằng Expo Go |
| Git | `D:\Git` |
| Editor | Android Studio (Compose) · VS Code + extension **Flutter / Dart** (Flutter, React Native) |

### Biến môi trường đã cấu hình (User variables)

| Biến | Giá trị | Mục đích |
|---|---|---|
| `ANDROID_HOME` | `D:\Adroid\Sdk` | Expo / Flutter tìm Android SDK |
| `ANDROID_AVD_HOME` | `D:\AndroidAVD` | Lưu máy ảo ở ổ D (ổ C không đủ dung lượng) |
| `PUB_CACHE` | `D:\dev\pub-cache` | Thư viện Flutter tải về ổ D |
| `Path` (thêm) | `D:\Adroid\Sdk\platform-tools`, `D:\nodejs\`, `D:\dev\flutter\bin` | Gọi `adb`, `node`, `npm`, `flutter` từ terminal |

---

## 4. Cài đặt và chạy từng project

### 4.1 Jetpack Compose

1. Dùng lại Android Studio + Android SDK từ Lab 01.
2. **New Project → Empty Activity** (mẫu Compose) – Name `HelloCompose`, package `com.example.hellocompose`, Language Kotlin, Min SDK 24.
3. Viết lại `MainActivity.kt` (composable `CounterScreen`, `Header`; state bằng `remember { mutableStateOf(0) }`).
4. Gradle Sync → chọn máy ảo **Pixel 6 API 35** → **Run ▶**.

```bash
# hoặc build bằng dòng lệnh
cd HelloCompose
gradlew assembleDebug
```

### 4.2 Flutter

1. Tải Flutter SDK bằng Git (máy đã có Git):
   ```bash
   git clone https://github.com/flutter/flutter.git -b stable D:\dev\flutter
   ```
2. Thêm `D:\dev\flutter\bin` vào `Path`, tạo biến `PUB_CACHE=D:\dev\pub-cache`.
3. Android Studio → SDK Manager → **SDK Tools** → cài **Android SDK Command-line Tools** và **NDK (Side by side) 28.2.13676358**.
4. Kiểm tra môi trường:
   ```bash
   flutter --version
   flutter config --android-sdk D:\Adroid\Sdk
   flutter doctor --android-licenses
   flutter doctor -v        # Flutter ✓ · Android toolchain ✓ · Connected device ✓
   ```
   > Dòng *Visual Studio ✗* chỉ cần khi làm app Windows desktop, đề bài không bắt buộc.
5. Cài extension **Flutter** (Dart Code) cho VS Code.
6. Tạo và chạy project:
   ```bash
   cd /d D:\Lab02
   flutter create hello_flutter
   cd hello_flutter
   flutter devices
   flutter run
   ```
7. **Hot Reload:** sửa code → lưu → nhấn `r` trong terminal → *Reloaded 1 of 757 libraries in 530ms*, bộ đếm **giữ nguyên giá trị**.
8. Chạy kiểm thử widget: `flutter test`.

### 4.3 React Native (Expo)

1. Cài **Node.js LTS** (v26.15.0) vào `D:\nodejs` (không cài “Tools for Native Modules”).
2. Tạo biến `ANDROID_HOME` và thêm `platform-tools` vào `Path` để Expo tìm thấy máy ảo.
3. Kiểm tra và tạo project:
   ```bash
   node -v
   npm -v
   cd /d D:\Lab02
   npx create-expo-app@latest HelloRN --template blank
   cd HelloRN
   npx expo-doctor        # 20/20 checks passed. No issues detected!
   npx expo start         # nhấn "a" để mở trên máy ảo Android (Expo Go)
   ```
4. **Fast Refresh:** sửa `App.js` → lưu → máy ảo cập nhật ngay, bộ đếm giữ nguyên giá trị (Fast Refresh bật mặc định trong menu Expo Go).

> Clone repo về máy khác: chạy `npm install` trong `HelloRN/` và `flutter pub get` trong `hello_flutter/` trước khi chạy.

---

## 5. Mã nguồn chính

<details>
<summary><b>Jetpack Compose – state & sự kiện</b></summary>

```kotlin
@Composable
fun CounterScreen(modifier: Modifier = Modifier) {
    var count by remember { mutableStateOf(0) }
    // ...
    Text(
        text = count.toString(),
        modifier = Modifier.pointerInput(Unit) {
            detectTapGestures(onLongPress = { count = 0 })   // bonus: nhấn giữ để reset
        }
    )
    Row {
        Button(onClick = { count-- }, enabled = count > 0) { Text("−") }   // bonus: không âm
        OutlinedButton(onClick = { count = 0 }) { Text("Reset") }
        Button(onClick = { count++ }) { Text("+") }
    }
}
```
</details>

<details>
<summary><b>Flutter – StatefulWidget + setState()</b></summary>

```dart
class _CounterPageState extends State<CounterPage> {
  int _count = 0;

  void _increment() => setState(() => _count++);
  void _decrement() { if (_count > 0) setState(() => _count--); }   // bonus: không âm
  void _reset() => setState(() => _count = 0);

  // GestureDetector(onLongPress: _reset, child: Text('$_count'))     // bonus: nhấn giữ
  // FilledButton(onPressed: _count > 0 ? _decrement : null, ...)
}
```
</details>

<details>
<summary><b>React Native – useState() + onPress</b></summary>

```javascript
export default function App() {
  const [count, setCount] = useState(0);
  return (
    <View style={styles.container}>
      <Pressable onLongPress={() => setCount(0)}>                {/* bonus: nhấn giữ */}
        <Text style={styles.count}>{count}</Text>
      </Pressable>
      <CounterButton label="−" disabled={count === 0}             // bonus: không âm
        onPress={() => setCount((c) => Math.max(0, c - 1))} />
      <CounterButton label="Reset" outline onPress={() => setCount(0)} />
      <CounterButton label="+" onPress={() => setCount((c) => c + 1)} />
    </View>
  );
}
```
</details>

---

## 6. Lỗi gặp phải và cách khắc phục

### Lab 01 (Android Java) – môi trường dùng lại cho Lab 02

| # | Lỗi | Nguyên nhân | Cách khắc phục |
|---|---|---|---|
| 1 | `The path 'D:\AndroidProjects\HelloWorld' is not writable` | Chương trình thường không được tạo thư mục ở gốc ổ D | Tạo thư mục trước bằng File Explorer / chạy Android Studio bằng *Run as administrator* |
| 2 | `Project JDK is not defined` | Chưa chọn JDK cho Gradle | Settings → Build Tools → Gradle → Gradle JVM version 21 |
| 3 | `Could not install Gradle distribution … Connect timed out` | Mạng chậm khi tải `gradle-9.6.0-bin.zip` | Tải zip bằng trình duyệt, sửa `distributionUrl=file\:///D:/Downloads/gradle-9.6.0-bin.zip` |
| 4 | `Not enough space to create userdata partition` | Ổ C chỉ còn ~8 GB, máy ảo cần tối thiểu 6 GB | Tạo biến `ANDROID_AVD_HOME=D:\AndroidAVD` |
| 5 | `There is not enough space on the disk` khi tải system image | Android SDK nằm ở ổ C | Chuyển toàn bộ SDK sang `D:\Adroid\Sdk`, cập nhật *Android SDK Location* |
| 6 | Lỗi ghi `.downloadIntermediates\…asdownload` | Android Studio bị chặn quyền ghi | Chạy Android Studio bằng *Run as administrator*, tải lại qua SDK Manager |

### Lab 02

| # | Framework | Lỗi | Nguyên nhân | Cách khắc phục |
|---|---|---|---|---|
| 7 | React Native | Cửa sổ *“Tools for Native Modules”* đòi tải ~7 GB sau khi cài Node.js | Lỡ tick ô *Automatically install the necessary tools* | Đóng cửa sổ – Expo không cần Python / Visual Studio Build Tools |
| 8 | React Native | `npm error EPERM: operation not permitted, mkdir 'D:\npm-cache'` | Không có quyền tạo thư mục ở gốc ổ D | Tạo thư mục bằng File Explorer, chạy cmd bằng *Run as administrator* |
| 9 | React Native | `where node` trỏ tới `D:\Downloads\node.exe` | Bộ cài Node.js bị chọn nhầm *Destination Folder* là `D:\Downloads` | Chuyển các file Node sang `D:\nodejs`, sửa `Path` (bỏ `D:\Downloads`, thêm `D:\nodejs\`) |
| 10 | React Native | `'node' is not recognized` sau khi sửa Path | Biến môi trường chưa được lưu / cmd cũ chưa nhận Path mới | Bấm **OK** ở tất cả cửa sổ, mở cmd mới |
| 11 | React Native | Tải Expo Go lên máy ảo mất ~15 phút | Mạng chậm | Chờ tải xong; các lần sau không phải tải lại |
| 12 | Flutter | `Android sdkmanager did not install NDK 28.2.13676358` → `BUILD FAILED` | Flutter cần NDK đúng phiên bản nhưng không tự cài được | SDK Manager → SDK Tools → *Show Package Details* → NDK (Side by side) → tick `28.2.13676358` → Apply |
| 13 | Flutter / RN | `flutter run` → *No pubspec.yaml file found* | Chạy lệnh ở `D:\Lab02` thay vì trong thư mục project | `cd hello_flutter` (hoặc `cd HelloRN`) trước khi chạy |
| 14 | VS Code | *Failed to save 'App.js': Insufficient permissions* | Project tạo bằng cmd Administrator, VS Code mở bằng quyền thường | Mở VS Code bằng *Run as administrator* |

**Bài học rút ra:** phần lớn lỗi đến từ **môi trường máy** (ổ C đầy, PATH sai, quyền ghi, mạng chậm) chứ không phải từ code. Cách xử lý hiệu quả: chuyển SDK / máy ảo / Node / Flutter / cache sang ổ D, kiểm tra bằng `where node`, `echo %PATH%`, `flutter doctor -v`, `npx expo-doctor`, và luôn mở terminal mới sau khi sửa biến môi trường.

---

## 7. So sánh framework

| Tiêu chí | Android Java (Lab 01) | Jetpack Compose | Flutter | React Native (Expo) |
|---|---|---|---|---|
| **Ngôn ngữ** | Java + XML layout | Kotlin | Dart | JavaScript |
| **Công cụ** | Android Studio, Gradle, Android SDK, Emulator | Android Studio, Gradle, Android SDK, Emulator | Flutter SDK, VS Code (Flutter/Dart), Android SDK + NDK | Node.js, npm, VS Code, Expo CLI, Expo Go |
| **Độ khó cài đặt** | Khó nhất – SDK, Gradle, máy ảo nặng; nhiều lỗi dung lượng ổ C và mạng | Dễ – dùng lại toàn bộ môi trường Lab 01 | Trung bình – thêm Flutter SDK, PATH, license, Command-line Tools, NDK | Dễ – trung bình – chỉ cần Node.js; lỗi chủ yếu do cấu hình PATH |
| **Cấu trúc dự án** | `java/` (Activity) + `res/layout/*.xml` tách riêng | Chỉ code Kotlin, không cần XML layout | `lib/main.dart`, `test/`, `android/`, `ios/`, `web/`, `windows/`…, `pubspec.yaml` | `App.js`, `index.js`, `app.json`, `package.json`, `assets/`, `node_modules/` |
| **Thành phần UI** | View: `TextView`, `Button`, `FloatingActionButton` | Composable: `Text`, `Button`, `OutlinedButton`, `Column`, `Row`, `Scaffold` | Widget: `Text`, `FilledButton`, `OutlinedButton`, `Column`, `Row`, `Scaffold`, `AppBar` | Component: `View`, `Text`, `Pressable`, `StyleSheet` |
| **Xử lý sự kiện** | `setOnClickListener`, `android:onClick`, `implements OnClickListener`, lambda | `onClick = { … }`, `detectTapGestures(onLongPress)` | `onPressed: …`, `GestureDetector(onLongPress: …)` | `onPress={…}`, `onLongPress={…}` |
| **Quản lý trạng thái** | Biến trong Activity + gọi `setText()` thủ công | `remember { mutableStateOf(0) }` – UI tự recompose | `StatefulWidget` + `setState()` | Hook `useState()` |
| **Hot Reload / Fast Refresh** | Không – phải build lại app | Live Edit / Compose Preview | Hot Reload (`r`) ~0,3–0,5 giây, giữ nguyên state | Fast Refresh tự động khi lưu file, giữ nguyên state |
| **Nền tảng hỗ trợ** | Android | Android (Compose Multiplatform: iOS, Desktop, Web) | Android, iOS, Web, Windows, macOS, Linux | Android, iOS, Web (qua Expo) |
| **Trải nghiệm** | Code dài, phải `findViewById` và cập nhật UI thủ công; build chậm | Code gọn, UI tự cập nhật theo state; build lần đầu ~1 phút | Hot Reload rất nhanh; build Android lần đầu lâu (~12 phút, phải cài NDK) | Viết JS quen thuộc, Fast Refresh tiện; chạy bằng Expo Go không cần build native |

---

## 8. Trả lời câu hỏi

### Framework nào dễ cài đặt nhất? Dễ lập trình nhất?
- **Dễ cài đặt nhất:** **Jetpack Compose** vì dùng lại toàn bộ Android Studio + SDK từ Lab 01, không cần cài thêm gì. Trong các framework phải cài mới, **React Native (Expo)** dễ hơn Flutter: chỉ cần Node.js, `npx expo-doctor` báo 20/20 và chạy ngay bằng Expo Go.
- **Dễ lập trình nhất:** **Flutter**. Toàn bộ giao diện và logic nằm trong một file `main.dart`, widget có sẵn (`FilledButton`, `OutlinedButton`, `GestureDetector`) đủ đẹp mà không phải tự viết style, chỉ cần gọi `setState()` là giao diện cập nhật. Hot Reload dưới 1 giây giúp sửa giao diện và thấy kết quả ngay mà không mất giá trị bộ đếm. Jetpack Compose cũng gọn tương tự nhưng mỗi lần chạy phải chờ Gradle build lâu hơn.

### Bạn gặp lỗi gì và đã khắc phục như thế nào?
Xem chi tiết **14 lỗi** ở [mục 6](#6-lỗi-gặp-phải-và-cách-khắc-phục). Tóm tắt:
- **Ổ C gần hết dung lượng** → chuyển Android SDK, máy ảo, Node.js, Flutter, cache sang ổ D.
- **Cấu hình PATH / biến môi trường sai hoặc chưa lưu** → kiểm tra bằng `where node`, `echo %PATH%`, mở cmd mới sau khi sửa.
- **Thiếu thành phần SDK** (NDK, Command-line Tools) → cài qua SDK Manager.
- **Mạng chậm** khi tải Gradle / Expo Go → tải thủ công hoặc chờ.
- **Quyền ghi** ở ổ D → chạy công cụ bằng *Run as administrator*.

### Bạn chọn framework nào cho đồ án cuối kỳ? Vì sao?
Em chọn **Flutter** vì:
1. **Một mã nguồn chạy nhiều nền tảng** – Android, iOS, Web và Desktop; `flutter doctor` cho thấy máy em đã chạy được Android, Web (Chrome/Edge) và Windows.
2. **Hot Reload rất nhanh** (~0,3–0,5 giây) và giữ nguyên state, giúp thiết kế giao diện và sửa lỗi nhanh hơn nhiều so với build lại như Android Java.
3. **Bộ widget Material 3 phong phú**, giao diện đồng nhất trên mọi thiết bị; tài liệu chính thức và thư viện trên pub.dev đầy đủ.
4. Sau khi cài đặt xong, môi trường ổn định: `flutter doctor -v` kiểm tra rõ ràng từng thành phần nên dễ phát hiện và sửa lỗi.

---

## 9. Ảnh minh chứng

### Jetpack Compose
| SDK Manager – SDK Platforms | SDK Manager – SDK Tools |
|---|---|
| ![SDK Platforms](screenshots/compose-sdk-platforms.png) | ![SDK Tools](screenshots/compose-sdk-tools.png) |
| **Gradle build thành công** | **App chạy trên máy ảo** |
| ![Build successful](screenshots/compose-build-success.png) | ![Compose app](screenshots/compose-app.png) |

### Flutter
| `flutter --version` | `flutter devices` |
|---|---|
| ![flutter --version](screenshots/flutter-version.png) | ![flutter devices](screenshots/flutter-devices.png) |
| **`flutter doctor -v`** | **`flutter run`** |
| ![flutter doctor -v](screenshots/flutter-doctor.png) | ![flutter run](screenshots/flutter-run.png) |
| **App chạy trên máy ảo** | **Hot Reload** |
| ![Flutter app](screenshots/flutter-app.png) | ![Hot Reload](screenshots/flutter-hot-reload.png) |
| **Lỗi NDK (đã khắc phục)** | |
| ![Lỗi NDK](screenshots/flutter-error-ndk.png) | |

### React Native (Expo)
| `node -v` · `npm -v` · `adb version` | `npx expo-doctor` |
|---|---|
| ![node -v, npm -v](screenshots/node-npm.png) | ![expo-doctor](screenshots/expo-doctor.png) |
| **`npx expo start`** | **App chạy trong Expo Go** |
| ![expo start](screenshots/expo-start.png) | ![React Native app](screenshots/rn-app.png) |
| **Fast Refresh đang bật** | |
| ![Fast Refresh](screenshots/rn-fast-refresh-on.png) | |

---

## 10. Video demo

[![Xem video demo](https://img.shields.io/badge/▶%20Xem%20video%20demo-Google%20Drive-4285F4?style=for-the-badge&logo=googledrive&logoColor=white)](https://drive.google.com/file/d/12LJPRzEEXK4sv2iaydcAfxbUOGJCdtRj/view?usp=sharing)

**Thời lượng:** ~3 phút 15 giây

| Thời gian | Nội dung |
|---|---|
| 0:00 | Giới thiệu – họ tên, MSSV, 3 framework |
| 0:06 | **Jetpack Compose**: `MainActivity.kt`, SDK Manager, Gradle build, demo bộ đếm trên máy ảo |
| 1:05 | **Flutter**: `flutter --version`, `flutter doctor -v`, `flutter devices`, `main.dart`, `flutter run`, demo bộ đếm, lỗi NDK, Hot Reload |
| 2:05 | **React Native**: `node -v`, `npm -v`, `npx expo-doctor`, `npx expo start`, `App.js`, demo trong Expo Go, Fast Refresh |
| 2:45 | Lỗi gặp phải & cách khắc phục |
| 2:55 | Bảng so sánh framework |
| 3:05 | Kết luận – chọn Flutter cho đồ án |

---

<p align="center"><i>Võ Xuân Phú · 24090006 · Mobile Programming – Lab 02</i></p>
