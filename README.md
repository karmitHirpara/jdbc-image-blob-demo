# 📸 JDBC Image Store & Fetch (MySQL BLOB Demo)

This project demonstrates how to use **JDBC (Java Database Connectivity)** with **MySQL** to store and retrieve images in a database using **BLOB (Binary Large Objects)**.

It provides a simple **menu-driven console application** where users can:
- **Save an image** into the database.
- **Fetch an image** from the database and save it as a file.

---

## 🚀 Features
- Insert images into MySQL using `PreparedStatement` and `setBinaryStream()`.
- Retrieve images from MySQL as BLOB and write them to the file system.
- Interactive console menu with options to add or fetch images.
- Beginner-friendly example of JDBC + MySQL integration.

---

## 🛠️ Tech Stack
- **Java** (JDBC)
- **MySQL Database**
- **BLOB Data Handling**

---


---

## ⚙️ Setup Instructions

### 1️⃣ Create Database & Table
Run the following SQL in MySQL:
```sql
CREATE DATABASE MY_DATABASE;
USE MY_DATABASE;

CREATE TABLE blobdemo (
  id INT PRIMARY KEY,
  image LONGBLOB
);

