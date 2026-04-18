# **SmartCampus REST API (JAX-RS)**

---

# **Project Overview**

This project implements a RESTful web service for a Smart Campus management system using JAX-RS (Jakarta EE).
The system is designed to manage Rooms, Sensors, and Sensor Readings through a set of structured REST endpoints.
Data persistence is handled using in-memory data structures (ConcurrentHashMap), as per coursework constraints, without the use of any external database.

---

# **Technology Stack**

* Java
* JAX-RS (Jakarta RESTful Web Services)
* GlassFish Server
* ConcurrentHashMap (in memory data storage)

---

# **Base URL**

[http://localhost:8080/SmartCampusAPI/api/v1](http://localhost:8080/SmartCampusAPI/api/v1)

---

# **How to Run the Project**

1. Open the SmartCampusAPI project in NetBeans.
2. Make sure GlassFish Server is configured in NetBeans.
3. Right click the project and select Clean and Build.
4. Right click the project and select Run.
5. Start the GlassFish server if it is not already running.
6. Open Postman or browser and access the API using:
   [http://localhost:8080/SmartCampusAPI/api/v1/](http://localhost:8080/SmartCampusAPI/api/v1/)

---

# **API Endpoints**

## **Discovery Endpoint**

GET [http://localhost:8080/SmartCampusAPI/api/v1/](http://localhost:8080/SmartCampusAPI/api/v1/)

Provides API metadata including version information and available resource links.

---

## **Room Management**

GET [http://localhost:8080/SmartCampusAPI/api/v1/rooms](http://localhost:8080/SmartCampusAPI/api/v1/rooms)

POST [http://localhost:8080/SmartCampusAPI/api/v1/rooms](http://localhost:8080/SmartCampusAPI/api/v1/rooms)

GET [http://localhost:8080/SmartCampusAPI/api/v1/rooms/LIB-301](http://localhost:8080/SmartCampusAPI/api/v1/rooms/LIB-301)

DELETE [http://localhost:8080/SmartCampusAPI/api/v1/rooms/LIB-301](http://localhost:8080/SmartCampusAPI/api/v1/rooms/LIB-301)

### **Example Room Representation**

{
"id": "LIB-301",
"name": "Library Room",
"capacity": 50
}

---

## **Sensor Management**

GET [http://localhost:8080/SmartCampusAPI/api/v1/sensors](http://localhost:8080/SmartCampusAPI/api/v1/sensors)

GET [http://localhost:8080/SmartCampusAPI/api/v1/sensors?type=CO2](http://localhost:8080/SmartCampusAPI/api/v1/sensors?type=CO2)

POST [http://localhost:8080/SmartCampusAPI/api/v1/sensors](http://localhost:8080/SmartCampusAPI/api/v1/sensors)

GET [http://localhost:8080/SmartCampusAPI/api/v1/sensors/TEMP-001](http://localhost:8080/SmartCampusAPI/api/v1/sensors/TEMP-001)

DELETE [http://localhost:8080/SmartCampusAPI/api/v1/sensors/TEMP-001](http://localhost:8080/SmartCampusAPI/api/v1/sensors/TEMP-001)

### **Example Sensor Representation**

{
"id": "TEMP-001",
"type": "Temperature",
"status": "ACTIVE",
"roomId": "LIB-301",
"currentValue": 25.5
}

---

## **Sensor Readings (Nested Resource Design)**

GET [http://localhost:8080/SmartCampusAPI/api/v1/sensors/TEMP-001/readings](http://localhost:8080/SmartCampusAPI/api/v1/sensors/TEMP-001/readings)

POST [http://localhost:8080/SmartCampusAPI/api/v1/sensors/TEMP-001/readings](http://localhost:8080/SmartCampusAPI/api/v1/sensors/TEMP-001/readings)

### **Example Sensor Reading Representation**

{
"id": "R-001",
"value": 27.3
}

---

# **Sample CURL Commands**

## 1. Create Room

curl -X POST [http://localhost:8080/SmartCampusAPI/api/v1/rooms](http://localhost:8080/SmartCampusAPI/api/v1/rooms) -H "Content-Type: application/json" -d '{"id":"LIB-301","name":"Library Room","capacity":100}'


## 2. Retrieve All Rooms

curl [http://localhost:8080/SmartCampusAPI/api/v1/rooms](http://localhost:8080/SmartCampusAPI/api/v1/rooms)

## 3. Create Sensor

curl -X POST [http://localhost:8080/SmartCampusAPI/api/v1/sensors](http://localhost:8080/SmartCampusAPI/api/v1/sensors) -H "Content-Type: application/json" -d '{"id":"TEMP-001","type":"Temperature","status":"ACTIVE","roomId":"LIB-301","currentValue":25.5}'

## 4. Retrieve Sensors with Filtering

curl "[http://localhost:8080/SmartCampusAPI/api/v1/sensors?type=Temperature](http://localhost:8080/SmartCampusAPI/api/v1/sensors?type=Temperature)"

## 5. Add Sensor Reading (Nested Resource Interaction)

curl -X POST [http://localhost:8080/SmartCampusAPI/api/v1/sensors/TEMP-001/readings](http://localhost:8080/SmartCampusAPI/api/v1/sensors/TEMP-001/readings) -H "Content-Type: application/json" -d '{"id":"R1","value":30.2}'

---

# **Exception Handling Strategy**

The API implements a structured exception handling mechanism to ensure consistent and meaningful error responses:

RoomNotEmptyException → HTTP 409 Conflict (resource constraint violation)

LinkedResourceNotFoundException → HTTP 422 Unprocessable Entity (invalid logical reference)

SensorUnavailableException → HTTP 403 Forbidden (operation not permitted due to sensor state)

GlobalExceptionMapper → HTTP 500 Internal Server Error (unexpected runtime failures)

---

# **Logging and Observability**

Logging is implemented using a JAX-RS LoggingFilter that records all incoming requests and outgoing responses.

The ContainerRequestFilter logs the HTTP method and request URI, while the ContainerResponseFilter logs the response status code.

This approach centralizes logging, reduces code duplication, and ensures consistent tracking of all API activity, improving debugging and system monitoring.

---

# **Project Structure**

```

SmartCampusAPI/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── smartcampus/
│
│                   ├── config/
│                   │   └── ApplicationConfig.java
│                   │
│                   ├── exception/
│                   │   ├── GlobalExceptionMapper.java
│                   │   ├── LinkedResourceMapper.java
│                   │   ├── LinkedResourceNotFoundException.java
│                   │   ├── RoomNotEmptyException.java
│                   │   ├── RoomNotEmptyMapper.java
│                   │   ├── SensorUnavailableException.java
│                   │   └── SensorUnavailableMapper.java
│                   │
│                   ├── filter/
│                   │   └── LoggingFilter.java
│                   │
│                   ├── model/
│                   │   ├── Room.java
│                   │   ├── Sensor.java
│                   │   ├── SensorReading.java
│                   │   └── ErrorResponse.java
│                   │
│                   ├── resource/
│                   │   ├── RoomResource.java
│                   │   ├── SensorResource.java
│                   │   ├── SensorReadingResource.java
│                   │   └── DiscoveryResource.java
│                   │
│                   └── store/
│                       └── DataStore.java
│
├── pom.xml
│
└── README.md

```

# **Answers to Coursework Questions**

---

## Question 1

In your report, explain the default lifecycle of a JAX-RS Resource class. Is a new instance instantiated for every incoming request, or does the runtime treat it as a singleton? Elaborate on how this architectural decision impacts the way you manage and synchronize your in-memory data structures(maps/lists) to prevent data loss or race conditions.

### Answer

In this project, JAX-RS resource classes such as RoomResource and SensorResource are request-scoped by default. This means a new instance is created for each incoming HTTP request rather than being treated as a singleton. Because of this, instance variables inside resource classes are not shared between requests.

To maintain shared application state, the project uses a centralized DataStore class with static ConcurrentHashMap structures for rooms, sensors, and readings. This ensures that all requests access the same data.

Since multiple requests may access or modify these maps at the same time, ConcurrentHashMap is used to provide thread safety and prevent race conditions or data inconsistency. This design ensures safe concurrent access in a multi-request environment.

---

## Question 2

Why is the provision of “Hypermedia” (links and navigation within responses) considered a hallmark of advanced RESTful design (HATEOAS)? How does this approach benefit client developers compared to static documentation?

### Answer

In the DiscoveryResource class, the API returns links to available resources such as /rooms and /sensors. This follows the HATEOAS principle, where responses include navigational information.

This approach allows clients to discover available endpoints dynamically without needing external documentation. It improves flexibility because if endpoint paths change, clients can still rely on the provided links. This reduces coupling between client and server and makes the API easier to evolve.

---

## Question 3

When returning a list of rooms, what are the implications of returning only IDs versus returning the full room objects? Consider network bandwidth and client side processing.

### Answer

In RoomResource, the GET /rooms endpoint returns full Room objects from DataStore.rooms.values().

Returning full objects provides complete information in a single request, reducing the number of API calls required. However, it increases response size.

If only IDs were returned, it would reduce network bandwidth usage, but the client would need additional requests to fetch full room details. Therefore, returning full objects improves usability, while returning IDs improves performance in large-scale systems.

---

## Question 4

Is the DELETE operation idempotent in your implementation? Provide a detailed justification by describing what happens if a client mistakenly sends the exact same DELETE request for a room multiple times.

### Answer

Yes, the DELETE operation in RoomResource is idempotent.

When DELETE /rooms/{id} is called, the room is removed from DataStore.rooms. If the same request is sent again, the room no longer exists, and the system responds with a not found exception (LinkedResourceNotFoundException).

Even though the second request may return an error, the final system state remains unchanged. This confirms that repeated DELETE operations do not produce different outcomes, making it idempotent.

---

## Question 5

We explicitly use the @Consumes(MediaType.APPLICATION_JSON) annotation on the POST method. Explain the technical consequences if a client attempts to send data in a different format, such as text/plain or application/xml. How does JAX-RS handle this mismatch?

### Answer

In SensorResource and RoomResource, POST methods are annotated with @Consumes(MediaType.APPLICATION_JSON). This means the API only accepts JSON input.

If a client sends data in text/plain or application/xml format, JAX-RS will not match the request to the method. As a result, the framework returns HTTP 415 Unsupported Media Type before the request reaches application logic.

This ensures that only correctly formatted JSON requests are processed.

---

## Question 6

You implemented this filtering using @QueryParam. Contrast this with an alternative design where the type is part of the URL path (e.g., /sensors/type/CO2). Why is the query parameter approach generally considered superior for filtering and searching collections?

### Answer

In SensorResource, filtering is implemented using @QueryParam("type") in GET /sensors.

This approach is more flexible because it allows optional filtering without changing the endpoint structure. Multiple filters can also be added in the future without modifying the URL design.

Using path variables like /sensors/type/CO2 is less flexible and is better suited for fixed resource identification rather than dynamic filtering. Therefore, query parameters are more suitable for search-based operations.

---

## Question 7

Discuss the architectural benefits of the Sub-Resource Locator pattern. How does delegating logic to separate classes help manage complexity in large APIs compared to defining every nested path in one massive controller class?

### Answer

In this project, SensorResource uses a sub-resource locator method: /sensors/{sensorId}/readings → SensorReadingResource

This design improves separation of concerns by delegating reading-related logic to SensorReadingResource instead of handling everything inside SensorResource.

This reduces complexity, improves code readability, and makes the system easier to maintain. It also allows each resource to focus on a single responsibility, which is essential in large-scale REST APIs.

---

## Question 8

Why is HTTP 422 often considered more semantically accurate than a standard 404 when the issue is a missing reference inside a valid JSON payload?

### Answer

In SensorResource, when a sensor references a non-existent roomId, a LinkedResourceNotFoundException is thrown and mapped to HTTP 422.

HTTP 404 means the resource itself is not found. However, in this case, the endpoint is valid, but the data inside the request is logically incorrect.

Therefore, HTTP 422 is more appropriate because it indicates a semantic error in the request body rather than a missing endpoint.

---

## Question 9

From a cybersecurity standpoint, explain the risks associated with exposing internal Java stack traces to external API consumers. What specific information could an attacker gather from such a trace?

### Answer

The project avoids exposing raw stack traces using GlobalExceptionMapper, which returns a controlled 500 response.

Exposing stack traces can reveal internal class names, file paths, framework details, and server structure. Attackers can use this information to identify vulnerabilities or understand system architecture.

This increases the risk of targeted attacks, so hiding internal errors is a good security practice.

---

## Question 10

Why is it advantageous to use JAX-RS filters for cross-cutting concerns like logging, rather than manually inserting Logger.info() statements inside every single resource method?

### Answer

The project uses LoggingFilter implementing ContainerRequestFilter and ContainerResponseFilter.

This centralizes logging for all requests and responses, capturing HTTP method, URI, and response status in one place.

This avoids repeating logging code in every resource class, improves maintainability, ensures consistency, and makes it easier to extend logging functionality in the future.
