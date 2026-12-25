# DEV-JOURNAL — Neon Notes

## Статус: DONE (v1.0.0)

## Что сделано
- Проект в `C:\neon-notes` (ASCII-путь — требование AGP 8.x).
- Код: `Note.kt` (модель + JSON через org.json), `NotesStore.kt` (атомарная запись в `filesDir/notes.json`),
  `NotesViewModel.kt` (StateFlow), `MainActivity.kt` (Compose UI: список, FAB, диалог добавления,
  подтверждение удаления), `ui/theme/Theme.kt` (неоновая палитра).
- Иконка: adaptive-icon `mipmap-anydpi-v26/ic_launcher.xml` + vector foreground.
- Сборка: `:app:assembleRelease` → 6.49 МБ APK, подписан debug-ключом (MVP).
- Тесты: `:app:testReleaseUnitTest` — 3/3 зелёные (NoteSerializerTest).
- Проверка: `aapt2 dump badging` — package `com.neonnotes`, label `Neon Notes`, versionName 1.0.0;
  `apksigner verify` — OK.

## Решения
- Room не берём: JSON-файл достаточно для списка заметок, меньше зависимостей.
- material-icons не тянем — иконки Delete/Add как ImageVector в коде (в кэше нет нужного артефакта).
- `configurations.all { resolutionStrategy.force(kotlin-stdlib*) }` — выравнивание на версии, которые
  есть в оффлайн-кэше (`C:\gradle-home`). Без этого оффлайн-сборка падает.
- `lint { checkReleaseBuilds = false }` — lint-gradle 31.7.3 отсутствует в кэше.
- Release подписан debug-ключом; для Google Play нужен свой keystore (описано в README).

## Окружение сборки
- JAVA_HOME = `C:\Users\Евге\Documents\AgentHere\tools\jdk\jdk-17.0.21.1+2`
- ANDROID_HOME = `C:\Users\Евге\AppData\Local\Android\Sdk`
- GRADLE_USER_HOME = `C:\gradle-home` (оффлайн-кэш, 126 групп)
- Gradle 8.11.1: `C:\Users\Евге\Documents\AgentHere\tools\gradle\gradle-8.11.1\bin\gradle.bat`
- Команда: `gradle.bat -p C:\neon-notes :app:assembleRelease --no-daemon --offline`

## Публикация
- Репозиторий: https://github.com/Djygas/neon-notes-android (public, ветка main)
- Релиз: https://github.com/Djygas/neon-notes-android/releases/tag/v1.0.0
- Ассет: `neon-notes-1.0.0.apk` (6 494 120 байт), SHA-256 `EC81EAAA…7260A7`
- Скрипт релиза: `_ops\neon_rel.py` (токен читается из Desktop\гитхаб.txt, в файл не пишется).
- Готовый APK локально: `C:\neon-notes\app\build\outputs\apk\release\app-release.apk`

## Дальше (не в MVP)
- Редактирование заметок, поиск, swipe-to-delete
- Свой keystore + подпись release
- GitHub Actions: сборка APK на push тега
