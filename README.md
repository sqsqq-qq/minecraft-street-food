![Minecraft · Street Food](docs/cover.svg)

**Minecraft Java 1.21.1 · NeoForge 21.1.268 · v1.0.1**

Уличная стойка с двумя рецептами хот-догов и предметами для городского ролевого сервера.

## В игре

Поставьте стойку и положите хлеб в инвентарь. Используйте жареную курицу на стойке для французского хот-дога или жареную свинину для датского.

```text
/give @s orelstreet:wurster
/give @s orelstreet:ozon_job
```

[Обработка взаимодействия](src/main/java/ru/orelstreet/Counter.java) · [Ресурсы](src/main/resources/assets/orelstreet)

## Сборка и установка

1. Установите JDK 21. Gradle Wrapper входит в репозиторий.
2. Выполните `.\gradlew.bat clean build` в PowerShell или `./gradlew clean build` в Linux и macOS.
3. Скопируйте `build/libs/orelstreet-1.0.1.jar` в папку `mods` профиля с указанным загрузчиком.

Для первой сборки нужен доступ к репозиториям зависимостей. Успешная сборка не проверяет совместимость с другими модами.
