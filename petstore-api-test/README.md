# 🧪 Petstore User API Automation Test

This project contains API automation tests for **User API** from **Swagger Petstore**, created as part of a QA Engineer technical test.

---

## 🛠 Tools & Technology
- Postman
- Postman Environment
- JavaScript (Postman Tests)

---

## 🌐 Base URL
https://petstore.swagger.io/v2


---

## 🔁 Test Scenarios
The following API endpoints are covered:

1. Create User  
   - POST `/user`
2. Get User by Username  
   - GET `/user/{username}`
3. Update User  
   - PUT `/user/{username}`
4. Get User (Post Update Validation)  
   - GET `/user/{username}`

---

## 📂 Project Structure
petstore-api-test/
├── Petstore_User_API.postman_collection.json
├── Petstore_Env.postman_environment.json
└── README.md

---

## ⚙️ Environment Variables
| Variable | Description |
|--------|------------|
| baseUrl | API base URL |
| username | Test username |

---

## ▶️ How to Run
1. Import Postman Collection
2. Import Postman Environment
3. Select environment **Petstore Env**
4. Run the requests in order:
   - Create User
   - Get User
   - Update User
   - Get User (Verify Update)

You can also use **Collection Runner** to execute all requests sequentially.

---

## ✅ Validations
- HTTP status code validation
- Response body validation
- Data consistency after update

---

## 📝 Notes
- Environment variables are used to avoid hardcoded values
- GET User API is reused to validate data before and after update
- Test flow follows end-to-end API testing best practices

---

## 👤 Author
QA Engineer Candidate  
Automation API Test

