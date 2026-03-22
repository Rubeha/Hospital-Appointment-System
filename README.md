#Hospital Appointment System

A hospital management app built with Java, JDBC, and Oracle SQL — no frameworks, no shortcuts, just pure Java doing its thing.

This was built to practice real-world software design using a proper layered architecture. It handles three types of users — patients, doctors, and an admin — each with their own set of actions.

---

##What It Can Do

### As a Patient, you can:
- Create an account and log in
- Browse all available doctors
- Search for a doctor by their specialization
- Book an appointment and pick a date
- Check your appointment history
- Cancel an appointment if plans change

### As an Admin, you can:
- Log in securely
- Add new doctors to the system
- Remove doctors
- View every appointment in the system


##Built With

Java ->Everything — logic, menus, flow 
JDBC ->Connects Java to the database 
Oracle SQL ->Stores all the data 
Eclipse IDE ->Where the code was written 
Git & GitHub ->Version control 


##How the Code is Structured


HospitalAppointmentSystem/
│
├── src/
│   ├── db/
│   │   └── DBConnection.java        ← one connection, shared everywhere
│   │
│   ├── model/
│   │   ├── Patient.java             ← just holds patient data
│   │   ├── Doctor.java              ← just holds doctor data
│   │   └── Appointment.java         ← just holds appointment data
│   │
│   ├── dao/
│   │   ├── PatientDAO.java          ← all SQL for patients lives here
│   │   ├── DoctorDAO.java           ← all SQL for doctors lives here
│   │   └── AppointmentDAO.java      ← all SQL for appointments lives here
│   │
│   ├── service/
│   │   ├── PatientService.java      ← business logic for patients
│   │   ├── DoctorService.java       ← business logic for doctors
│   │   └── AppointmentService.java  ← business logic for appointments
│   │
│   └── main/
│       └── Main.java                ← where everything starts
│
└── lib/
    └── ojdbc11.jar

The idea is simple — each layer has one job and doesn't interfere with the others. The DAO talks to the database, the Service handles the logic, and Main just deals with the user. Clean and easy to maintain.


##Database Tables

CREATE TABLE patients (
    patient_id   NUMBER PRIMARY KEY,
    full_name    VARCHAR2(100) NOT NULL,
    email        VARCHAR2(100) UNIQUE NOT NULL,
    password     VARCHAR2(100) NOT NULL,
    phone        VARCHAR2(15),
    age          NUMBER,
    gender       VARCHAR2(10),
    created_at   DATE DEFAULT SYSDATE
);

CREATE TABLE doctors (
    doctor_id        NUMBER PRIMARY KEY,
    full_name        VARCHAR2(100) NOT NULL,
    specialization   VARCHAR2(100) NOT NULL,
    email            VARCHAR2(100) UNIQUE NOT NULL,
    phone            VARCHAR2(15),
    available_days   VARCHAR2(100)
);

CREATE TABLE appointments (
    appointment_id   NUMBER PRIMARY KEY,
    patient_id       NUMBER REFERENCES patients(patient_id),
    doctor_id        NUMBER REFERENCES doctors(doctor_id),
    appointment_date DATE NOT NULL,
    status           VARCHAR2(20) DEFAULT 'PENDING',
    reason           VARCHAR2(255)
);

CREATE TABLE admins (
    admin_id   NUMBER PRIMARY KEY,
    username   VARCHAR2(50) UNIQUE NOT NULL,
    password   VARCHAR2(100) NOT NULL
);


##How to Run It Yourself

What you'll need:
- Java JDK 8+
- Oracle Database (XE works fine)
- Eclipse IDE
- ojdbc11.jar

Steps:

1. Clone the repo

git clone https://github.com/Rubeha/Hospital-Appointment-System.git

2. Set up your database — run the CREATE TABLE statements above, then:

CREATE SEQUENCE patient_seq START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE doctor_seq  START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE appt_seq    START WITH 1 INCREMENT BY 1;

-- Insert a default admin (use your own credentials)
INSERT INTO admins VALUES (1, 'your_username', 'your_password');
COMMIT;

>Change the admin credentials in both the database and `Main.java` before running.

3. Open `src/db/DBConnection.java` and update your credentials:
private static final String USERNAME = "your_username";
private static final String PASSWORD = "your_password";


4. Add `ojdbc11.jar` to your build path

5. Run `Main.java` and you're good to go!


##Things I Learned Building This

- How to properly structure a Java project using layered architecture
- Writing safe SQL queries using PreparedStatements (no SQL injection!)
- Using the Singleton pattern for database connections
- How DAO and Service layers work together in real applications
- Managing relationships between tables using foreign keys


##Made by

Rubeha Ramanan
- 🐙 GitHub: [@Rubeha](https://github.com/Rubeha)
- 💼 LinkedIn: [linkedin.com/in/rubeharamanan](https://linkedin.com/in/rubeharamanan)
- 📧 rubeharamanan@gmail.com

