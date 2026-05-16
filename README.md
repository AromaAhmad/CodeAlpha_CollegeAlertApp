# 📢 College Alert App

A beginner-friendly Android application that sends real-time notifications 
about campus events to students, built during my internship at CodeAlpha.

## 📱 Screenshots
## 📸 Screenshots

### Splash Screen
![Splash Screen](screenshots/splash screen.jpeg)

### After Splash Screen
![After Splash](screenshots/AFTER SPLASH.jpeg)

### Main Screen
![Main Screen](screenshots/MAIN screen.jpeg)

### FCM Notification Screen
![FCM Screen](screenshots/FCM.jpeg)

### Other Screen
![Screen](screenshots/SCREEN.jpeg

### Splash Screen
![Splash Screen](screenshots/splash screen.jpeg)

### After Splash Screen
![After Splash](screenshots/AFTER SPLASH.jpeg)

### Main Screen
![Main Screen](screenshots/MAIN screen.jpeg)

### FCM Notification Screen
![FCM Screen](screenshots/FCM.jpeg)

### Other Screen
![Screen](screenshots/SCREEN.jpeg)

## ✨ Features
- 📋 View all college events in real-time
- 🔔 Push notifications for new events
- 🎓 Event categories (Exam, Seminar, Fest, Notice)
- 🎨 Color-coded categories for easy identification
- 🔍 Filter events by category
- ⚡ Real-time data sync with Firebase

## 🛠️ Tech Stack
- **Language:** Kotlin
- **UI:** Jetpack Compose
- **Database:** Firebase Realtime Database
- **Notifications:** Firebase Cloud Messaging (FCM)
- **Min SDK:** Android 7.0 (API 24)
- **Target SDK:** Android 14 (API 34)

## 🏗️ Project Structure
com.codealpha.collegealert
├── model/
│   └── Event.kt          # Data model
├── notifications/
│   └── FCMService.kt     # Push notification service
├── ui/
│   └── EventsScreen.kt   # Main UI screen
└── MainActivity.kt       # Entry point

## 🔧 Setup Instructions

### Prerequisites
- Android Studio Hedgehog or later
- Firebase account
- Android device or emulator (API 24+)

### Installation
1. Clone the repository
```bash
git clone https://github.com/YourUsername/CodeAlpha_CollegeAlertApp.git
```

2. Open project in Android Studio

3. Add your `google-services.json` file to the `app/` directory

4. Build and run the project

### Firebase Setup
1. Create a Firebase project at console.firebase.google.com
2. Enable Realtime Database
3. Enable Cloud Messaging (FCM)
4. Download and add `google-services.json` to app folder
5. Set database rules to allow read access

## 📊 Firebase Database Structure
```json
{
  "events": {
    "event1": {
      "id": "event1",
      "title": "Math Final Exam",
      "description": "Final exam for Mathematics",
      "category": "Exam",
      "date": "2024-12-20",
      "time": "09:00 AM"
    }
  }
}
```

## 🔔 How Notifications Work
1. Admin adds a new event in Firebase Console
2. Admin sends notification via Firebase Cloud Messaging
3. All students receive push notification instantly
4. Students open app to see full event details

## 👩‍💻 Developer
**Aroma Ahmad**
- Internship at CodeAlpha
- App Development Domain

## 🏢 About CodeAlpha
CodeAlpha is a leading software development company committed to fostering 
innovation and excellence in technology.

## 📄 License
This project is part of CodeAlpha internship program.
