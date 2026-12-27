# Информационно-справочная система парка развлечений

[Interactive study](https://danlikendy.github.io/spring-project/) · The Spring Boot project maintains a catalog of amusement park attractions. This companion example explores a scheduling question for a catalog entry.

This illustrative calculation is separate from the catalog application. It does not model queues or operating constraints.

Веб-приложение на Spring Boot для управления информацией об аттракционах парка развлечений

## Скриншоты

### Справочник аттракционов (часть 1)
![Справочник аттракционов](screenshots/attractions-list-1.png)

### Справочник аттракционов (часть 2)
![Справочник аттракционов](screenshots/attractions-list-2.png)

### Страница входа
![Страница входа](screenshots/login.png)

### Страница регистрации
![Страница регистрации](screenshots/register.png)

### Статистика
![Статистика](screenshots/statistics.png)

### H2 Console - Экран входа
![H2 Console Login](screenshots/h2-console-login.png)

### H2 Console - Интерфейс
![H2 Console Interface](screenshots/h2-console-interface.png)

## Требования

- Java 17 или выше
- Maven 3.6 или выше

## Установка и запуск

### Windows

1. Установите Java 17:
   ```cmd
   winget install -e --id Microsoft.OpenJDK.17
   ```

2. Установите Maven или используйте Maven Wrapper (если есть)

3. Установите Maven (если не установлен):
   - Скачайте с https://maven.apache.org/download.cgi
   - Распакуйте и добавьте в PATH

4. Запустите приложение:

   **Автоматический запуск (рекомендуется):**
   ```cmd
   run.bat
   ```
   Скрипт автоматически найдет Java и запустит приложение

   **Или вручную:**
   ```cmd
   mvn spring-boot:run
   ```

### Linux/Mac

1. Установите Java 17 и Maven

2. Запустите приложение:
   ```bash
   mvn spring-boot:run
   ```

## Доступ к приложению

После запуска приложение будет доступно по адресу:
- **http://localhost:8080/attractions**

H2 Console (для разработки):
- **http://localhost:8080/h2-console**
- JDBC URL: `jdbc:h2:mem:parkdb`
- Username: `sa`
- Password: (оставьте пустым)

## Функциональность

- Просмотр всех аттракционов
- Добавление нового аттракциона
- Редактирование (клик на строку в таблице)
- Удаление (кнопка в форме редактирования)
- Валидация данных
