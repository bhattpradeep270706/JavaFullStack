# HabitUp Backend (Spring Boot)

This is a standard Maven project.

## Local Setup Requirements
1.  **Java JDK 17** or higher.
2.  **Maven** installed (optional if your IDE handles it).
3.  **An IDE** (IntelliJ IDEA, VS Code, or Eclipse).

## How to Open and Run
1.  **Open the Folder**: Do NOT open the root of the entire project. Instead, open ONLY the `/spring-boot-backend` folder in your IDE. This ensures your IDE detects the `pom.xml` and treats it as a Maven project.
2.  **Wait for Dependencies**: Your IDE will automatically download the dependencies (Spring Boot, JPA, H2, etc.).
3.  **Run the App**: Locate `HabitUpApplication.java` in `src/main/java/com/habitup/backend/HabitUpApplication.java` and select "Run" or "Debug".
4.  **Confirm**: The server will start on `http://localhost:8080`.

## Features
-   **API Base**: `http://localhost:8080/api`
-   **Security**: Spring Security enabled.
    -   `POST /api/users/register`: Public
    -   `POST /api/users/login`: Public
    -   `GET /api/templates`: Public
    -   **All other routes**: Require Authentication (Basic Auth or Session for now).
-   **H2 Console**: `http://localhost:8080/h2-console`
    -   **JDBC URL**: `jdbc:h2:mem:habitupdb`
    -   **Username**: `sa`
    -   **Password**: (empty)

## Troubleshooting
-   **Not a Maven Project?**: If your IDE doesn't recognize it, right-click `pom.xml` and select "Add as Maven Project" or "Load Maven Project".
-   **Java Errors**: Ensure your project SDK is set to **Java 17**.
-   **Lombok**: If you see errors about missing Getters/Setters, ensure you have the **Lombok plugin** installed and enabled in your IDE.
