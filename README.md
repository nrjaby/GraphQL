# GraphQL for Android

A Kotlin Android sample that explores GraphQL queries in a Jetpack Compose application. The project is configured with Apollo Kotlin and uses the public Countries GraphQL API.

## Tech stack

- Kotlin and Android Gradle Plugin
- Jetpack Compose and Material 3
- Apollo Kotlin runtime and schema introspection
- Hilt for dependency injection
- OkHttp
- AndroidX Navigation Compose and Kotlin serialization

## Configuration

The application module uses namespace `com.niraj.graphql`, compile/target SDK 35, minimum SDK 26, and Java/Kotlin JVM target 17. Apollo's `first_time` service is configured to introspect the schema from [countries.trevorblades.com](https://countries.trevorblades.com/).

## Run locally

1. Install Android Studio with a compatible Android SDK and JDK 17.
2. Clone this repository:
   ```bash
   git clone https://github.com/nrjaby/GraphQL.git
   ```
3. Open the project in Android Studio and allow Gradle to sync.
4. Run the `app` configuration on an emulator or Android device (API 26+).

You can also build from the repository root with `./gradlew assembleDebug`.

## Project status

This is a learning/sample project. The README documents the build configuration and intended integration; inspect the app source before treating any particular screen or query as a production-ready feature.

## License

No repository license is currently declared. Contact the repository owner before redistributing this project.
