##** E-Commerce Shipping Charge Estimator**

A Spring Boot–based backend application that calculates shipping charges for a B2B e-commerce marketplace serving Kirana stores across India.

This system simulates logistics operations including:

- Nearest warehouse discovery
- Distance-based transport mode selection
- Shipping charge calculation
- Express delivery pricing
- Structured REST APIs

## **Tech Stack**

1. Java 17
2. Spring Boot 4
3. Spring Web
4. Spring Data JPA
5. H2 In-Memory Database
6. Maven
7. Lombok
8. RESTful Architecture

## ** Architecture Overview**

The project follows clean layered architecture:

	controller  →  service  →  repository  →  database
					 ↓
				   util
					 ↓
				   dto
					 ↓
				 exception
				 
Layers Explained

- Controller Layer
	- Handles HTTP requests
	- Maps endpoints
	- Returns structured JSON responses
- Service Layer
	- Contains business logic
	- Distance calculation
	- Transport mode decision
	- Pricing computation
- Repository Layer
	- Handles database operations
	- Extends JpaRepository
- DTO Layer
	- Separates internal entities from API responses
	- Improves security and maintainability
- Exception Layer
	- Global exception handling
	- Structured error responses

## **Business Logic**

1. **Distance Calculation**
Distance between warehouse and customer is calculated using the Haversine Formula, which computes great-circle distance between two geographic coordinates.
**Unit: Kilometers (km)**

2. **Transport Mode Selection**

| Distance Range | Transport Mode | Rate (₹ per km per kg) |
| -------------- | -------------- | ---------------------- |
| 0–100 km       | Mini Van       | ₹3                     |
| 100–500 km     | Truck          | ₹2                     |
| 500+ km        | Aeroplane      | ₹1                     |

3 . **Delivery Speed Pricing**

**Standard**
- Base charge: ₹10
- Shipping charge based on distance

**Express**
- Base charge: ₹10
- Shipping charge
- Additional ₹1.2 per kg



##  **REST APIs**
1. **Get Nearest Warehouse**
Endpoint

	GET /api/v1/warehouse/nearest
	
Query Parameter

	sellerId
	
Example Request

	GET http://localhost:8080/api/v1/warehouse/nearest?sellerId=1
	
Sample Response

	{
	  "id": 2,
	  "name": "MUMB_Warehouse",
	  "latitude": 11.99999,
	  "longitude": 27.923273
	}
	
2 . **Get Shipping Charge**

Endpoint

	GET /api/v1/shipping-charge
	
Query Parameters

| Parameter     | Type   | Required |
| ------------- | ------ | -------- |
| warehouseId   | Long   | Yes      |
| customerId    | Long   | Yes      |
| deliverySpeed | String | Yes      |
| weight        | Double | Yes      |

Example Request

	GET http://localhost:8080/api/v1/shipping-charge?warehouseId=2&customerId=1&deliverySpeed=standard&weight=0.5
	
Sample Response

	505.11953061585564
	
3 . **Calculate Shipping (Combined API)**

Endpoint

	POST /api/v1/shipping-charge/calculate
	
Request Body

	{
	  "sellerId": 1,
	  "customerId": 1,
	  "deliverySpeed": "express"
	}
	
Sample Response

	{
	  "shippingCharge": 507.23,
	  "nearestWarehouse": {
		"warehouseId": 2,
		"latitude": 11.99999,
		"longitude": 27.923273
	  }
	}
Error Handling

Global exception handling is implemented using @ControllerAdvice.

Example: Seller Not Found

	{
	  "timestamp": "2026-03-03T10:45:21",
	  "status": 404,
	  "error": "Seller not found"
	}
Example: Internal Error

	{
	  "timestamp": "2026-03-03T10:45:21",
	  "status": 500,
	  "error": "Internal Server Error"
}

## **Health Check**

Basic Health Check

	GET http://localhost:8080/

If application is running:

You should see server response or no mapping found (which confirms server is up).

**Confirm Application Running**

Terminal output should show:

	Tomcat started on port 8080
	Started ShippingApplication

## **Database**

- H2 In-Memory Database
- Automatically initialized on startup
- Sample data inserted using CommandLineRunner

**H2 Console (Optional)**

Add to **application.properties**:

	spring.h2.console.enabled=true
	spring.h2.console.path=/h2-console

**Access:**

	http://localhost:8080/h2-console

**JDBC URL:**

	jdbc:h2:mem:<generated-id>
	
## Edge Cases Handled

- Invalid sellerId
- Invalid warehouseId
- Invalid customerId
- No warehouses available
- Express vs standard pricing
- Distance-based rate switching

## **Design Decisions**

- DTOs used for clean API contracts
- Separation of concerns
- Clean layered architecture
- Haversine formula for realistic geographic computation
- Extensible pricing logic

## **Future Improvements**

- Add caching for nearest warehouse
- Introduce Strategy Pattern for transport modes
- Add unit tests using JUnit + Mockito
- Integrate external maps API
- Add authentication & role-based access

## **How to Run**
1. Clone Project
		git clone <repository-url>
	
2. Navigate to Project
		cd shipping
3. Build Project
		mvn clean install
4. Run Application
		mvn spring-boot:run

Application runs at: http://localhost:8080

## **Submission Checklist**

-  3 APIs implemented
-  Clean architecture
-  Exception handling
-  Distance-based logic
-  Delivery speed logic
-  Sample data initialization
-  Professional documentation

## **Author**

	Manoj P M
	manojpoojari1511@gmail.com
	Java Backend Developer

## **ScreenShots**
![alt text](image.png)
![alt text](<Screenshot 2026-03-03 102151.png>)
![alt text](image-1.png)
![alt text](<Screenshot 2026-03-03 102926.png>)
![alt text](<Screenshot 2026-03-03 103805.png>)
![alt text](image-2.png)

