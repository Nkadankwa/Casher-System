# Casher System (JavaFX + MySQL)

JavaFX desktop application backed by a MySQL database.

## Requirements

- Java **21** (project compiles with `source/target` 21)
- MySQL **8.x**

## Run

From the project root:

```powershell
.\mvnw.cmd clean javafx:run
```

## Database setup

- Create the database and tables by importing `billingsystem.sql` into MySQL.
- Update connection settings in `src/main/java/utils/DBHelper.java` (`url`, `userName`, `password`) to match your local MySQL instance.

## Project structure

- `src/main/java/com/example/HelloApplication.java`: JavaFX entry point
- `src/main/resources/com/example/*.fxml`: UI screens (FXML)
- `src/main/java/utils/DBHelper.java`: MySQL connection helper