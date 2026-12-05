# MVVM-Application
A Model View View Model Application for Application Development 3 

## Clear Finance

An Android Jetpack Compose finance tracker with MVVM state, a Node.js API and a SQLite database. Add income or expenses to see your balance, transaction history and spending over the last seven days. The database starts empty.

### Run locally

1. Install Node.js 22.13 or newer and start the API from the project root: `node server/server.js`. The database is created as `finance.sqlite` in the current directory; set `DB_PATH` to change it. The API listens on `127.0.0.1:3000` by default.
2. Open the project in Android Studio, allow Gradle to sync, and run the app on an Android emulator. The app connects to the host using `10.0.2.2:3000`.
3. For a physical device, set `HOST=0.0.0.0` on the server and change `baseUrl` in `FinanceRepository.kt` to your computer's LAN address. Both devices must be on the same network.

The local API has no authentication and uses HTTP. It is intended for local development, not public deployment or sensitive financial information. Analytics and Settings are placeholders.
