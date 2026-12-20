# ⏰ Android Clock App

Android clock application built with Jetpack Compose, featuring alarm management, world clock, timer, and stopwatch functionality.

<table>
  <tr>
    <td align="center">
      <img width="350" height="760" alt="home_screen" src="https://github.com/user-attachments/assets/bec6bd57-41f8-4200-9b38-7e901f5b6578"/>
      <br><strong>Home Screen</strong>
    </td>
    <td align="center">
      <img width="350" height="760" alt="clock_screen" src="https://github.com/user-attachments/assets/f3341e0f-f2e4-49cb-8f53-ecfff0caf297"/>
      <br><strong>Clock Screen</strong>
    </td>
    <td align="center">
      <img width="350" height="760" alt="timer_screen" src="https://github.com/user-attachments/assets/89e209e8-37bb-443e-949d-bc3c156f166e"/>
      <br><strong>Timer Screen</strong>
    </td>
    <td align="center">
      <img width="350" height="760" alt="stop_watch_screen" src="https://github.com/user-attachments/assets/069e49b6-fd4f-4f80-82c6-a5da3fb19ac1"/>
      <br><strong>Stopwatch Screen</strong>
    </td>
  </tr>
</table>

## 🚀 Features

### 📱 **Alarm Management**
- Create, edit, and delete alarms
- Set custom alarm times with hour, minute, and second precision
- Alarm scheduling with notification support
- Visual alarm cards with grid layout
- Real-time current time display

### 🌍 **World Clock**
- Real-time clock display for multiple cities
- Pre-configured time zones for major cities:
  - New Delhi (IST)
  - New York (EST)
  - London (GMT)
  - Tokyo (JST)
  - Sydney (AEST)
- Live time updates every second
- Clean card-based UI design

### ⏱️ **Timer**
- Customizable countdown timer
- Hour, minute, and second picker
- Visual circular progress animation
- Start, pause, and reset functionality
- Real-time countdown display

### ⏲️ **Stopwatch**
- High-precision stopwatch with millisecond accuracy
- Start, stop, and reset controls
- Real-time time formatting (MM:SS.mmm)
- Clean, minimal interface

## 🛠️ Technologies Used

### **Core Technologies**
- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern UI toolkit
- **Android SDK** - Target SDK 35, Min SDK 24
- **Material Design 3** - UI/UX guidelines

### **Architecture & Dependencies**
- **MVVM Architecture** - Clean separation of concerns
- **Hilt (Dagger)** - Dependency injection
- **Room Database** - Local data persistence
- **Navigation Compose** - Screen navigation
- **Kotlin Coroutines** - Asynchronous programming
- **Kotlin Serialization** - Data serialization

### **Key Libraries**
- `androidx.navigation.compose` - Navigation
- `dagger.hilt` - Dependency injection
- `kotlinx.serialization` - Serialization
- `androidx.lifecycle` - Lifecycle management

## 📁 Project Structure

```
app/src/main/java/com/developersphere/clock/
├── data/
│   ├── local/           # Room database components
│   ├── model/           # Data models
│   └── repository/      # Repository implementations
├── domain/
│   ├── enum/           # Enums for app states
│   ├── model/          # Domain models
│   └── AlarmRepository.kt
├── hilt/               # Dependency injection modules
├── presentation/
│   ├── common_compose/ # Reusable UI components
│   ├── navigation/     # Navigation setup
│   ├── screens/        # UI screens
│   └── MainActivity.kt
├── ui/theme/           # App theming
└── utils/              # Utility classes
```

## 🎨 UI Components

### **Custom Components**
- `AlarmCardWidget` - Alarm display cards
- `TimePicker` - Custom time selection
- `DigitPicker` - Number picker component
- `CustomButton` - Styled buttons
- `CommonText` - Typography component
- `BottomAppBar` - Navigation bar

### **Theme & Styling**
- Dark theme with custom color palette
- Material Design 3 components
- Responsive layout design
- Smooth animations and transitions

## 🔧 Setup & Installation

### **Prerequisites**
- Android Studio Arctic Fox or later
- Android SDK 24+
- Kotlin 1.8+
- Gradle 7.0+

## 📱 Screenshots

The app features four main screens:

1. **Alarm Screen** - Manage alarms with grid layout
2. **Clock Screen** - World clock with multiple time zones
3. **Timer Screen** - Countdown timer with circular progress
4. **Stopwatch Screen** - High-precision stopwatch

## 🔮 Future Enhancements

- [ ] Alarm sound customization
- [ ] Multiple alarm sounds
- [ ] Snooze functionality
- [ ] Widget support
- [ ] Dark/Light theme toggle
- [ ] More world clock cities
- [ ] Timer presets
- [ ] Stopwatch lap times
- [ ] update Add alarm screen

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request


## 🙏 Acknowledgments

- Jetpack Compose team for the amazing UI toolkit
- Google Material Design team for design guidelines
- Android developer community for inspiration and support

---

⭐ **Star this repository if you found it helpful!** 
