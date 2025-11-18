# 2025-KI-Projekt-1

Demo Java Spring Boot Anwendung

## Projekt Beschreibung

Dies ist eine Demo Spring Boot Anwendung mit folgenden Komponenten:
- Maven als Build-Tool
- Spring Boot Version 3.5.7
- Java Version 25 (konfiguriert)
- REST-API Endpoints
- Service-Klasse
- JUnit Tests

## Projekt Struktur

```
src/
├── main/
│   ├── java/com/example/demo/
│   │   ├── DemoApplication.java       # Hauptanwendung
│   │   ├── controller/
│   │   │   └── DemoController.java    # REST Controller
│   │   └── service/
│   │       └── DemoService.java       # Service-Klasse
│   └── resources/
│       └── application.properties     # Konfiguration
└── test/
    └── java/com/example/demo/
        ├── DemoApplicationTests.java
        ├── controller/
        │   └── DemoControllerTest.java
        └── service/
            └── DemoServiceTest.java
```

## Voraussetzungen

- JDK 25
- Maven 3.x

**Hinweis:** Falls JDK 25 nicht verfügbar ist, kann die Java-Version in `pom.xml` angepasst werden:
```xml
<properties>
    <java.version>17</java.version>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
</properties>
```

## Bauen und Ausführen

```bash
# Projekt bauen
mvn clean install

# Anwendung starten
mvn spring-boot:run
```

Die Anwendung läuft dann auf http://localhost:8080

## REST API Endpoints

- `GET /api/message` - Gibt eine einfache Nachricht zurück
- `GET /api/greet?name=<Name>` - Gibt eine personalisierte Begrüßung zurück
- `GET /actuator/health` - Health Check Endpoint

## Tests ausführen

```bash
mvn test
```

## Beispiel Requests

```bash
# Nachricht abrufen
curl http://localhost:8080/api/message

# Begrüßung mit Namen
curl http://localhost:8080/api/greet?name=John

# Begrüßung ohne Namen
curl http://localhost:8080/api/greet

# Health Check
curl http://localhost:8080/actuator/health
```
