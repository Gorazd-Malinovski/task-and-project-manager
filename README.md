# Task & Project Manager

## Overview

The Task & Project Manager API is a backend application built with Spring Boot
and designed to manage and track organizations, employees, projects and tasks.
It provides a structured system for managing relationships between the entities
and performing operations such as creation, updates, deletion, search, filters.
Data is persisted in database tables using PostgreSQL, with JPA and Hibernate as
handlers for object relational mapping between the application and database model.
The project emphasizes core and fundamental backend concepts and principles while
having a clear layered architecture, RESTful design and a separation of concerns.

## Features

- CRUD operations for supporting application interaction.
- Real-world relationship management between the entities.
- Searching and filtering capabilities for persisted data.
- Transactional operations ensuring atomicity and consistency.
- Clear application exposure through the RESTful endpoints.

## Architecture

- Layered architecture with clear separation of concerns and low coupling:

  - Controller layer (REST API endpoints and mappings)
  - Service layer (Business logic and validation)
  - Repository layer (Database access and querying)
  - Entity layer (JPA-mapped database models)


- DTO pattern for structured and controlled data transfer.
- Custom repository methods for advanced database queries.
- Database persistance using relational database tables.
- JPA and Hibernate for mapping application to database model.
- Global exception handler for centralized error management.
- API key-based authentication for validation and security.

## Tech Stack

- Java 
- Spring Boot
- Spring Data JPA
- Hibernate (ORM)
- PostgreSQL
- Maven

## Goal

The purpose of this project is to demonstrate my interest and passion 
for backend development and server-side technologies. Through building 
this application, I aimed to strengthen my understanding of backend system 
design, RESTful APIs, database-driven applications, layered architecture,
data modeling, entity relationships, while improving my problem-solving and 
software design skills. This project will serve as a strong foundation for
future development work with continued learning and advancing in the field.

## Setup & Usage

### Configuration

Before running the application, environment variables must be configured.
The values are then injected into the application and resolved at runtime.
Once the environment is properly configured the application can bootstrap.

### Database Initialization

The application does not include a data seeder. When first started, 
the database will contain only empty tables with no initial data.

### API Usage

Since the database starts empty, data must first be created using the endpoints.
After creating initial records, all other operations become available, including:

- Retrieving data
- Searching and filtering
- Updating records
- Deleting records
- Managing relationships between entities

This allows the system to be fully populated and used dynamically through API operations.