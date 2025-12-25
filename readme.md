Order Service – Spring Boot, Apache Camel & ActiveMQ This project is a Spring Boot–based Order Processing System developed as part of a Java Backend coding assignment. It demonstrates RESTful API design, validation, file-based integration, Apache Camel routing, ActiveMQ messaging, and JWT-based authentication with roles.

-------------------------------------------------- TECH STACK -------------------------------------------------- 
 - Java 17 - Spring Boot 3.2.x 
 - Spring Security (JWT Authentication) 
 - Apache Camel 4.4 
 - ActiveMQ (Embedded) 
 - Jackson - Lombok 
 - Swagger / OpenAPI 
 - Maven 
 
-------------------------------------------------- SETUP & RUN INSTRUCTIONS -------------------------------------------------- 
Prerequisites: - Java 17 - Maven 3.8+ 

- Git (optional) Steps to Run: 
1. Clone the repository: git clone <your-repo-url> 
2. Navigate to project directory: cd order-service 
3. Build the project: mvn clean install 
4. Run the application: mvn spring-boot:run 
5. Open Swagger UI: http://localhost:8080/swagger-ui.html 

-------------------------------------------------- JWT AUTHENTICATION -----------------------------------------------------------

The application uses JWT-based authentication. Default In-Memory Users: Username: user Password: password Role: ROLE_USER Username: admin Password: password Role: ROLE_ADMIN 

-------------------------------------------------- LOGIN API ---------------------------------------------------------------------

POST /auth/login 
Request: { "username": "user", "password": "password" } 
Response: { "token": "<JWT_TOKEN>" } 

Use this token in all secured APIs: Header: Authorization: Bearer <JWT_TOKEN> 

-------------------------------------------------- API USAGE EXAMPLES -------------------------------------------------------------

-------------------------------------------------- CREATE ORDER  ------------------------------------------------------------------
POST /api/orders
Headers: Authorization: Bearer <JWT_TOKEN> 
Content-Type: application/json 
Request: { "customerId": "CUST1001", "product": "Mobile", "amount": 25000 } 
Response: { "orderId": "UUID", "status": "CREATED" } 

-------------------------------------------------- GET ALL ORDERS -----------------------------------------------------------------
GET /api/orders
Headers: Authorization: Bearer <JWT_TOKEN> 

-------------------------------------------------- GET ORDER BY ID ----------------------------------------------------------------

GET /api/orders/{orderId} 
Headers: Authorization: Bearer <JWT_TOKEN>

-------------------------------------------------- VALIDATION RULES -----------------------------------------------------------------

- customerId must not be null or empty 
- product must not be null or empty 
- amount must be greater than 0 Validation is implemented using Bean Validation annotations. 

-------------------------------------------------- FILE OUTPUT (AFTER ORDER CREATION) ----------------------------------------------- 

After successful order creation: 

- Order is converted to JSON 
- File is written to: /input/orders/ 
- File naming format: order-<orderId>.json 
-------------------------------------------------- APACHE CAMEL INTEGRATION (BONUS) -------------------------------------------------- 
CAMEL ROUTE 1 
– FILE TO ACTIVEMQ Responsibilities: 
- Poll files from /input/orders 
- Read JSON payload - Convert JSON to Order object 
- Validate: - orderId not null 
- customerId not null 
- amount > 0 Success Flow: 
- Message is sent to ActiveMQ queue: ORDER.CREATED.QUEUE Failure Flow: 
- File is moved to: /error/orders/ - Error details are logged Logging: 
- File name - Order ID 

CAMEL ROUTE 2 – ACTIVEMQ CONSUMER Responsibilities: 

- Consume messages from ORDER.CREATED.QUEUE 
- Deserialize message into Order object - Log: 
- Order ID 
- Customer ID 
- Amount 
- Acknowledge message after successful processing Sample Log: Order processed 

| OrderId=xxx | CustomerId=CUST1001 | Amount=75000 

-------------------------------------------------- DIRECTORY STRUCTURE ------------------------------------------------------------

input/orders/ 
error/orders/ 

-------------------------------------------------- SUMMARY ------------------------------------------------------------------------

This project demonstrates: - REST API design with validation - JWT authentication and role-based authorization 
- File-based integration 
- Apache Camel routing 
- ActiveMQ messaging 
- Structured logging and error handling 
