# QBank Android

A native Android (Kotlin + Jetpack Compose) demo banking app. All data is
local/mock — there is no backend and no network calls.

## Features

- Splash screen followed by a first-run onboarding carousel
- Auth: password login, a demo OTP flow, and local registration (DataStore-backed)
- Home summary with total balance and quick links to each section
- Accounts overview and per-account transaction history
- Transfers: pick an account, pick a beneficiary, enter an amount, review, confirm
- Beneficiaries: list, add, and remove (persisted locally with Room)
- Cards: list and a detail screen with a freeze toggle
- Offers: list and detail

## Build

```
./gradlew assembleDebug
```

The debug APK is produced at `app/build/outputs/apk/debug/app-debug.apk`.
