# KotlinPract2 — Модуль 2

Беленков М. А., ИКБО-64-24. РТУ МИРЭА, 2026.

Android-приложение на Kotlin и Jetpack Compose, задания 1–10.

## Запуск в Android Studio на macOS

1. Установить Android Studio и Android SDK Platform 35 через SDK Manager.
2. Открыть папку KotlinPract2 через File → Open (не только app).
3. В Settings → Build, Execution, Deployment → Build Tools → Gradle выбрать Gradle JDK 17 (или встроенный JDK 21).
4. Дождаться Gradle Sync, создать виртуальное устройство (Device Manager).
5. В Build Variants выбрать namedDebug. Запустить app: на первом экране будет «Привет, Матвей!».
6. Для отдельной сборки с null выбрать unnamedDebug и запустить app: появится «Имя не задано».
7. Кнопка «К заданиям» открывает общий список. Для задания 2 открыть Practice01to05.kt и Split/Design; три @Preview подписаны portrait, landscape и round.

Сборка двух APK (при установленном SDK и настроенном JAVA_HOME):
```bash
./gradlew :app:assembleNamedDebug :app:assembleUnnamedDebug
```

UI-тесты задания 9 (при запущенном эмуляторе):
```bash
./gradlew :app:connectedNamedDebugAndroidTest
```

Отчёт Android Gradle Plugin: app/build/reports/androidTests/connected/ (подпапка варианта сборки).

## Проверка без Android SDK

При установленном kotlinc и Java:
```bash
./checks/run.sh
```
Эти проверки запускают реальную Kotlin-логику моделей воды и корзины, но не заменяют инструментальные UI-тесты Android.

## Задания

| № | Реализация |
|---|---|
| 1 | Hello(name: String?), два варианта сборки |
| 2 | Три аннотации Preview |
| 3 | Ресурс strings.xml, три способа отображения |
| 4 | Кнопка Material 3 с параметрами формы, рамки и тени |
| 5 | Серый контейнер и круг с инициалами МБ |
| 6 | Вектор circle.xml, Image, FillBounds, tint |
| 7 | Column, Row, список контактов, вектор звезды |
| 8 | WaterTracker, rememberSaveable, WaterState |
| 9 | WaterTrackerTest: три инструментальных сценария |
| 10 | Cart, Product, сумма через sumOf, кнопки, Toast в обработчике |

Новые товары имеют случайную цену 0–99 рублей, как в методичке. Для воспроизводимой проверки границы 500 используются фиксированные значения в ModelChecks.kt.

## Статус проверки

Проверки Kotlin-моделей выполнены успешно. Сборка Android APK и UI-тесты требуют Android SDK и эмулятора; на исходном компьютере эти компоненты не обнаружены.

Репозиторий: https://github.com/EasyRoyal/KotlinPract2
