# Point of Sale System

A Java-based Point of Sale (POS) application built with NetBeans, featuring supplier, product, customer, and billing management.

## Prerequisites

Before setting up this project, ensure you have the following installed:

### 1. Java Development Kit (JDK)
- Download JDK 8 or higher from [Oracle](https://www.oracle.com/java/technologies/downloads/)
- Set up JAVA_HOME environment variable

### 2. NetBeans IDE
- Download from [Apache NetBeans](https://netbeans.apache.org/download/)
- Version 8.2 or higher recommended

### 3. XAMPP (for MySQL Database)
- Download from [XAMPP](https://www.apachefriends.org/download.html)
- Choose the version for your operating system (Windows, macOS, or Linux)

## Installation Steps

### Step 1: Install XAMPP

1. Download XAMPP from the link above
2. Run the installer and follow the installation wizard
3. Choose installation directory (default is usually fine)
4. During installation, ensure **MySQL** is selected
5. Complete the installation

### Step 2: Start XAMPP and MySQL

1. Open XAMPP Control Panel
2. Click the **Start** button next to **Apache** (optional, only needed if using web interface)
3. Click the **Start** button next to **MySQL**
   - Status should change to green showing "Running"
4. MySQL is now running on `localhost:3306`

### Step 3: Create the Database

1. Open your browser and go to `http://localhost/phpmyadmin`
2. Log in (default username: `root`, password is empty)
3. Click on the **SQL** tab at the top
4. Copy and paste the contents of [`pos_db.sql`](pos_db.sql) file
5. Click **Go** to execute and create the database
   - Database `pos_db` should now be created with all tables

### Step 4: Download and Open Project in NetBeans

1. Download this project (clone or download as ZIP)
2. Extract the ZIP file to your desired location
3. Open **NetBeans IDE**
4. Go to **File** → **Open Project**
5. Browse to the extracted project folder
6. Click **Open Project**
7. NetBeans will recognize it as a Ant-based Java project

### Step 5: Configure Required Libraries

1. Right-click the project in NetBeans → **Properties**
2. Go to **Libraries** section
3. Ensure the following JARs are added:
   - **MySQL Connector/J** (for database connection)
   - **rs2xml.jar** (for DbUtils - converts ResultSet to TableModel)
4. To add libraries:
   - Right-click project → **Properties**
   - Go to **Libraries** → **Add JAR/Folder**
   - Browse to your JAR files and add them

> **Note:** Download MySQL Connector/J from [MySQL official site](https://dev.mysql.com/downloads/connector/j/) and rs2xml.jar from [Google Code Archive](https://code.google.com/archive/p/rs2xml/)

### Step 6: Verify Database Connection

In [src/Supplier.java](src/Supplier.java), verify the connection string:

```java
Con = DriverManager.getConnection("jdbc:mysql://localhost:3306/pos_db", "root", "");
```

- Host: `localhost`
- Port: `3306`
- Database: `pos_db`
- Username: `root`
- Password: `` (empty)

> If you set a MySQL password during XAMPP installation, update the last parameter accordingly.

### Step 7: Build and Run

1. Right-click the project → **Clean and Build**
2. Right-click the project → **Run**
3. The Login window should appear
4. Application will connect to the database and display the supplier management interface

## Project Structure

```
PointofSale/
├── src/
│   ├── Billings.java
│   ├── Customers.java
│   ├── DB_Connection.java
│   ├── Login.java
│   ├── Product.java
│   ├── Supplier.java
│   └── (corresponding .form files)
├── build.xml
├── manifest.mf
└── pos_db.sql
```

## Features

- **Supplier Management** - Add, edit, delete suppliers
- **Product Management** - Manage product inventory
- **Customer Management** - Handle customer information
- **Billing** - Generate and manage bills
- **Login System** - Secure user authentication

## Troubleshooting

### Database Connection Error
- Ensure XAMPP MySQL is running (green status in Control Panel)
- Check that `pos_db` database exists in phpMyAdmin
- Verify database credentials in the Java code

### Missing JAR Files
- Add MySQL Connector/J and rs2xml.jar to the project libraries
- Build the project again

### Port Already in Use
- If port 3306 is already in use, stop other MySQL services
- Check XAMPP Control Panel for conflicts

## Default Login Credentials

Check your database for the created login credentials in the `users` table (if created via `pos_db.sql`).

---


**Java Version:** 8+
**Database:** MySQL