# 🔥 Firebase Authentication with Jetpack Compose

A simple **Firebase Authentication** demo app built with **Jetpack Compose** and **MVVM architecture**.  
This project demonstrates how to implement **Signup**, **Login**, and **Logout** features using **Firebase Authentication** in a clean, reactive, and modern Android way.

---

## 📱 Features

- ✨ **User Signup** using email and password
- 🔑 **User Login** with Firebase Authentication
- 🚪 **Logout functionality** that updates authentication state
- ⚡ **Real-time AuthState observation** with LiveData
- 🧭 **Navigation** using Jetpack Navigation Compose
- 🧱 **MVVM Architecture** with ViewModel and clean separation of UI & logic

---

## 🧠 Tech Stack

| Layer | Technology |
|-------|-------------|
| UI | Jetpack Compose, Material3 |
| State Management | LiveData + ViewModel |
| Backend | Firebase Authentication |
| Architecture | MVVM |
| Navigation | Jetpack Navigation Compose |
| Language | Kotlin |

---

## 🧩 Project Structure

│
├── domain/
│ └── AuthState.kt # Sealed class representing authentication states
│
├── presentation/
│ ├── navigation/
│ │ └── AppNavigation.kt # All composable routes and navigation setup
│ │
│ ├── screens/
│ │ ├── LoginScreen.kt # Login UI
│ │ ├── SignupScreen.kt # Signup UI
│ │ └── HomeScreen.kt # Home UI (with logout button)
│ │
│ └── viewmodel/
│ └── AuthViewModel.kt # Handles FirebaseAuth logic and exposes AuthState
│
└── MainActivity.kt (entry point)