# Daleel | دليل
An Arabic Android lost-and-found application concept for Qassim University students.
Originally an academic team project (2025); interface/portfolio demo refreshed in 2026 with AI assistance.

## Demo features
- Simulated campus sign-in and sign-up using a fixed fictional sample account.
- Four fictional sample lost-and-found items.
- Add, view, update status, and delete items; records persist locally with SharedPreferences and JSON.
- Arabic right-to-left mauve interface.

## Run locally
1. Extract the project and open its root folder in Android Studio.
2. Use JDK 17 and Android SDK 36; sync Gradle (first setup may require internet).
3. Run on an emulator/device (Android 7.0 or later).
4. Select quick demo entry or use **demo@stu.qu.edu.sa / Demo1234**. These are fictional credentials; do not enter real university credentials.
5. Open the item list to see the sample data. Add an item, change a status, delete an item, or sign out.

The demo uses a separate application ID (com.example.daleel.demo), so the existing campus app is not overwritten.
Clear demo app data to restore the four original sample items.

## Technologies
Java, Android Studio, XML layouts, Material Components, SharedPreferences, JSON.
The original project used Firebase Realtime Database. This offline showcase deliberately excludes Firebase configuration, network permissions, and real authentication. It is not affiliated with or connected to university authentication systems. No records are sent to a server.

## Preview
The mockup/screens in this repository illustrate the prior 2026 UI refresh; the current demo adds simulated authentication and sample records. Images are illustrative and not actual lost items. 

![Daleel UI mockup](screenshots/Daleel_Mockup.png)

[Home screen](screenshots/Home.png) · [Add-item screen](screenshots/Add_Item.png)
