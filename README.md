This repository demonstrates JWT-based authentication and role-based authorization using Keycloak and Spring Boot. 
It shows how to secure REST endpoints by validating access tokens and user roles from Keycloak.

## Features

    Run Keycloak using Docker and access via http://localhost:8080.

    Create a realm, client, users, and roles in Keycloak.

    Assign roles to users.

    Secure Spring Boot REST APIs using Keycloak tokens and roles:

    /api/v1/demo → accessible by users with client_user role

    /api/v1/demo/hello-2 → accessible by users with client_admin role

    Spring Boot validates JWT tokens and checks roles.

## Tech Stack

    Spring Boot 3
    
    Spring Security (OAuth2 Resource Server)
    
    Keycloak (Docker)

    React
    
    Postman (for testing)
