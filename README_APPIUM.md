# Appium tests

Что изменено по замечанию преподавателя:

1. Appium-тесты переписаны на Java.
2. Поиск элементов вынесен из тестового класса в PageObject-классы.
3. В тестовом классе остались только шаги сценария и проверки.

Структура:

- app/src/test/java/ru/netology/testing/uiautomator/core/BaseTest.java
- app/src/test/java/ru/netology/testing/uiautomator/pages/MainPage.java
- app/src/test/java/ru/netology/testing/uiautomator/pages/ShowTextPage.java
- app/src/test/java/ru/netology/testing/uiautomator/tests/ChangeTextAppiumTest.java

Как запустить:

1. Запустить эмулятор или подключить телефон.
2. Проверить устройство:

```powershell
adb devices
```

3. Запустить Appium Server:

```powershell
appium
```

4. Во втором терминале установить приложение:

```powershell
.\gradlew.bat :app:installDebug
```

5. Запустить Appium-тесты:

```powershell
.\gradlew.bat :app:testDebugUnitTest --tests "ru.netology.testing.uiautomator.tests.ChangeTextAppiumTest"
```
