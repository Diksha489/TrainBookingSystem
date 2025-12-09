# Train Ticket Reservation System 

### About:
This project is a Train-Ticket-Reservation-System that allows users to view train schedules, search trains, check seat availability, enquire fares, view trains between stations, book tickets online, and securely manage their profile and booking history.

### Online Train Information and Reservation
<span style="color:blue">**This Website is built for following purposes:-**</span>

- View Trains Schedule  
- Search Trains  
- Seat Availability  
- Train Timings  
- Fare Enquiry  
- Trains Between Stations  
- Online Ticket Booking  
- Login & Logout Security  
- Password Change  
- Payment Gateway  
- Ticket Booking History  

<span style="color:blue">**Admin Features**</span>

- Login  
- Add Trains  
- Update Trains  
- Remove or Cancel Trains  
- View Train List  
- Edit Profile  
- Logout  

<span style="color:blue">**User Features**</span>

- Register  
- Login  
- View Trains  
- Check Seat Availability  
- Search Trains  
- Fare & Train Enquiry Between Stations  
- Book Train Tickets  
- View Booking History  
- View Profile  
- Update Profile  
- Change Password  
- Logout  

---

### Technologies Used:
#### 1. Front-End
- HTML  
- CSS  
- Bootstrap  

#### 2. Back-End
- Java (J2EE)  
- JDBC  
- Servlet  
- MySQL (or Oracle SQL if preferred)

---

### ==== Software And Tools Required ======
- Git  
- Java JDK 8+  
- VS Code / Eclipse EE  
- Apache Maven  
- Apache Tomcat 8.0+  
- MySQL or Oracle SQL  
- SQL Developer / MySQL Workbench  

---

# ========== Dummy Database Initialization (MySQL Version) ==========

### STEP 1: Create Database
```sql
CREATE DATABASE train_db;
USE train_db;
STEP 2: Create Tables
sql
Copy code
CREATE TABLE CUSTOMER (
  MAILID VARCHAR(40) PRIMARY KEY,
  PWORD VARCHAR(20) NOT NULL,
  FNAME VARCHAR(20) NOT NULL,
  LNAME VARCHAR(20),
  ADDR VARCHAR(100),
  PHNO BIGINT NOT NULL
);

CREATE TABLE ADMIN (
  MAILID VARCHAR(40) PRIMARY KEY,
  PWORD VARCHAR(20) NOT NULL,
  FNAME VARCHAR(20) NOT NULL,
  LNAME VARCHAR(20),
  ADDR VARCHAR(100),
  PHNO BIGINT NOT NULL
);

CREATE TABLE TRAIN (
  TR_NO BIGINT PRIMARY KEY,
  TR_NAME VARCHAR(70) NOT NULL,
  FROM_STN VARCHAR(20) NOT NULL,
  TO_STN VARCHAR(20) NOT NULL,
  SEATS INT NOT NULL,
  FARE DOUBLE NOT NULL
);

CREATE TABLE HISTORY (
  TRANSID VARCHAR(36) PRIMARY KEY,
  MAILID VARCHAR(40),
  TR_NO BIGINT,
  DATE DATE,
  FROM_STN VARCHAR(20),
  TO_STN VARCHAR(20),
  SEATS INT,
  AMOUNT DOUBLE,
  FOREIGN KEY (MAILID) REFERENCES CUSTOMER(MAILID)
);
STEP 3: Insert Default Admin + User (Your Updated Values)
sql
Copy code
INSERT INTO ADMIN VALUES
('admin@demo.com','admin','System','Admin','Demo Address 123 colony','9874561230');

INSERT INTO CUSTOMER VALUES
('diksha@gmail.com','diksha','Diksha','Pal','Sawarda (Ramvsahat)',9364912806);
STEP 4: Insert Train Data
sql
Copy code
INSERT INTO TRAIN VALUES (10001,'JODHPUR EXP','HOWRAH','JODHPUR',152,490.50);
INSERT INTO TRAIN VALUES (10002,'YAMUNA EXP','GAYA','DELHI',52,550.50);
INSERT INTO TRAIN VALUES (10003,'NILANCHAL EXP','GAYA','HOWRAH',92,451);
INSERT INTO TRAIN VALUES (10004,'JAN SATABDI EXP','RANCHI','PATNA',182,550);
INSERT INTO TRAIN VALUES (10005,'GANGE EXP','MUMBAI','KERALA',12,945);
INSERT INTO TRAIN VALUES (10006,'GARIB RATH EXP','PATNA','DELHI',1,1450.75);
STEP 5: Sample History (Optional)
sql
Copy code
INSERT INTO HISTORY VALUES
('HTX-001','diksha@gmail.com',10001,'2024-02-02','HOWRAH','JODHPUR',2,981);
Check Tables
sql
Copy code
SELECT * FROM ADMIN;
SELECT * FROM CUSTOMER;
SELECT * FROM TRAIN;
SELECT * FROM HISTORY;

Step 6: Default Username And Password For Admin Is "admin@demo.com" And "admin"

Step 7: Default Username And Password For User Is "diksha@gmail.com" And "diksha"


#### "Suggestions and project Improvement are Invited"
#### Diksha Pal
##### Project Developer
