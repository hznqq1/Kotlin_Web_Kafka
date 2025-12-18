# Студенты и их хобби — Spring Boot + Kotlin + Kafka

Этот проект представляет собой веб-приложение на Spring Boot и Kotlin, которое позволяет:

- Сохранять студентов и их хобби в базе данных H2.
- Отправлять и получать сообщения через Apache Kafka.
- Менять хобби студента на рандомное через второй сервис.

---

## 🧱 Технологии

- **Spring Boot** — для создания веб-приложения.
- **Kotlin** — основной язык программирования.
- **H2 Database** — встроенная база данных для хранения данных.
- **Thymeleaf** — для рендеринга HTML-страниц.
- **Gradle** — система сборки.
- **Apache Kafka** — брокер сообщений для обмена между сервисами.
- **Docker** — для запуска Kafka и Zookeeper.

---

## 🚀 Запуск проекта

### Требования:
- Java 17+
- Docker (для Kafka)
- IntelliJ IDEA (или другой IDE с поддержкой Kotlin)

### Инструкции:

1. Клонируйте репозиторий:
   ```bash
   git clone https://github.com/hznqq1/Kotlin_Web_Kafka.git 
2. Откройте проект в IntelliJ IDEA.
3. Дождитесь синхронизации Gradle.
4. Запустите Kafka:   
   docker-compose up -d
6. Откройте браузер и перейдите по адресу:
   ```bash
   http://localhost:8080

📁 Структура проекта
```
src
├── main
│ ├── kotlin
│ │ └── com
│ │ └── example
│ │ └── Kotlin_Web_Kafka
│ │ ├── config
│ │ ├── controller
│ │ ├── model
│ │ ├── repository
│ │ ├── service
│ │ └── DemoApplication.kt
│ └── resources
│ ├── application.yml
│ └── templates
│ └── index.html
```
🌐 Возможности
- Добавление студентов и их хобби.
- Отображение списка студентов.
- Фильтрация по имени и хобби.
- Отправка сообщений в Kafka через POST-запрос:
````
    POST /send-to-kafka 
    Content-Type: application/json
    {"studentId": 1, "hobby": "плавание"}