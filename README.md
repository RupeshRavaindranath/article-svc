# Loblaw Article Service

* A Spring Boot application that retrieves author information and article history using HackerRank mock REST APIs.

# Tech Stack

### Reference Documentation
For further reference, please consider the following sections:

* Java 17
* Spring Boot 4.2.0
* Spring RestClient
* Maven
* Jackson

### Functionality
The getAuthorHistory(String authorName) method:

1. Retrieves author information from the article_users API.
2. Extracts and stores the about field if available.
3. Retrieves articles from the articles API.
4. Extracts title, falling back to story_title when necessary.
5. Ignores records with empty titles.

### API Endpoints
## Author Information

* GET /api/article_users?username={authorName}

## Author Articles

GET /api/articles?author={authorName}&page={pageNumber}

## Run the Application

mvn clean install
mvn spring-boot:run

### Local Testing

GET http://localhost:8080/api/authors/{authorName}/history

### Project Structure

1. config – RestClient configuration.
2. service – Author history business logic.
3. controller – REST endpoint for local testing.
4. util - REST util methods