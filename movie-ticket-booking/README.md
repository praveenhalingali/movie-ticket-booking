# TASK 2: Create a Simple Jenkins Pipeline for CI/CD

## Objective
To create a Jenkins pipeline to automate the process of building and deploying an application.

## Tools Used
- Jenkins
- Docker
- Maven
- Java 21
- Git
- GitHub

## Project Description
This project demonstrates Continuous Integration and Continuous Deployment (CI/CD) using Jenkins and Docker.

Jenkins automatically retrieves the source code from GitHub, builds the application using Maven, executes the test stage, creates a Docker image, and pushes the image to Docker Hub.

## Pipeline Stages

1. **Checkout:** Retrieves source code from GitHub.
2. **Build:** Builds the Spring Boot application using Maven.
3. **Test:** Executes Maven tests.
4. **Docker Build:** Creates a Docker image.
5. **Docker Hub Login and Push:** Logs in to Docker Hub and pushes the image.

## Docker Image
`praveen4040/movie-ticket-booking:latest`

## Result
The Jenkins pipeline executed successfully, and the Docker image was successfully pushed to Docker Hub.

**Note:** No automated test classes are currently available in the project. Maven reported "No tests to run."

## Screenshots
The screenshots folder contains:
- Jenkins pipeline success screenshot.
- Jenkins console output screenshot.

## Conclusion
Successfully created and executed a basic Jenkins CI/CD pipeline using Jenkins, Maven, Docker, and GitHub.