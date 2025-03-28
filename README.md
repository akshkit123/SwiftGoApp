# SwiftGo — Full-Stack Quick-Commerce Platform

SwiftGo is a full-stack e-commerce / quick-commerce system consisting of a **Laravel 10 + MongoDB** admin web portal & REST API backend and a **native Android (Java)** customer mobile application.

## Repository Structure

- `SwiftGoNew/` — Laravel 10 (PHP 8.1+) web admin dashboard & JSON REST APIs powered by MongoDB (`mongodb/laravel-mongodb`).
- `SwiftGoApp/` — Native Android (Java, SDK 24–34) mobile application using Volley, OkHttp, Gson, Glide, Razorpay Checkout, and MessageCentral CPaaS SMS OTP.

## Setup

### 1. Backend & Admin Dashboard (`SwiftGoNew`)
1. Copy `.env.example` to `.env` and configure `DB_CONNECTION=mongodb`, `DB_URI`, and `APP_KEY`.
2. Install dependencies:
   ```bash
   composer install
   npm install && npm run build
   ```
3. Generate app key and run the server:
   ```bash
   php artisan key:generate
   php artisan serve --host=0.0.0.0 --port=8000
   ```

### 2. Android App (`SwiftGoApp`)
1. Open `SwiftGoApp/` in Android Studio.
2. Update `SERVER_IMG_ADDRESS`, `CUSTOMER_ID`, and `AUTH_TOKEN` in `app/src/main/java/com/example/swiftgoapp/Utlis/ConstantData.java`.
3. Update the Razorpay key in `app/src/main/java/com/example/swiftgoapp/Activity/CartActivity.java`.
4. Build and run on an Android device or emulator.
