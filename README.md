# Unit Converter with Navigation

A clean, multi-screen Android application built in **Java & XML** that converts **Length**, **Weight**, and **Temperature** units using a **single reusable converter screen** and Android's **Intent-based navigation**.

## ✨ Features
- **Home Menu (`MainActivity`)**: Quick navigation buttons for Length, Weight, and Temperature converters.
- **Reusable Converter Screen (`ConverterActivity`)**: A single activity dynamically populated with the selected category's title and units via `Intent` extras.
- **Dropdown Unit Selection**: Easy `Spinner` dropdown menus for selecting *From* and *To* units.
- **Pure Conversion Logic (`UnitConverter`)**: Decoupled static conversion methods covering:
  - **Length:** Meter, Kilometer, Centimeter, Mile, Foot, Inch
  - **Weight:** Kilogram, Gram, Pound, Ounce
  - **Temperature:** Celsius, Fahrenheit, Kelvin
- **Back Navigation**: Supports both the Action Bar Up button and an in-app **Back to Menu** button (`finish()`).
- **Unit Tested**: Includes JUnit tests (`UnitConverterTest.java`) verifying conversion accuracy.

## 🛠️ Tech Stack
- **Language:** Java
- **UI:** XML (LinearLayout, Spinner, EditText, Button)
- **IDE:** Android Studio
- **Testing:** JUnit 4

## 📁 Project Structure
```text
UnitConverterWithNavigation/
└── app/
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml
        │   ├── java/com/example/unitconverterwithnavigation/
        │   │   ├── MainActivity.java
        │   │   ├── ConverterActivity.java
        │   │   └── UnitConverter.java
        │   └── res/layout/
        │       ├── activity_main.xml
        │       └── activity_converter.xml
        └── test/
            └── java/com/example/unitconverterwithnavigation/
                └── UnitConverterTest.java
