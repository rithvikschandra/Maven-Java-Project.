# Gather & Graze — Maven cooking website

A Java 17 / Spring Boot 3.4 / Maven recipe website. It uses Thymeleaf for server-rendered pages, Spring Data JPA for persistence, and a file-backed H2 database.

## Features
- Browse recipes and search by title or category
- View ingredients, method and preparation/cooking time
- Add, edit and delete recipes
- Optional recipe image URL
- Responsive layout
- H2 database persists locally in `./data`

## Requirements
- JDK 17 or newer
- Maven 3.8+

## Run
From this directory:

```bash
mvn spring-boot:run
```

Open http://localhost:8080

To build an executable jar:

```bash
mvn clean package
java -jar target/cookbook-1.0.0.jar
```

## Database
H2 console: http://localhost:8080/h2-console

JDBC URL: `jdbc:h2:file:./data/cookbook`  
Username: `sa`  
Password: (leave blank)

The database file is created automatically on first run.

## Project structure
```text
src/main/java/com/example/cookbook/
  CookbookApplication.java
  Recipe.java
  RecipeRepository.java
  RecipeController.java
src/main/resources/
  application.properties
  templates/
    index.html
    recipe-form.html
    recipe-details.html
  static/css/style.css
```

## Notes
This is a local starter application, not yet a production deployment. Before publishing publicly, add authentication/authorization, CSRF-aware security configuration, stronger validation and error pages, database migrations, and configure a production database. Only use image URLs you have permission to use.
