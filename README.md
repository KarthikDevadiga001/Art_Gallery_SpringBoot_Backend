# ArtGallery Backend (Work in Progress)

This repository contains the **backend for a social media platform for artists**, built with **Spring Boot**. The project is currently under development, and only the core backend functionality is implemented. The frontend (ReactJS) and additional features are planned for later stages.

## Project Overview

The platform aims to provide artists with a space to **share their artwork, interpretations, creative processes, and insights**. The backend currently focuses on:

- Secure **REST APIs** with **JWT-based authentication** (stateless Spring Security)
- Basic endpoints to **fetch post feeds, image previews**, and related data

> ⚠️ **Note:** This project is still in development. Many features, including full user management, advanced post handling, and frontend integration, are under construction.

## Features Implemented (Backend)

- **Spring Security** with JWT-based access control
- Stateless authentication for secure API endpoints
- Basic endpoints for:
    - Retrieving artwork posts
    - Fetching image previews for posts
    - Accessing public feed data

## Planned Features

- Full **user registration and profile management**
- Frontend integration with **ReactJS**
- Liking, commenting, and sharing functionality for posts
- Advanced search and filtering of artwork
- Notifications and social interactions

## Technologies Used

- **Java 23** (Spring Boot)
- **Spring Security** with JWT
- **Spring Web** (REST APIs)
- **PostgreSQL** (for user and post storage)
- **Maven** for dependency management

## Getting Started

### Prerequisites
- Java JDK 17+
- Maven 3.8+
- PostgreSQL (or any preferred relational database)

### Running the Backend

1. Clone the repository:
   ```bash
   git clone <repo-url>
   cd artgallery-backend
