# Hospital Appointment System

A Java-based Hospital Appointment System built using Core Java, JDBC, and Oracle SQL. The project was developed to understand how a real-world application can be structured using a layered architecture.

## Overview

The system supports three types of users: patients, doctors, and administrators.

Patients can register, log in, search for doctors, book appointments, view their appointment history, and cancel appointments.

Administrators can manage doctors and view all appointments in the system.

## Features

### Patient

- **Register and Login** - Create an account and access the system.
- **View Doctors** - Browse available doctors.
- **Search Doctors** - Search doctors by specialization.
- **Book Appointment** - Book an appointment with a selected doctor.
- **Appointment History** - View appointment history.
- **Cancel Appointment** - Cancel an existing appointment.

### Admin

- **Admin Login** - Access the administration section.
- **Add Doctors** - Add new doctors to the system.
- **Remove Doctors** - Remove doctors from the system.
- **View Appointments** - View all appointments.

## Technologies Used

- **Java** - Application logic and user interaction.
- **JDBC** - Connects the Java application to Oracle.
- **Oracle SQL** - Stores and manages application data.
- **Eclipse IDE** - Development environment.
- **Git and GitHub** - Version control and project management.

## Project Structure

The project follows a layered architecture where each layer has a specific responsibility.

- **Model** - Represents entities such as Patient, Doctor, and Appointment.
- **DAO** - Handles database operations and SQL queries.
- **Service** - Contains the application's business logic.
- **DB** - Manages the database connection.
- **Main** - Handles user input, menus, and application flow.

## Database

The application uses Oracle SQL to store patient, doctor, appointment, and admin information.

Main tables:

- `patients`
- `doctors`
- `appointments`
- `admins`

## What I Learned

- Connecting Java applications to Oracle using JDBC.
- Using PreparedStatements for SQL queries.
- Working with primary keys, foreign keys, and sequences.
- Structuring an application using DAO and Service layers.
- Managing a project using Git and GitHub.

## How to Run

### Requirements

- Java JDK 8 or above
- Oracle Database
- Eclipse IDE
- `ojdbc11.jar`

### Steps

1. Clone the repository.
2. Create the required Oracle database tables.
3. Create the required sequences.
4. Configure the database credentials in `DBConnection.java`.
5. Add `ojdbc11.jar` to the project build path.
6. Run `Main.java`.
