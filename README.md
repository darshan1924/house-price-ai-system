# AI-Powered House Price Prediction System

## 📌 Project Overview

This project is a microservice-based system that predicts house prices using a Machine Learning model.
A Java backend communicates with a Python ML service to generate predictions and store them in a database.

The system predicts house prices based on parameters like:

* Location
* Total Square Feet
* Number of Bathrooms
* Number of Balconies
* Number of Bedrooms

The prediction history is stored in a database and can be accessed using REST APIs.

---

## 🏗 System Architecture

User
↓
Spring Boot Backend
↓
Python FastAPI ML Service
↓
Machine Learning Model
↓
PostgreSQL Database

---

## ⚙️ Technologies Used

Backend:

* Java
* Spring Boot
* Spring Data JPA

Machine Learning Service:

* Python
* FastAPI
* Scikit-Learn
* Pandas
* NumPy

Database:

* PostgreSQL

API Documentation:

* Swagger UI

---

## 🚀 Features

* House price prediction using Machine Learning
* Java backend communicating with Python ML API
* Prediction history stored in PostgreSQL
* RESTful API design
* Swagger API documentation
* Global exception handling

---

## 📡 API Endpoints

POST /api/predict
Predict house price

GET /api/history
Retrieve prediction history

---

## ▶️ How to Run the Project

### 1️⃣ Run the ML Service

Navigate to:

ml-service

Install dependencies:

pip install -r requirements.txt

Start FastAPI server:

python app.py

---

### 2️⃣ Run the Spring Boot Backend

Navigate to:

springboot-backend/house-price-backend

Run:

mvn spring-boot:run

---

### 3️⃣ Open API Documentation

Open in browser:

http://localhost:8080/swagger-ui/index.html

---

## 📊 Dataset

The dataset used in this project is the **Bengaluru House Price dataset**.

It contains information about:

* Location
* Area
* Bedrooms
* Bathrooms
* Price

---

## 📈 Future Improvements

* Add Docker containerization
* Deploy system on cloud
* Add frontend interface

---

## 👨‍💻 Author

Darshan Chavda
