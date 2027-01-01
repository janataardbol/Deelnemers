# Deelnemers

Hiermee kunnen we deelnemers en info over een activiteit ingeven.

Android-app om activiteiten bij te houden: natuurbeheerwerken
(onder meer elke woensdag in samenwerking met De Bolster), vergaderingen,
wandelingen en andere activiteiten.

Per activiteit kan je vanop locatie ingeven:

- de dag waarop de activiteit doorgaat
- het type activiteit
- de locatie
- het aantal deelnemers, met aparte tellingen voor De Bolster en de anderen
  bij activiteiten in samenwerking met De Bolster
- vrije aanvullende info

De gegevens worden lokaal op het toestel opgeslagen.

De app is gebouwd in Kotlin met Jetpack Compose.

## Bouwen en starten

1. Open de repository in Android Studio.
2. Wacht tot Gradle gesynchroniseerd is.
3. Start de app op een toestel of emulator met Android 8.0 (API 26) of nieuwer.

De invoer gebeurt volledig offline; de gegevens worden lokaal op het toestel
opgeslagen in `activiteiten.json`.
