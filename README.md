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

*Screenshots will be added here*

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