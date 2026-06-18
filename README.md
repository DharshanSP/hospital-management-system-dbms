# Hospital Management System (DBMS Project)

A desktop-based **Hospital Management System** built with **Java Swing** and **MySQL**. This application allows hospital staff to manage patient registration, room allocation, employee records, ambulance services, and more through an intuitive GUI.

---

## Screenshots

### Login Screen
![Login Screen](login_screenshot.png)

### Assignment Screenshots  
*(Project requirements and documentation)*

| | | |
|---|---|---|
| ![SS 1](IMG-20250526-WA0008.jpg) | ![SS 2](IMG-20250526-WA0009.jpg) | ![SS 3](IMG-20250526-WA0010.jpg) |

---

## Features

### Authentication
- Secure login with username and password verification against the database.

### Reception Dashboard
- Central navigation hub with buttons for all modules:
  - Add Patient / Room / Department / Employee Info
  - Patient Info / Patient Discharge / Update Patient
  - Ambulance / Search Room / Logout

### Patient Management (CRUD)
| Operation | Description |
|-----------|-------------|
| **Create** | Register new patients with ID type (Aadhaar/Voter ID/Driving License), name, gender, disease, room assignment, date, and deposit amount |
| **Read** | View all patient records in a table format with columns: ID, Number, Name, Gender, Disease, Room, Time, Deposit |
| **Update** | Modify patient room, in-time, and deposit details |
| **Delete** | Discharge patients — removes the patient record and marks the room as available |

### Room Management
- View all rooms with availability status, pricing, and ward type.
- Search rooms by availability (Available / Occupied).
- Automatic room status update: room becomes **Occupied** when a patient is admitted and **Available** when discharged.

### Department Information
- Browse hospital departments and their contact phone numbers.

### Employee Information
- View employee records including name, age, phone number, salary, email, and Aadhaar.

### Ambulance Services
- View ambulance fleet details: driver name, gender, car name, availability, and location.

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| **Frontend (GUI)** | Java Swing / AWT |
| **Backend Logic** | Java 8 (JDK 1.8) |
| **Database** | MySQL 8 |
| **Database Connectivity** | JDBC (MySQL Connector/J 8.0.33) |
| **Build/Run** | PowerShell script (`build.ps1`) |

### Project Structure

```
├── db/                          # Java source files
│   ├── Login.java               # Authentication form
│   ├── Reception.java           # Main dashboard
│   ├── New_Patient.java         # Patient registration
│   ├── All_Patient_Info.java    # View all patients
│   ├── Patient_Update.java      # Update patient details
│   ├── Patient_Discharge.java   # Discharge patient
│   ├── Room.java                # Room information
│   ├── SearchRoom.java          # Search rooms by status
│   ├── Department.java          # Department directory
│   ├── Employee_Info.java       # Employee records
│   ├── Ambulance.java           # Ambulance information
│   ├── conn.java                # Database connection utility
│   ├── TableUtils.java          # ResultSet to TableModel converter
│   ├── IconLoader.java          # Image loading utility
│   └── db.properties            # Database configuration
├── lib/                         # External libraries
│   └── mysql-connector-j-8.0.33.jar
├── build.ps1                    # PowerShell build & run script
├── build.bat                    # Batch build script
└── .gitignore
```

---

## Database Schema

The application uses a MySQL database named `HospitalManagementSystem` with the following tables:

| Table | Columns |
|-------|---------|
| **login** | `ID`, `Password` |
| **Patient_Info** | `ID`, `Number`, `Name`, `Gender`, `Disease`, `Room`, `Time`, `Deposit` |
| **Room** | `Room_No`, `Availability`, `Price`, `Ward_Type` (or `Bed_Type`) |
| **department** | `Department`, `Phone_Number` |
| **employee_info** | `Name`, `Age`, `Phone_No`, `Salary`, `Email`, `Aadhar` |
| **Ambulance** | `Name`, `Gender`, `Car_Name`, `Available`, `Location` |

---

## Prerequisites

- **Java 8+** (JDK) installed and on PATH
- **MySQL 8+** server running locally on port 3306
- **MySQL Connector/J** (included in `lib/`)

## Setup & Run

### 1. Create the Database

```sql
CREATE DATABASE HospitalManagementSystem;
USE HospitalManagementSystem;

-- Create tables (see schema above)
-- Insert a login user:
INSERT INTO login VALUES ('admin', 'password');
```

### 2. Configure Database Connection

Edit `db/db.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/HospitalManagementSystem
db.user=root
db.password=your_password
```

### 3. Build & Run

```powershell
powershell -ExecutionPolicy Bypass -File build.ps1
```

Or compile manually:

```bash
javac -cp lib/mysql-connector-j-8.0.33.jar -d out db/*.java
copy db\db.properties out\
java -cp lib/mysql-connector-j-8.0.33.jar;out Hospital.Management.System.Login
```

---

## Improvements Applied

- DB credentials externalized to `db.properties` (no longer hardcoded)
- Fixed wrong column name `Room_Number` → `Room` in patient queries
- Fixed layout bugs (overlapping labels, invisible panels)
- Removed unused imports across all files
- Added build script with automatic dependency management
- Added `.gitignore` for clean version control
