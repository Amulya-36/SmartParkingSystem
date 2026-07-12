# SmartParkingSystem

A web-based Smart Parking Management System built using pure Java Servlets, JSP, JDBC, and MySQL following MVC architecture.

## Features
- Session-based user authentication (Login/Logout)
- Live color-coded parking grid (Green = Available, Red = Occupied)
- Smart pricing engine (50% discount for Electric, 25% premium for Diesel)
- Unique 6-digit booking code generation using java.util.Random
- Automatic overtime fee calculation using java.time.Duration
- Active booking restriction (one booking per user at a time)
- JDBC transactions for data consistency

## Tech Stack
- **Backend:** Java Servlets (Jakarta EE 10)
- **Frontend:** JSP + JSTL + HTML/CSS
- **Database:** MySQL 8
- **Build Tool:** Maven
- **Server:** Apache Tomcat 11
- **JDK:** Java 17

## Architecture
MVC Pattern:
- **Model** → User.java, ParkingSlot.java, Booking.java
- **View** → index.jsp, dashboard.jsp, ticket.jsp
- **Controller** → LoginServlet, BookingServlet, CheckoutServlet, DashboardServlet

## Database
3 tables: `users`, `parking_slots`, `bookings`

## Setup Instructions
1. Clone the repo
2. Create MySQL database: `CREATE DATABASE smart_parking;`
3. Run the SQL script from `db/schema.sql`
4. Update DB credentials in `DBConnection.java`
5. Build with Maven: `mvn clean compile`
6. Deploy to Apache Tomcat 11
7. Access at `http://localhost:8080/SmartParkingSystem/`

## Test Credentials
| Email | Password | Vehicle Type |
|-------|----------|--------------|
| ravi@gmail.com | ravi123 | Electric |
| sneha@gmail.com | sneha123 | Petrol |
| arjun@gmail.com | arjun123 | Diesel |