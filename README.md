# 🫀 Organ Donation Management System

A Java desktop application (Client–Server via RMI) for managing organ donors, patients, hospitals, blood details, and donor–recipient compatibility matching.

| | |
|---|---|
| **Student** | LENDZONDZO KLEIN |
| **Registration No.** | 27226 |
| **Project Type** | Java RMI Client–Server Application |

---

## 📋 Table of Contents

- [Features](#-features)
- [Technologies](#-technologies)
- [Architecture](#-architecture)
- [Project Structure](#-project-structure)
- [Requirements](#-requirements)
- [Setup](#-setup)
- [Database Schema (Entities)](#-database-schema-entities)
- [How to Use](#-how-to-use)
- [Author](#-author)

---

## ✨ Features

- **Secure login** — Authentication screen with OTP verification dialog
- **Donor management** — Register, update, and track organ donors
- **Patient management** — Register patients awaiting transplantation, with urgency level tracking
- **Hospital management** — Manage hospitals involved in the donation network
- **Organ tracking** — Track organ type, conservation state, and transplantation status
- **Blood details management** — Record and manage blood type information
- **Compatibility matching** — Automated donor–recipient match testing and compatibility logic
- **Notifications** — OTP generation, WhatsApp notifications, and ActiveMQ messaging for real-time alerts
- **Data export** — Export records via the built-in export utility

---

## 🛠 Technologies

| Layer            | Technology                          |
|-------------------|--------------------------------------|
| UI (Client)       | Java Swing (NetBeans forms)         |
| Communication     | Java RMI (Remote Method Invocation) |
| Persistence       | Hibernate (JPA) / MySQL             |
| Messaging         | Apache ActiveMQ                     |
| Notifications     | WhatsApp Sender utility, OTP Generator |
| Build             | Apache Ant (NetBeans project)       |

---

## 🏗 Architecture

The system follows a **Client–Server** model over RMI:

- **Server (`OrganDonationMgtSystemServer27226`)** — Exposes remote services (Donor, Hospital, MatchTest, Organ, Patient, Blood) backed by DAOs and Hibernate, bound to an RMI registry on **port 3159**.
- **Client (`OrganDonationMgtSystemClient27226`)** — Swing desktop UI that connects to the server's RMI registry and calls the remote services through shared service interfaces.

```
Client (Swing UI)  ──RMI──►  Server (RMI Registry :3159)  ──Hibernate──►  MySQL
```

---

## 📁 Project Structure

```
Organ-Donation-Management-System-main/
├── OrganDonationMgtSystemServer27226/
│   └── src/
│       ├── controller/Server.java         # RMI registry entry point (port 3159)
│       ├── dao/                           # Hibernate DAOs (Donor, Patient, Organ, Hospital, MatchTest, Blood)
│       ├── logic/                         # Compatibility checking logic
│       ├── model/                         # Entities & enums (Donor, Patient, Organ, Hospital, MatchTest, BloodDetails)
│       ├── service/                       # Remote service interfaces
│       ├── service/implementation/        # Remote service implementations
│       └── hibernate.cfg.xml              # Database connection configuration
│
└── OrganDonationMgtSystemClient27226/
    └── src/
        ├── model/                         # Shared entities & enums (mirrored from server)
        ├── service/                       # Remote service interfaces (client-side stubs)
        ├── util/                          # OTPGenerator, WhatsAppSender, ActiveMQ Producer/Consumer, Exportation
        └── view/                          # Swing panels: Login, Main, Donor, Hospital, Organ, Patient, MatchTest, Blood
```

---

## ✅ Requirements

- Java JDK 8 or higher
- NetBeans IDE (recommended, project uses NetBeans/Ant build files)
- MySQL / MariaDB
- Apache ActiveMQ (for messaging/notification features)
- Hibernate ORM libraries (bundled via project libraries)

---

## ⚙️ Setup

### 1. Create the database

Create a MySQL database matching the name configured in `hibernate.cfg.xml` (default: `organ_donation`). Hibernate is set to `hibernate.hbm2ddl.auto = update`, so tables are created/updated automatically from the entity models on first run — no manual SQL script needed.

### 2. Configure the database connection

Edit `OrganDonationMgtSystemServer27226/src/hibernate.cfg.xml`:

```xml
<property name="hibernate.connection.url">jdbc:mysql://localhost:3306/organ_donation?zeroDateTimeBehavior=convertToNull</property>
<property name="hibernate.connection.username">YOUR_MYSQL_USERNAME</property>
<property name="hibernate.connection.password">YOUR_MYSQL_PASSWORD</property>
```

> ⚠️ **Security tip:** avoid committing real database credentials to a public repository. Consider moving them to a local config file excluded via `.gitignore`.

### 3. Start the server

1. Open `OrganDonationMgtSystemServer27226` in NetBeans.
2. Run `controller/Server.java`.
3. Confirm the console shows: `Server running on port 3159`.

### 4. Start the client

1. Open `OrganDonationMgtSystemClient27226` in NetBeans.
2. Run the project (`Loginframe.java` as the entry point).
3. Log in and navigate through the Main panel to access Donor, Hospital, Organ, Patient, Blood, and Match Test panels.

---

## 🗄 Database Schema (Entities)

| Entity          | Purpose                                              |
|-------------------|-------------------------------------------------------|
| `Donor`           | Registered organ donors                              |
| `Patient`         | Patients awaiting organ transplantation               |
| `Organ`           | Organ records — type, conservation state, status      |
| `Hospital`        | Partner hospitals in the donation network              |
| `MatchTest`       | Donor–recipient compatibility test results            |
| `BloodDetails`    | Blood type records linked to donors/patients           |

**Key enumerations:**

| Enum                | Values |
|-----------------------|--------|
| `EBloodType`          | A_POSITIVE, A_NEGATIVE, B_POSITIVE, B_NEGATIVE, AB_POSITIVE, AB_NEGATIVE, O_POSITIVE, O_NEGATIVE |
| `EOrganType`          | HEART, KIDNEY, LIVER, LUNG, PANCREAS, CORNEA |
| `EConservation`       | EXCELLENT, GOOD, FAIR, POOR, EXPIRED |
| `ETransplantation`    | AVAILABLE, MATCHING, RESERVED, IN_TRANSIT, TRANSPLANTED, EXPIRED |
| `EUrgencyLevel`       | LOW, MEDIUM, HIGH, CRITICAL, EMERGENCY |

---

## 🚀 How to Use

1. Launch the **Server** first, then the **Client**.
2. Log in through the **Login** screen (OTP verification may be required).
3. From the **Main** dashboard, navigate to:
   - **Donor Panel** — register/manage donors
   - **Patient Panel** — register/manage patients and urgency levels
   - **Organ Panel** — track organs, conservation state, and transplantation status
   - **Hospital Panel** — manage partner hospitals
   - **Blood Details Panel** — manage blood type records
   - **Match Test Panel** — run compatibility checks between donors and patients
4. Export records as needed via the export utility.

---

## 👤 Author

**LENDZONDZO KLEIN** — Registration No. **27226**
Java Client–Server (RMI) Project
