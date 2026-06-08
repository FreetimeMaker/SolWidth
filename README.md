# SolWidth

SolWidth is a decentralized bandwidth-sharing Android application that allows users to monetize their idle internet connection in exchange for Solana rewards. Built with Jetpack Compose and Material 3, it offers a modern, adaptive, and high-performance experience.

## Features

- **Bandwidth Monetization**: A simple toggle to start or stop sharing your idle bandwidth.
- **Live Analytics**: Real-time throughput visualizations, including an upload speed gauge and data usage tracking.
- **Solana Rewards Dashboard**: View your total SOL earnings and a detailed history of reward transactions.
- **Adaptive UI**: Optimized for mobile phones, tablets, and foldables using Material 3 Adaptive components.
- **Privacy & Control**: Granular settings for Wi-Fi only sharing and battery priority.
- **Full Edge-to-Edge**: Modern immersive display following Android's latest design guidelines.

## F-Droid & FOSS

SolWidth is a Free and Open Source Software (FOSS) project. It is prepared for submission to F-Droid, ensuring it contains no proprietary dependencies and adheres to open-source licensing standards.

## Build Instructions

To build the application locally, ensure you have the Android SDK installed and follow these steps:

1. Clone the repository.
2. Navigate to the project root directory.
3. Run the following command to assemble the debug APK:
   ```bash
   ./gradlew assembleDebug
   ```
4. The generated APK can be found in `app/build/outputs/apk/debug/`.

## License

This project is licensed under the Apache License 2.0. See the [LICENSE](LICENSE) file for more details.
