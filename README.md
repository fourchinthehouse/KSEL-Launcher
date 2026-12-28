<div align="center">
  <img src="app/src/main/res/drawable/icon.png" width="112" alt="KSEL icon">
  <h1>KSEL Launcher</h1>
  <p>Кнопочный Android — с настроением меню нулевых.</p>
  <p>
    <img src="https://img.shields.io/badge/Android-API%2016%2B-3DDC84?logo=android&logoColor=white" alt="Android API 16+">
    <img src="https://img.shields.io/badge/Управление-физические%20клавиши-4267B2" alt="Управление физическими клавишами">
    <a href="https://github.com/fourchinthehouse/KSEL-Launcher/releases/tag/v1.25">
      <img src="https://img.shields.io/badge/Релиз-v1.25-6957C8" alt="Релиз v1.25">
    </a>
    <a href="LICENSE">
      <img src="https://img.shields.io/badge/Лицензия-MIT-555" alt="Лицензия MIT">
    </a>
  </p>
</div>

**KSEL** — лаунчер для кнопочных телефонов без тачскрина, в первую очередь для **CTYON CT07**. Домашний экран и меню приложений нарисованы на Canvas; навигация, настройки и запуск работают с физической клавиатуры и D-pad.

## Скачать

**[Скачать KSEL v1.25 для Android](https://github.com/fourchinthehouse/KSEL-Launcher/releases/download/v1.25/ksel-debug.apk)** · [Все релизы](https://github.com/fourchinthehouse/KSEL-Launcher/releases)

Установите APK и выберите KSEL как приложение «Домой». Для установки может потребоваться разрешить установку приложений из этого источника в настройках Android.

## Возможности

- Домашний экран с часами, датой, обоями и строкой состояния.
- Сетка установленных приложений с постраничной навигацией, иконками и быстрым переходом по клавишам `1–9`, `0`, `*`, `#`.
- Скрытие приложений и режим показа всех приложений.
- Настраиваемые анимации, звуки, вибрация, фон и 12/24-часовые часы.
- Интерфейс на Canvas — сенсорный экран не нужен.

## Управление

| Клавиши | Действие |
| --- | --- |
| D-pad | Перемещение по меню |
| Центральная / левая софт-клавиша | Выбрать или запустить |
| Правая софт-клавиша | Назад |
| `MENU` | Настройки |
| `CALL` | Телефон |
| `1–9`, `0`, `*`, `#` | Быстрый переход к ячейке |

## Требования

- Android 4.1 (API 16) или новее
- Физическая клавиатура или D-pad для основного управления

## Исходники и сборка

Откройте репозиторий как Gradle-проект в Android Studio. Для локальной сборки debug APK с установленным Android SDK:

```bash
gradle assembleDebug
```

Файл появится в `app/build/outputs/apk/debug/app-debug.apk`. Готовая версия для установки также доступна по ссылке в разделе «Скачать».

## Благодарности

KSEL основан на [MonoLaunch](https://github.com/monobogdan/monolaunch) от monobogdan и распространяется на условиях лицензии MIT. См. [`LICENSE`](LICENSE).
