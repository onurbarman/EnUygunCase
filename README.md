# EnUygunCase - Android E-commerce App

A modern Android e-commerce application built with Jetpack Compose, following Clean Architecture principles and MVVM pattern. This app demonstrates best practices for Android development with a focus on user experience and maintainable code.

## 🚀 Features

- **Product Browsing**: Browse products with filtering and sorting capabilities
- **Product Details**: Detailed product information with image slider
- **Shopping Cart**: Add/remove products and manage cart
- **Favorites**: Save and manage favorite products
- **Search**: Search products by name or description
- **Order Management**: View and manage order history
- **Checkout Process**: Complete purchase flow

## 🛠 Technologies & Libraries

### Core Technologies
- **Kotlin** (2.2.0) - Primary programming language
- **Jetpack Compose** (2025.07.00) - Modern UI toolkit
- **Android SDK** - Target SDK 36, Min SDK 24

### Architecture & Design Patterns
- **Clean Architecture** - Separation of concerns with layered architecture
- **MVVM Pattern** - Model-View-ViewModel for UI logic
- **Repository Pattern** - Data access abstraction

### Dependency Injection
- **Hilt** (2.57) - Dependency injection framework
- **Hilt Navigation Compose** (1.2.0) - Navigation integration

### Networking
- **Retrofit** (3.0.0) - HTTP client for API calls
- **OkHttp** (5.1.0) - HTTP client with logging interceptor
- **Gson** (2.13.1) - JSON serialization/deserialization

### Database
- **Room** (2.7.2) - Local database with Kotlin coroutines support
- **Room KTX** - Kotlin extensions for Room

### UI & Navigation
- **Material 3** - Modern Material Design components
- **Navigation Compose** (2.9.3) - Navigation between screens
- **Coil** (3.3.0) - Image loading library

### Testing
- **JUnit 4** (4.13.2) - Unit testing framework
- **MockK** (1.14.5) - Mocking library for Kotlin
- **Turbine** (1.2.1) - Flow testing library
- **Coroutines Test** (1.10.2) - Testing utilities for coroutines

### Build Tools
- **Gradle** - Build system
- **KSP** (2.2.0-2.0.2) - Kotlin Symbol Processing
- **Android Gradle Plugin** (8.11.1)

## 📱 Screenshots

<img width="400" height="864" alt="Ekran görüntüsü 2025-08-05 170223" src="https://github.com/user-attachments/assets/dc9d9029-8892-4994-8ef8-aba78f4bbd6d" />
<img width="406" height="864" alt="Ekran görüntüsü 2025-08-05 170207" src="https://github.com/user-attachments/assets/6fc24f23-fc6e-43f9-abb0-5266be7e2dee" />
<img width="405" height="863" alt="Ekran görüntüsü 2025-08-05 170152" src="https://github.com/user-attachments/assets/f0072a21-0d6d-46dc-a2a1-6119726c49e5" />
<img width="406" height="870" alt="Ekran görüntüsü 2025-08-05 170133" src="https://github.com/user-attachments/assets/a6617778-7583-4c35-8554-aa08c480aa00" />
<img width="407" height="869" alt="Ekran görüntüsü 2025-08-05 170100" src="https://github.com/user-attachments/assets/7d46d086-651b-4d1d-bea3-da08ec237901" />
<img width="409" height="865" alt="Ekran görüntüsü 2025-08-05 170044" src="https://github.com/user-attachments/assets/392cd48e-c1cb-4729-826e-4f25672f4305" />
<img width="410" height="866" alt="Ekran görüntüsü 2025-08-05 170003" src="https://github.com/user-attachments/assets/8fef5e6c-7997-4c4b-866f-28f7af4d1a25" />
<img width="415" height="868" alt="Ekran görüntüsü 2025-08-05 165931" src="https://github.com/user-attachments/assets/0564560c-ef78-4f5e-a404-ea4b9a5f65fe" />


## 🏗 Project Structure

```
app/src/main/java/com/onurbarman/enuyguncase/
├── core/
│   └── util/                    # Utility classes and extensions
├── data/
│   ├── datasource/
│   │   ├── local/              # Room database and entities
│   │   └── remote/             # API service and network layer
│   ├── di/                     # Dependency injection modules
│   ├── model/                  # Data models and mappers
│   ├── network/                # Network utilities and interceptors
│   └── repository/             # Repository implementations
├── domain/
│   ├── repository/             # Repository interfaces
│   └── usecase/                # Business logic use cases
├── presentation/
│   ├── cart/                   # Shopping cart screens
│   ├── checkout/               # Checkout flow
│   ├── detail/                 # Product detail screens
│   ├── favorites/              # Favorites management
│   ├── home/                   # Main home screen
│   └── orders/                 # Order history
└── ui/
    ├── navigation/             # Navigation components
    └── theme/                  # App theming and styling
```

## 👨‍💻 Author

**Onur Barman**
- GitHub: [@yourusername](https://github.com/yourusername)

## 🙏 Acknowledgments

- [Jetpack Compose](https://developer.android.com/jetpack/compose) for the modern UI toolkit
- [Clean Architecture](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html) principles by Robert C. Martin
- [Android Architecture Components](https://developer.android.com/topic/libraries/architecture) for best practices

---

⭐ If you find this project helpful, please give it a star! 
