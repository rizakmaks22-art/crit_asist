# Helper (Fabric, client-only, Minecraft 26.2)

Клиентский мод, на сервер ставить не нужно. Используй только там, где такие моды разрешены.

Комбинации: **Right Alt + Left Shift + буква**

| Буква | Действие |
|-------|----------|
| T | Тотем из инвентаря в левую руку |
| C | Вкл/выкл подсказку крита (надпись CRIT!) |
| M | Смотришь на игрока: элитры -> нагрудник, удар булавой, обратно элитры (слот с фейерверками не меняется) |

## Сборка
1. Открой `gradle.properties` и подставь актуальные версии с https://fabricmc.net/develop (поле `fabric_version`).
2. Локально: `gradle build` (или `./gradlew build`, если добавишь wrapper). Jar в `build/libs`.
3. На GitHub: вкладка Actions -> build -> Artifacts -> helper-mod.
