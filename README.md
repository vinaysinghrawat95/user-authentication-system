🚀 User Authentication System (Spring Boot)

This project is a Spring Boot–based authentication system that implements a complete user authentication flow including:

User Signup

Email Verification using Token

User Login

Token-based Authentication

It is built without JWT to clearly understand core authentication concepts at a beginner level.

🧩 Features

✅ User Signup with Email Validation
✅ Email Verification using a Unique Token
✅ User Activation after Email Verification
✅ Secure Login using Email & Password
✅ Authentication Token Generation on Login
✅ Token stored in Database
✅ Clean MVC Architecture
✅ Beginner-friendly and easy to extend

⚙️ Tech Stack

Java

Spring Boot

Spring Data JPA

MySQL

Hibernate

Lombok

🗂 Database Design
📌 User Table

id

emailId

password

active

📌 Email_Verify Table

id

emailToken

used

user_id (Foreign Key)

📌 Auth_Token Table

id

authToken

user_id (Foreign Key)

🔁 Application Flow
1️⃣ User Signup

User submits email & password

Email format is validated

Duplicate email check performed

User stored with active = false

Email verification token generated and saved

Token returned in response (for testing)

2️⃣ Email Verification

User calls verification API with token

Token is validated and checked for reuse

User account is activated (active = true)

Token is marked as used = true

3️⃣ User Login

User provides email & password

Email & password validated

Active status checked

Auth token generated and saved

Auth token returned in response

4️⃣ Secure API Access (Concept)

Auth token is sent with each request

Token is validated from database

User access granted if token is valid

🧪 API Endpoints
🔹 Signup
POST /api/signup

🔹 Email Verification
GET /api/email-verify/{emailToken}

🔹 Login
POST /api/login

✅ Sample Responses
Signup Response
{
"emailToken": "a81c1e93-6f42-4f9b-8a5f-bc2d7ac0d134"
}

Login Response
{
"token": "0c2ed5a3-60d3-4ea6-903d-6a6b1a53ce4c",
"message": "Login successful"
}

🔐 Security Notes

Passwords are stored as plain text (for learning purpose only)

Email sending is skipped for simplicity

Tokens are stored in database instead of using JWT

This project focuses on concept clarity, not production security

📌 Future Improvements

Password hashing using BCrypt

Token expiration handling

Logout functionality

JWT-based authentication

Global exception handling

Role-based authorization

🎯 Purpose of Project

This project is designed to:

✅ Help beginners understand authentication flow deeply
✅ Learn token-based authentication without abstraction
✅ Build a strong backend foundation
✅ Serve as a portfolio / learning project

👨‍💻 Author

Developed by Vinay Singh Rawat
Feel free to fork, improve, and experiment 🚀