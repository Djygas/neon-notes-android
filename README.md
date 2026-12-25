# Neon Notes

Простое Android-приложение для заметок на Kotlin + Jetpack Compose.

## Возможности (MVP)
- Список заметок
- Добавление заметки (заголовок + текст)
- Удаление заметки (с подтверждением)
- Локальное хранение: `filesDir/notes.json` — заметки переживают перезапуск
- Тёмная неоновая тема (cyan/magenta на чёрном)

## Стек
- Kotlin 2.0.21, Jetpack Compose (material3 1.3.1, compose-bom 2024.10.01)
- AGP 8.7.3, Gradle 8.11.1
- compileSdk 35, minSdk 26, targetSdk 34
- ViewModel + StateFlow, без сети и без сервера

## Сборка
```bash
./gradlew :app:assembleRelease
```
APK: `app/build/outputs/apk/release/app-release.apk`

Release подписан debug-ключом (для MVP и установки на устройство). Для Google Play заменить `signingConfig` в `app/build.gradle.kts` на собственный keystore.

## Тесты
```bash
./gradlew :app:testReleaseUnitTest
```

## Структура
- `app/src/main/java/com/neonnotes/Note.kt` — модель заметки + JSON-сериализация
- `app/src/main/java/com/neonnotes/NotesStore.kt` — локальное хранилище (`notes.json`)
- `app/src/main/java/com/neonnotes/NotesViewModel.kt` — состояние списка
- `app/src/main/java/com/neonnotes/MainActivity.kt` — UI на Compose
- `app/src/main/java/com/neonnotes/ui/theme/Theme.kt` — неоновая палитра
- `SPEC.md` — ТЗ и критерий приёмки
