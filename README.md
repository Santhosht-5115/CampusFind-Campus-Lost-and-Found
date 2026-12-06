# CampusFind – Campus Lost & Found Management Platform

CampusFind is a Java Servlet/JSP web application that helps students report, search, match, and recover lost belongings on campus.

The platform automatically compares lost and found item details, generates match scores, and allows the lost-item owner to visually verify possible matches using uploaded images before confirming the recovery.

## Features

- **User Registration & Login:** Secure student accounts with session-based authentication.
- **Report Lost Items:** Submit lost-item details, including name, category, brand, color, location, date, and photo.
- **Report Found Items:** Upload details and photos of items found on campus.
- **Automatic Matching:** Compares lost and found item details and calculates match scores.
- **Image-Based Verification:** Displays lost and found item photos together for visual comparison.
- **My Matches:** View possible matches, match scores, and item photos.
- **Confirm or Reject Matches:** The lost-item owner can review and decide whether a suggested match is valid.
- **Contact Details:** Found-item contact details are revealed after match confirmation.
- **Claim Tracking:** Tracks item status until the item is returned and marked as claimed.

## Screenshots

### 1. Homepage
![Homepage](screenshots/Homepage.jpeg)

### 2. Login
![Login](screenshots/Login.png)

### 3. Registration
![Registration](screenshots/Register.png)

### 4. Dashboard
![Dashboard](screenshots/Dashboard.jpeg)

### 5. Report Lost Item
![Report Lost Item](screenshots/Reportlost.jpeg)

### 6. Report Found Item
![Report Found Item](screenshots/Reportfound.jpeg)

### 7. My Lost Items
![My Lost Items](screenshots/Mylost.png)

### 8. My Found Items
![My Found Items](screenshots/Myfound.png)

### 9. Possible Matches
![Possible Matches](screenshots/Mypossiblematches.png)

### 10. Match Confirmation
![Match Confirmation](screenshots/MatchConfirmation.png)

## How It Works

1. **Report:** A student logs in and reports a lost item with its details and photo.
2. **Match:** The system automatically compares the lost item with available found-item records.
3. **Verify:** The owner compares the lost and found item photos.
4. **Confirm:** The owner confirms or rejects the suggested match.
5. **Recover:** After confirmation, students connect directly to arrange the item's return.

## System Architecture

CampusFind follows a layered MVC-style architecture.

```text
Presentation Layer
       |
   JSP + HTML
   Bootstrap 5.3.3
       |
Servlet Layer
   (Controller)
       |
    DAO Layer
       |
   Model Layer
       |
 JDBC / DBConnection
       |
 MySQL Database
```

### Main Components

| Layer | Components |
|---|---|
| Presentation | JSP, HTML, Bootstrap |
| Controller | Java Servlets |
| DAO | UserDAO, LostItemDAO, FoundItemDAO, MatchDAO |
| Model | User, LostItem, FoundItem, Match |
| Database Connectivity | JDBC, DBConnection.java |
| Database | MySQL |

## Database Design

The application uses four main database tables.

### 1. Users
- user_id (Primary Key)
- name
- email
- phone
- password (hashed)

### 2. Lost Items
- lost_id (Primary Key)
- user_id (Foreign Key)
- item_name
- category
- brand
- color
- description
- lost_location
- lost_date
- image_path
- status

### 3. Found Items
- found_id (Primary Key)
- user_id (Foreign Key)
- item_name
- category
- brand
- color
- description
- found_location
- found_date
- image_path
- status

### 4. Matches
- match_id (Primary Key)
- lost_id (Foreign Key)
- found_id (Foreign Key)
- match_score
- match_status

A unique constraint on `(lost_id, found_id)` prevents duplicate match records.

## Technology Stack

| Category | Technologies |
|---|---|
| Frontend | HTML5, CSS3, Bootstrap 5.3.3 |
| Backend | Core Java, Servlets, JSP |
| Server | Apache Tomcat 10.1.36 |
| Database | MySQL |
| Database Connectivity | JDBC |
| IDE | Eclipse IDE |
| Architecture | MVC Architecture |
| Authentication | Session Management |

## Key Highlights

- Centralized platform for campus lost and found reporting.
- Automated matching with calculated similarity scores.
- Image-based verification to reduce incorrect matches.
- Direct student-to-student item recovery.
- Contact details revealed only after confirmation.
- Item status tracking from reporting to recovery.
- Duplicate-safe match generation through database constraints.

## Project Outcome

CampusFind provides a centralized and automated approach to recovering lost belongings within a campus environment. By combining automatic matching, image-based verification, and direct student communication, it makes the recovery process more organized and reliable.

---

**Developed by:** Santhosh T

**Project:** CampusFind – Campus Lost & Found Management Platform
