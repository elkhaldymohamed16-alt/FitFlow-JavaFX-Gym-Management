🏋️ FitFlow - Gym Management System
![Java](https://img.shields.io/badge/Java-21-orange) ![JavaFX](https://img.shields.io/badge/JavaFX-21-blue) ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-12%2B-336791) ![Maven](https://img.shields.io/badge/Maven-3.8%2B-C71A36)

**A modern JavaFX desktop application for comprehensive gym management with automated membership tracking**

[Features](#-features) • [Tech Stack](#️-tech-stack) • [Installation](#-installation) • [Architecture](#️-architecture) • [Database Schema](#-database-schema)

---

## 🎯 Overview

FitFlow is an academic full-stack desktop application demonstrating professional gym management capabilities. Built with JavaFX and PostgreSQL, the system provides a complete solution for managing gym members, coaches, and memberships with automated expiration tracking running in background threads.

The core innovation lies in the **automated membership watcher** that continuously monitors membership expirations and provides real-time notifications, ensuring no member goes unnoticed. The application showcases modern Java development practices including Streams API, lambda expressions, multithreading, and clean layered architecture.

---

## ✨ Features

### 👤 Member Management
| Feature | Description |
|---------|-------------|
| 📋 Full CRUD Operations | Add, view, update, and delete member records |
| 💳 Membership Tracking | Support for Monthly and Yearly membership types |
| 📅 Date Management | Automatic start/end date tracking with validation |
| 🔔 Expiration Alerts | Real-time notifications for memberships expiring within 7 days |
| 📱 Contact Management | Phone numbers and contact details |
| 🔍 Member Search | Quick lookup and filtering capabilities |
| 📊 Table View | Interactive JavaFX TableView with sorting |

### 🏃 Coach Management
| Feature | Description |
|---------|-------------|
| 👨‍🏫 Coach Profiles | Complete coach information management |
| 🎯 Specialty Tracking | Track coach expertise (Yoga, Cardio, Strength Training, etc.) |
| 📞 Contact Details | Phone numbers and availability |
| 📊 Assignment Overview | View coach workload and assignments |
| ✏️ Full CRUD | Add, edit, and delete coach records |

### 🔐 Authentication & Security
| Feature | Description |
|---------|-------------|
| 🔑 User Registration | Secure account creation with validation |
| 🔒 Login System | Username/email authentication |
| ✅ Password Validation | Minimum 4 characters requirement |
| 👤 Session Management | Singleton pattern for persistent user sessions |
| 🛡️ Input Sanitization | Protection against invalid inputs |
| 🚪 Secure Logout | Clean session termination |

### 📊 System Overview Dashboard
| Feature | Description |
|---------|-------------|
| 📈 Real-time Statistics | Active members, coaches, and revenue metrics |
| 💰 Revenue Tracking | Calculate monthly and yearly revenue |
| 📉 Membership Distribution | Visual pie charts using JavaFX Charts |
| ⚠️ Expiration Warnings | Highlighted alerts for memberships expiring soon |
| 📋 Activity Log | Recent system activities with timestamps |
| 🎨 Modern UI | Clean, intuitive interface with custom CSS |
| 🔄 Auto-refresh | Background thread updates every 24 hours |

---

## 🛠️ Tech Stack

### Backend
```
Java 21                →  Core Programming Language
Maven                  →  Build & Dependency Management
HikariCP 5.1.0         →  High-performance Connection Pooling
PostgreSQL JDBC 42.7.2 →  Database Driver
SLF4J 2.0.12           →  Logging Framework
```

### Frontend
```
JavaFX 21              →  Desktop UI Framework
FXML                   →  Declarative UI Layout
CSS                    →  Custom Styling & Theming
Ikonli FontAwesome     →  Modern Icon Integration
JavaFX Charts          →  Data Visualization (Pie Charts)
```

### Database
```
PostgreSQL 12+         →  Relational Database
JDBC                   →  Database Connectivity
SQL                    →  Query Language
```

### Architecture Patterns
```
MVC (Model-View-Controller)  →  Separation of Concerns
DAO Pattern                   →  Data Access Abstraction
Dependency Injection          →  Manual DI for Loose Coupling
Singleton Pattern             →  UserSession & SceneManager
Observer Pattern              →  Real-time UI Updates
Multithreading                →  Background Automation
```

### Modern Java Features
```
Streams API                   →  Efficient Data Processing
Lambda Expressions            →  Functional Programming
Optional                      →  Null Safety
LocalDate                     →  Modern Date/Time API
Collections Framework         →  Data Structures
```

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                        JAVAFX CLIENT                             │
│                     (Desktop Application)                        │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                         VIEW LAYER                               │
│  ┌────────────┐  ┌────────────┐  ┌────────────┐  ┌──────────┐  │
│  │  Login     │  │  Register  │  │  Members   │  │ Overview │  │
│  │  (FXML)    │  │  (FXML)    │  │  (FXML)    │  │  (FXML)  │  │
│  └────────────┘  └────────────┘  └────────────┘  └──────────┘  │
│  ┌────────────┐  ┌────────────┐                                 │
│  │  Coaches   │  │ Main View  │                                 │
│  │  (FXML)    │  │  (FXML)    │        + style.css              │
│  └────────────┘  └────────────┘                                 │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                      CONTROLLER LAYER                            │
│  ┌────────────────┐  ┌────────────────┐  ┌──────────────────┐  │
│  │LoginController │  │MembersController│  │CoachesController │  │
│  │(UI Logic)      │  │(UI Logic)       │  │(UI Logic)        │  │
│  └────────────────┘  └────────────────┘  └──────────────────┘  │
│  ┌─────────────────┐  ┌────────────────────────────────────┐   │
│  │RegisterController│  │OverviewController (Dashboard)      │   │
│  │(UI Logic)        │  │(UI Logic + Charts)                 │   │
│  └─────────────────┘  └────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                       SERVICE LAYER                              │
│  ┌─────────────┐  ┌──────────────┐  ┌──────────────────────┐   │
│  │ AuthService │  │MemberService │  │ CoachService         │   │
│  │ (Business)  │  │(Business)    │  │ (Business)           │   │
│  └─────────────┘  └──────────────┘  └──────────────────────┘   │
│  ┌──────────────────┐  ┌───────────────────────────────────┐   │
│  │StatisticsService │  │ SystemOverviewService             │   │
│  │(Analytics)       │  │ (Dashboard Logic)                 │   │
│  └──────────────────┘  └───────────────────────────────────┘   │
│                                                                  │
│  ┌──────────────────────────────────────────────────────────┐   │
│  │  MembershipExpirationWatcher (Background Thread)         │   │
│  │  → Daemon thread scans every 24 hours                    │   │
│  │  → Detects memberships expiring in 1-7 days              │   │
│  │  → Pushes real-time notifications to UI                  │   │
│  └──────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                         DAO LAYER                                │
│  ┌──────────────────┐  ┌──────────────────┐  ┌──────────────┐  │
│  │PostgreSQLUserDAO │  │PostgreSQLMemberDAO│  │PostgreSQL    │  │
│  │(Data Access)     │  │(Data Access)      │  │CoachDAO      │  │
│  └──────────────────┘  └──────────────────┘  └──────────────┘  │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │          UserDAO, MemberDAO, CoachDAO Interfaces        │   │
│  │          (Abstraction for future implementations)       │   │
│  └─────────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────────┘
                              │ JDBC + HikariCP
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                    POSTGRESQL DATABASE                           │
│                                                                  │
│    ┌─────────┐      ┌─────────┐      ┌────────┐                │
│    │ members │      │ coaches │      │ users  │                │
│    │---------│      │---------│      │--------│                │
│    │ id (PK) │      │ id (PK) │      │ id (PK)│                │
│    │ name    │      │ name    │      │username│                │
│    │ phone   │      │specialty│      │email   │                │
│    │ m_type  │      │ phone   │      │password│                │
│    │start_dt │      └─────────┘      └────────┘                │
│    │ end_dt  │                                                  │
│    └─────────┘                                                  │
└─────────────────────────────────────────────────────────────────┘
```

---

## 📦 Prerequisites

Ensure you have the following installed:

- ☕ **Java Development Kit (JDK) 21** or higher
- 🐘 **PostgreSQL 12+** database server
- 📦 **Apache Maven 3.8+** build tool
- 💻 **IDE** (IntelliJ IDEA recommended) or command line

---

## 🚀 Installation

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/elkhaldymohamed16-alt/FitFlow-JavaFX-Gym-Management.git
cd FitFlow-JavaFX-Gym-Management
```

### 2️⃣ Setup PostgreSQL Database

```bash
# Start PostgreSQL service
# Windows: Start PostgreSQL from Services or pgAdmin
# Linux/Mac: sudo systemctl start postgresql

# Create database
psql -U postgres
CREATE DATABASE fitflow_db;
\q
```

### 3️⃣ Configure Database Connection

Edit `src/main/java/com/fitflow/config/AppConfig.java`:

```java
public class AppConfig {
    public static final String DB_URL = "jdbc:postgresql://localhost:5432/fitflow_db";
    public static final String DB_USER = "postgres";          // Your PostgreSQL username
    public static final String DB_PASSWORD = "your_password"; // Your PostgreSQL password
}
```

### 4️⃣ Build the Project

```bash
# Install dependencies and compile
mvn clean install
```

### 5️⃣ Run the Application

```bash
# Launch JavaFX application
mvn javafx:run
```

**Alternative: Run from IDE**
1. Open project in IntelliJ IDEA
2. Navigate to `src/main/java/com/fitflow/Main.java`
3. Right-click → Run `Main.main()`

---

## ⚙️ Configuration

### Automatic Database Initialization

The application automatically creates required tables on first launch using [schema.sql](schema.sql). No manual SQL execution needed!

**Tables created:**
- `users` - Authentication credentials
- `members` - Member records and subscriptions
- `coaches` - Coach profiles and specialties

### Connection Pool Settings (HikariCP)

Default configuration in [DatabaseConfig.java](src/main/java/com/fitflow/config/DatabaseConfig.java):

```java
config.setMaximumPoolSize(10);      // Maximum 10 concurrent connections
config.setMinimumIdle(2);            // Keep 2 idle connections ready
config.setConnectionTimeout(30000);  // 30 seconds timeout
config.setIdleTimeout(600000);       // 10 minutes idle timeout
```

### Background Automation

The `MembershipExpirationWatcher` thread:
- Runs as a **daemon thread** (stops when app closes)
- Scans every **24 hours** automatically
- Can be **manually triggered** via UI
- Checks memberships expiring in **1-7 days**

```java
// Manual trigger example
expirationWatcher.triggerScan();
```

---

## 📁 Project Structure

```
FitFlow/
│
├── src/
│   ├── main/
│   │   ├── java/com/fitflow/
│   │   │   ├── Main.java                    # Application entry point
│   │   │   │
│   │   │   ├── config/
│   │   │   │   ├── AppConfig.java           # Application configuration
│   │   │   │   └── DatabaseConfig.java      # HikariCP connection pool setup
│   │   │   │
│   │   │   ├── controller/                  # JavaFX Controllers (UI Logic)
│   │   │   │   ├── LoginController.java
│   │   │   │   ├── RegisterController.java
│   │   │   │   ├── MainController.java      # Main dashboard navigation
│   │   │   │   ├── MembersController.java
│   │   │   │   ├── CoachesController.java
│   │   │   │   └── OverviewController.java  # Statistics & charts
│   │   │   │
│   │   │   ├── dao/                         # Data Access Layer
│   │   │   │   ├── MemberDAO.java           # Interface
│   │   │   │   ├── PostgreSQLMemberDAO.java # PostgreSQL implementation
│   │   │   │   ├── CoachDAO.java            # Interface
│   │   │   │   ├── PostgreSQLCoachDAO.java  # PostgreSQL implementation
│   │   │   │   ├── UserDAO.java             # Interface
│   │   │   │   ├── PostgreSQLUserDAO.java   # PostgreSQL implementation
│   │   │   │   └── CSVMemberDAO.java        # CSV implementation (alternative)
│   │   │   │
│   │   │   ├── model/                       # Domain Models (POJOs)
│   │   │   │   ├── Member.java              # Member entity
│   │   │   │   ├── Coach.java               # Coach entity
│   │   │   │   ├── User.java                # User entity
│   │   │   │   ├── MembershipType.java      # ENUM (MONTHLY, YEARLY)
│   │   │   │   ├── Activity.java            # Activity log entry
│   │   │   │   └── Notification.java        # Notification entity
│   │   │   │
│   │   │   ├── service/                     # Business Logic Layer
│   │   │   │   ├── AuthService.java         # Authentication logic
│   │   │   │   ├── MemberService.java       # Member business rules
│   │   │   │   ├── CoachService.java        # Coach business rules
│   │   │   │   ├── StatisticsService.java   # Analytics calculations
│   │   │   │   └── SystemOverviewService.java # Dashboard aggregation
│   │   │   │
│   │   │   ├── util/                        # Utilities
│   │   │   │   ├── SceneManager.java        # Navigation manager
│   │   │   │   ├── UserSession.java         # Singleton session management
│   │   │   │   ├── DatabaseInitializer.java # Schema setup
│   │   │   │   └── MembershipExpirationWatcher.java # Background thread
│   │   │   │
│   │   │   └── exception/
│   │   │       ├── FitFlowException.java    # Base exception
│   │   │       └── InvalidCredentialsException.java
│   │   │
│   │   └── resources/com/fitflow/view/      # UI Resources
│   │       ├── Login.fxml                   # Login view layout
│   │       ├── Register.fxml                # Registration view layout
│   │       ├── main-view.fxml               # Main dashboard layout
│   │       ├── members.fxml                 # Members management layout
│   │       ├── coaches.fxml                 # Coaches management layout
│   │       ├── overview.fxml                # Statistics dashboard layout
│   │       └── style.css                    # Global custom styles
│   │
│   └── test/java/                           # Unit tests (expandable)
│
├── pom.xml                                  # Maven dependencies & plugins
├── schema.sql                               # Database schema DDL
├── members.csv                              # Sample member data
├── QUICK_START.md                           # Quick start guide
├── GITHUB_SETUP.md                          # GitHub deployment guide
└── README.md                                # This file
```

---

## 🗃️ Database Schema

### Tables Overview

#### **members** table
```sql
CREATE TABLE IF NOT EXISTS members (
    id               VARCHAR(50) PRIMARY KEY,
    name             VARCHAR(100) NOT NULL,
    phone            VARCHAR(20),
    membership_type  VARCHAR(20) NOT NULL,  -- 'MONTHLY' | 'YEARLY'
    start_date       DATE NOT NULL,
    end_date         DATE NOT NULL
);
```

#### **coaches** table
```sql
CREATE TABLE IF NOT EXISTS coaches (
    id          VARCHAR(50) PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    specialty   VARCHAR(100) NOT NULL,   -- 'Yoga', 'Strength Training', 'Cardio', etc.
    phone       VARCHAR(20)
);
```

#### **users** table
```sql
CREATE TABLE IF NOT EXISTS users (
    id          SERIAL PRIMARY KEY,
    username    VARCHAR(50) UNIQUE NOT NULL,
    email       VARCHAR(100) NOT NULL,
    password    VARCHAR(100) NOT NULL      -- Plain text (academic project)
);
```

### Sample Queries

**Find memberships expiring within 7 days:**
```sql
SELECT * FROM members 
WHERE end_date BETWEEN CURRENT_DATE AND CURRENT_DATE + INTERVAL '7 days'
ORDER BY end_date ASC;
```

**Get active vs expired members:**
```sql
SELECT 
    COUNT(*) as total_members,
    SUM(CASE WHEN end_date >= CURRENT_DATE THEN 1 ELSE 0 END) as active_members,
    SUM(CASE WHEN end_date < CURRENT_DATE THEN 1 ELSE 0 END) as expired_members
FROM members;
```

**Calculate total revenue:**
```sql
SELECT 
    SUM(CASE 
        WHEN membership_type = 'MONTHLY' THEN 50  -- $50/month
        WHEN membership_type = 'YEARLY' THEN 500  -- $500/year
        ELSE 0 
    END) as total_revenue
FROM members
WHERE end_date >= CURRENT_DATE;
```

**Get membership distribution:**
```sql
SELECT 
    membership_type,
    COUNT(*) as count,
    ROUND(COUNT(*) * 100.0 / SUM(COUNT(*)) OVER(), 2) as percentage
FROM members
GROUP BY membership_type;
```

---

## 🎨 Code Examples

### Using Java Streams API

**Filter active members:**
```java
public long getActiveMembersCount() throws FitFlowException {
    return memberDAO.getAllMembers().stream()
            .filter(member -> !member.getEndDate().isBefore(LocalDate.now()))
            .count();
}
```

**Group members by membership type:**
```java
public Map<MembershipType, Long> getMembersCountByType() throws FitFlowException {
    return memberDAO.getAllMembers().stream()
            .collect(Collectors.groupingBy(
                Member::getMembershipType,
                Collectors.counting()
            ));
}
```

**Calculate total revenue with Streams:**
```java
public double calculateTotalRevenue() throws FitFlowException {
    return memberDAO.getAllMembers().stream()
            .filter(m -> !m.getEndDate().isBefore(LocalDate.now()))
            .mapToDouble(m -> m.getMembershipType() == MembershipType.MONTHLY ? 50.0 : 500.0)
            .sum();
}
```

### Multithreading (Background Watcher)

```java
public class MembershipExpirationWatcher implements Runnable {
    private volatile boolean running = true;
    
    @Override
    public void run() {
        while (running) {
            try {
                performScan(); // Check for expiring memberships
                
                synchronized (this) {
                    if (!scanPending && running) {
                        this.wait(86400000); // Wait 24 hours
                    }
                    scanPending = false;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
```

### Lambda Expressions (Event Handlers)

```java
// Button actions using lambda expressions
navMembersBtn.setOnAction(e -> showMemberSection());
navCoachesBtn.setOnAction(e -> showCoachSection());
logoutBtn.setOnAction(e -> handleLogout());

// Table row selection
membersTable.getSelectionModel().selectedItemProperty()
    .addListener((obs, oldSelection, newSelection) -> {
        if (newSelection != null) {
            populateFormWithMember(newSelection);
        }
    });
```

---

## 🔧 Key Design Patterns

| Pattern | Implementation | Purpose |
|---------|----------------|---------|
| **MVC** | Separate Controllers, Models, FXML Views | Separation of concerns and maintainability |
| **DAO Pattern** | Interface-based data access (MemberDAO, CoachDAO, UserDAO) | Database abstraction and flexibility |
| **Dependency Injection** | Constructor injection in services | Loose coupling and testability |
| **Singleton** | UserSession, SceneManager | Single instance management across app |
| **Observer** | Background thread notifications | Real-time UI updates |
| **Factory (implicit)** | DatabaseConfig creates connections | Centralized resource creation |

---

## 🚦 Usage Guide

### 1️⃣ Registration & Login

1. Launch the application
2. Click **"Register"** to create a new account
3. Fill in username, email (must contain @ and .), and password (min 4 chars)
4. Click **"Register"** button
5. Login with your credentials

### 2️⃣ Dashboard Overview

After login, the main dashboard displays:
- **System Statistics**: Total members, active members, coaches
- **Revenue Analytics**: Calculated based on membership types
- **Pie Chart**: Visual membership distribution (Monthly vs Yearly)
- **Activity Log**: Recent system activities with timestamps
- **Notifications**: Expiring memberships within 7 days

### 3️⃣ Managing Members

**Add a Member:**
1. Navigate to **"Members"** section from sidebar
2. Fill in the form:
   - Member ID (e.g., M001, M002)
   - Full name
   - Phone number
   - Membership type (Monthly/Yearly)
   - Start date
   - End date
3. Click **"Add Member"**

**Update a Member:**
1. Select a member from the table
2. Form will auto-populate with their details
3. Modify any fields
4. Click **"Update Member"**

**Delete a Member:**
1. Select a member from the table
2. Click **"Delete Member"**
3. Confirm deletion in the dialog

### 4️⃣ Managing Coaches

Similar workflow to members:
1. Navigate to **"Coaches"** section
2. Use Add/Update/Delete buttons
3. Specify coach specialty (e.g., "Yoga Instructor", "Personal Trainer")

### 5️⃣ Notifications

The system automatically:
- Scans for expiring memberships every 24 hours
- Shows notifications for memberships expiring in **1-7 days**
- Displays notification count badge
- Allows dismissing individual notifications
- Updates activity log in real-time

---

## 📸 Screenshots

### Login Screen
Professional authentication interface with input validation and error messages.

### Dashboard Overview
Real-time statistics, pie charts, activity logs, and notification center.

### Member Management
Comprehensive CRUD operations with TableView and form integration.

### Coach Management
Track coach profiles, specialties, and contact information.

*(Add screenshots to `docs/screenshots/` folder)*

---

## 🐛 Troubleshooting

### Common Issues

**Issue:** `Connection refused` or `Could not connect to database`
- **Solution:** Ensure PostgreSQL is running on port 5432
- Check database credentials in `AppConfig.java`
- Verify database `fitflow_db` exists

**Issue:** `Module not found` JavaFX errors
- **Solution:** Always use `mvn javafx:run` instead of `java -jar`
- Ensure JDK 21 is properly installed and JAVA_HOME is set
- Verify Maven is using JDK 21: `mvn -version`

**Issue:** Notifications not appearing
- **Solution:** The background thread runs every 24 hours by default
- Use the "Trigger Scan" button to force an immediate check
- Ensure there are members with end dates within the next 7 days

**Issue:** Tables not created automatically
- **Solution:** Check database connection logs
- Manually execute `schema.sql` in PostgreSQL:
  ```bash
  psql -U postgres -d fitflow_db -f schema.sql
  ```

**Issue:** JavaFX CSS not loading
- **Solution:** Verify `style.css` is in `src/main/resources/com/fitflow/view/`
- Check that resources are being copied to `target/classes/`
- Clean and rebuild: `mvn clean install`

---

## 🎓 Academic Context

This project was developed as part of a **Java Programming Course**, demonstrating:

✅ **Object-Oriented Programming** (Encapsulation, Inheritance, Polymorphism)  
✅ **Design Patterns** (DAO, Singleton, Observer, MVC, Dependency Injection)  
✅ **Java 8+ Features** (Streams API, Lambda Expressions, Optional, LocalDate)  
✅ **Multithreading & Concurrency** (Background threads, synchronization)  
✅ **Database Integration** (JDBC, Connection Pooling with HikariCP)  
✅ **JavaFX UI Development** (FXML, CSS, Scene Builder, Charts)  
✅ **Exception Handling** (Custom exceptions, try-catch-finally)  
✅ **Software Architecture** (Layered architecture, separation of concerns)  
✅ **Maven Build System** (Dependency management, plugins)  
✅ **Version Control** (Git, GitHub)  

---

## 🤝 Contributing

This is an academic project, but contributions and improvements are welcome!

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📝 Future Enhancements

- [ ] **Security**: Password hashing with BCrypt or Argon2
- [ ] **Email Integration**: Send email notifications for expiring memberships
- [ ] **Payment System**: Track payments, invoices, and transaction history
- [ ] **Attendance Tracking**: Check-in/check-out system with timestamps
- [ ] **Equipment Management**: Inventory tracking for gym equipment
- [ ] **REST API**: Build Spring Boot backend for mobile app integration
- [ ] **Reports**: PDF/Excel export for member reports and analytics
- [ ] **Advanced Analytics**: Charts for attendance trends, revenue forecasts
- [ ] **Role-Based Access**: Admin, Staff, and Member roles
- [ ] **Workout Plans**: Assign personalized workout plans to members

---

## 👨‍💻 Author

**Mohamed Elkhaldy**

[![GitHub](https://img.shields.io/badge/GitHub-elkhaldymohamed16--alt-181717?logo=github&logoColor=white)](https://github.com/elkhaldymohamed16-alt)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-0077B5?logo=linkedin&logoColor=white)](https://linkedin.com/in/yourprofile)
[![Email](https://img.shields.io/badge/Email-Contact-D14836?logo=gmail&logoColor=white)](mailto:your.email@example.com)

---

## 📄 License

This project was created for **academic purposes** as part of a software engineering curriculum.

Feel free to use this code for learning, but please provide attribution when sharing or building upon it.

---

## 🙏 Acknowledgments

- **Professor/Instructor** - For project guidance and requirements
- **JavaFX Community** - Excellent desktop framework and documentation
- **PostgreSQL Team** - Robust and reliable database system
- **HikariCP** - High-performance connection pooling library
- **Ikonli** - Beautiful icon integration for JavaFX
- **Maven Central** - Dependency management and repositories

---

<div align="center">

**Built with ❤️ using Java, JavaFX & PostgreSQL**

*Demonstrating modern desktop application development with enterprise-grade patterns*

⭐ **Star this repository if you find it helpful!** ⭐

---

**Repository:** [FitFlow-JavaFX-Gym-Management](https://github.com/elkhaldymohamed16-alt/FitFlow-JavaFX-Gym-Management)

</div>
