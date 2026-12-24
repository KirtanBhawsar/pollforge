# pollforge
This a Spring Boot web application simulating real Indian Elections.

This Project is for educational purpose only.

# Tech Stack
Java 25, Spring Boot 4.2.1, Maven, Hibernate, MySQL 8.0.42, Spring data JPA

# Current Status
Phase 0 (Foundations) Completed.

# Prerequisites
JDK 25, MySQL running locally, git.

# Database Setup
- Create a Schema named 'pollforge' with utf8mb character set specification.
- Login to MySQL on terminal using mysql -u root -p and enter the password.
- Create a user named pollforge_app using command CREATE USER 'pollforge_app'@'localhost' IDENTIFIED BY '<enter_strong_password>'; 
- Grant privileges using GRANT ALL PRIVILEGES ON pollforge.* TO 'pollforge_app'@'localhost';
- Set the DB URL in application.properties file.
- Test by logging in again using the credentials for this user.

# Flyway DB setup
- Create a schema named 'pollforge_test' with utf8mb character set specification.
- Grant pollforge_app user all privilages for pollforge_test as in pollforge schema.
- create a migration folder in src/main/resources/db/
- create application-test.properties file in src/test/resources/ and set the test DB URL.
- run mvnw verify command and all tests should pass.
- run the context-load test and check logs

# Configuration
- Create 2 environment variables 'SPRING_DATASOURCE_USERNAME' with value 'pollforge_app'' & 'SPRING_DATASOURCE_PASSWORD' '<enter_the_password_created_for_this_user_in_database>'in user variables section in your System's environment variables.
- In application.properties file set the URL
- Never Commit the credentials.

# How to run the application Run
- Firstly, clone the repository in a folder and open that folder in IntelliJ.
- Reload Maven using the Maven toolbar on the Right-side of the IDE.
- Build the project Build->Build Project on th IDE Toolbar.
- Then run '.\mvnw.cmd verify' command in IDE terminal.
- Run the project using the Play Button.

# Context-load and web-slice testing
- on the IntelliJ terminal run the command '.\mvnw.cmd verify'
- For Web-slice testing run command '.\mvnw.cmd test -Dtest=StatusControllerTest'

# API Testing
- Run the application.
- go to postman(GET Request) or browser and enter "http://localhost:8080/api/status"
- Verify you are getting the desired response.

# Project Structure
- Currently, the project has a common package with status sub-package.
- status package has StatusController and StatusResponse classes.
- StatusResponse is of type Record to send Simple data as response to API call. 
- StatusController has single endpoint /api/status, and it handles the GET request to check the status of the application.
- There is also a corresponding common  and status packages in the Test folder, which are for testing the application. It performs various testings like OK response, 405 & 401 response, JSON data etc.

# Known Limitations
- The project is currently for Educational purposes only.
- Need to use MySQL Version 8.0.42 and not the latest LTS Version.
- Need a local database setup for testing the application.

# LICENSE
MIT License Applicable