# 📒 Address Book App

A RESTful **Address Book Management System** built using **Spring MVC, JdbcTemplate, PostgreSQL, and XML-based Spring configuration**.

The application allows users to manage contacts and their associated addresses through REST APIs. The project follows a layered architecture with clear separation between controllers, services, DAOs, repositories, models, and database configuration.

---

## 📌 Project Overview

The **Address Book App** provides a centralized system for maintaining contact information and associated addresses.

### Core Features

* Create contacts
* Retrieve a contact by ID
* Retrieve all contacts
* Update contacts
* Delete contacts
* Search contacts by name
* Add addresses to contacts
* Retrieve addresses belonging to a contact
* Update addresses
* Delete addresses
* View complete contact details including addresses
* PostgreSQL database integration
* RESTful API architecture
* Global Spring MVC configuration using XML
* JDBC database operations using `JdbcTemplate`

---

# 🛠️ Technologies Used

| Technology         | Purpose                            |
| ------------------ | ---------------------------------- |
| Java               | Application development            |
| Spring MVC         | Web MVC and REST API               |
| Spring JDBC        | Database interaction               |
| JdbcTemplate       | JDBC abstraction                   |
| PostgreSQL         | Relational database                |
| Jackson            | JSON serialization/deserialization |
| Apache Tomcat 10.1 | Application server                 |
| Maven              | Dependency management and build    |
| XML                | Spring configuration               |
| Postman            | API testing                        |

---

# 🏗️ Architecture

The project follows a layered architecture:

```text
                    ┌─────────────────┐
                    │     Client      │
                    │    Postman      │
                    └────────┬────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │     Controller      │
                  │   @RestController   │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │       Service       │
                  │      @Service       │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │        DAO          │
                  │      Interface      │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │     Repository      │
                  │      @Repository    │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │    JdbcTemplate     │
                  └──────────┬──────────┘
                             │
                             ▼
                  ┌─────────────────────┐
                  │     PostgreSQL      │
                  └─────────────────────┘
```

---

# 📂 Project Structure

```text
AddressBookApp
│
├── pom.xml
│
└── src
    └── main
        ├── java
        │   └── com.bridgelabz
        │       │
        │       ├── controller
        │       │   ├── ContactController.java
        │       │   └── AddressController.java
        │       │
        │       ├── service
        │       │   ├── ContactService.java
        │       │   └── AddressService.java
        │       │
        │       ├── dao
        │       │   ├── ContactDAO.java
        │       │   └── AddressDAO.java
        │       │
        │       ├── repository
        │       │   ├── ContactRepository.java
        │       │   └── AddressRepository.java
        │       │
        │       ├── mapper
        │       │   ├── ContactRowMapper.java
        │       │   └── AddressRowMapper.java
        │       │
        │       └── model
        │           ├── Contact.java
        │           ├── Address.java
        │           └── ContactDetails.java
        │
        └── webapp
            └── WEB-INF
                ├── web.xml
                ├── dispatcher-servlet.xml
                └── applicationContext.xml
```

---

# 🗄️ Database Design

The application uses two tables:

```text
contacts
   │
   │ 1
   │
   │ N
   ▼
addresses
```

This represents a **one-to-many relationship**.

One contact can have multiple addresses.

---

## Contacts Table

```sql
CREATE TABLE contacts (
    contact_id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(150)
);
```

### Columns

| Column       | Description               |
| ------------ | ------------------------- |
| `contact_id` | Unique contact identifier |
| `name`       | Contact name              |
| `phone`      | Contact phone number      |
| `email`      | Contact email             |

---

## Addresses Table

```sql
CREATE TABLE addresses (
    address_id SERIAL PRIMARY KEY,
    contact_id INT NOT NULL,
    street VARCHAR(200),
    city VARCHAR(100),
    state VARCHAR(100),
    pincode VARCHAR(10),

    CONSTRAINT fk_contact
        FOREIGN KEY (contact_id)
        REFERENCES contacts(contact_id)
        ON DELETE CASCADE
);
```

### Columns

| Column       | Description               |
| ------------ | ------------------------- |
| `address_id` | Unique address identifier |
| `contact_id` | Associated contact        |
| `street`     | Street information        |
| `city`       | City                      |
| `state`      | State                     |
| `pincode`    | Postal code               |

### Cascade Delete

The relationship uses:

```sql
ON DELETE CASCADE
```

Therefore, when a contact is deleted, its associated addresses are automatically deleted by PostgreSQL.

---

# ⚙️ Configuration

This project intentionally uses **XML-based Spring configuration** instead of Spring Boot auto-configuration.

The application contains three important configuration files.

---

## `web.xml`

Responsible for registering the Spring `DispatcherServlet` and loading the application context.

```text
Client
  ↓
Tomcat
  ↓
DispatcherServlet
```

---

## `dispatcher-servlet.xml`

Responsible for Spring MVC configuration.

Important configuration:

```xml
<mvc:annotation-driven/>
```

This enables annotation-based request mapping such as:

```java
@RestController
@GetMapping
@PostMapping
@PutMapping
@DeleteMapping
@RequestBody
@PathVariable
@RequestParam
```

It also enables JSON request/response processing through Spring's HTTP message converters.

---

## `applicationContext.xml`

Responsible for application-level beans and database configuration.

The main components are:

```text
DataSource
    ↓
JdbcTemplate
    ↓
Repository
```

Example configuration:

```xml
<bean id="dataSource"
      class="org.springframework.jdbc.datasource.DriverManagerDataSource">

    <property name="driverClassName"
              value="org.postgresql.Driver"/>

    <property name="url"
              value="jdbc:postgresql://localhost:5432/addressbook"/>

    <property name="username"
              value="postgres"/>

    <property name="password"
              value="your_password"/>

</bean>

<bean id="jdbcTemplate"
      class="org.springframework.jdbc.core.JdbcTemplate">

    <property name="dataSource"
              ref="dataSource"/>

</bean>
```

---

# 📦 Maven Dependencies

The project requires dependencies for:

* Spring MVC
* Spring JDBC
* PostgreSQL
* Jackson
* Jakarta Servlet API

Example:

```xml
<dependencies>

    <!-- Spring MVC -->
    <dependency>
        <groupId>org.springframework</groupId>
        <artifactId>spring-webmvc</artifactId>
        <version>6.2.9</version>
    </dependency>

    <!-- Spring JDBC -->
    <dependency>
        <groupId>org.springframework</groupId>
        <artifactId>spring-jdbc</artifactId>
        <version>6.2.9</version>
    </dependency>

    <!-- PostgreSQL -->
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
        <version>42.7.7</version>
    </dependency>

    <!-- Jackson -->
    <dependency>
        <groupId>com.fasterxml.jackson.core</groupId>
        <artifactId>jackson-databind</artifactId>
        <version>2.19.2</version>
    </dependency>

    <!-- Servlet API -->
    <dependency>
        <groupId>jakarta.servlet</groupId>
        <artifactId>jakarta.servlet-api</artifactId>
        <version>6.1.0</version>
        <scope>provided</scope>
    </dependency>

</dependencies>
```

> Keep Spring dependencies on the same compatible version and ensure the versions match your Tomcat/Jakarta environment.

---

# 🔌 REST API Endpoints

## Contact APIs

| Use Case | Method   | Endpoint                       | Description      |
| -------- | -------- | ------------------------------ | ---------------- |
| UC-01    | `POST`   | `/contacts`                    | Add contact      |
| UC-02    | `GET`    | `/contacts/{id}`               | Get contact      |
| UC-03    | `GET`    | `/contacts`                    | Get all contacts |
| UC-04    | `PUT`    | `/contacts/{id}`               | Update contact   |
| UC-05    | `DELETE` | `/contacts/{id}`               | Delete contact   |
| UC-06    | `GET`    | `/contacts/search?name={name}` | Search contacts  |

---

## Address APIs

| Use Case | Method   | Endpoint                                    | Description                  |
| -------- | -------- | ------------------------------------------- | ---------------------------- |
| UC-07    | `POST`   | `/contacts/{contactId}/address`             | Add address                  |
| UC-08    | `GET`    | `/contacts/{contactId}/address`             | Get contact addresses        |
| UC-09    | `PUT`    | `/contacts/{contactId}/address/{addressId}` | Update address               |
| UC-10    | `DELETE` | `/contacts/{contactId}/address/{addressId}` | Delete address               |
| UC-11    | `GET`    | `/contacts/{contactId}/details`             | Get complete contact details |

---

# 🧪 API Examples

## 1. Add Contact

### Request

```http
POST /contacts
Content-Type: application/json
```

### Request Body

```json
{
    "name": "John Doe",
    "phone": "9876543210",
    "email": "john@gmail.com"
}
```

---

## 2. Get Contact

```http
GET /contacts/1
```

### Response

```json
{
    "contactId": 1,
    "name": "John Doe",
    "phone": "9876543210",
    "email": "john@gmail.com"
}
```

---

## 3. Get All Contacts

```http
GET /contacts
```

### Response

```json
[
    {
        "contactId": 1,
        "name": "John Doe",
        "phone": "9876543210",
        "email": "john@gmail.com"
    },
    {
        "contactId": 2,
        "name": "David",
        "phone": "9123456780",
        "email": "david@gmail.com"
    }
]
```

---

## 4. Update Contact

```http
PUT /contacts/1
Content-Type: application/json
```

```json
{
    "name": "John Smith",
    "phone": "9999999999",
    "email": "johnsmith@gmail.com"
}
```

---

## 5. Delete Contact

```http
DELETE /contacts/1
```

Because the database uses `ON DELETE CASCADE`, associated addresses are also removed.

---

## 6. Search Contact

```http
GET /contacts/search?name=john
```

The search supports partial matching.

For example:

```text
john
```

can match:

```text
John
Johnson
Johnny
```

The implementation uses PostgreSQL:

```sql
WHERE name ILIKE ?
```

---

# 🏠 Address APIs

## 7. Add Address

```http
POST /contacts/1/address
Content-Type: application/json
```

```json
{
    "street": "MG Road",
    "city": "Bangalore",
    "state": "Karnataka",
    "pincode": "560001"
}
```

The `contactId` is obtained from the URL rather than the request body.

---

## 8. Get Addresses

```http
GET /contacts/1/address
```

### Response

```json
[
    {
        "addressId": 1,
        "contactId": 1,
        "street": "MG Road",
        "city": "Bangalore",
        "state": "Karnataka",
        "pincode": "560001"
    }
]
```

---

## 9. Update Address

```http
PUT /contacts/1/address/1
Content-Type: application/json
```

```json
{
    "street": "Brigade Road",
    "city": "Bangalore",
    "state": "Karnataka",
    "pincode": "560002"
}
```

---

## 10. Delete Address

```http
DELETE /contacts/1/address/1
```

---

# 📋 Complete Contact Details

## 11. Get Contact Details

```http
GET /contacts/1/details
```

### Response

```json
{
    "contact": {
        "contactId": 1,
        "name": "John Doe",
        "phone": "9876543210",
        "email": "john@gmail.com"
    },
    "addresses": [
        {
            "addressId": 1,
            "contactId": 1,
            "street": "MG Road",
            "city": "Bangalore",
            "state": "Karnataka",
            "pincode": "560001"
        },
        {
            "addressId": 2,
            "contactId": 1,
            "street": "Brigade Road",
            "city": "Bangalore",
            "state": "Karnataka",
            "pincode": "560002"
        }
    ]
}
```

This endpoint combines information from both:

```text
ContactDAO
    +
AddressDAO
    ↓
ContactDetails
```

---

# 🔄 Request Flow

For example:

```http
POST /contacts
```

The request flows through the application as follows:

```text
Client
  │
  ▼
Tomcat
  │
  ▼
DispatcherServlet
  │
  ▼
ContactController
  │
  ▼
ContactService
  │
  ▼
ContactDAO
  │
  ▼
ContactRepository
  │
  ▼
JdbcTemplate
  │
  ▼
PostgreSQL
```

The response follows the reverse path:

```text
PostgreSQL
    ↓
JdbcTemplate
    ↓
Repository
    ↓
DAO
    ↓
Service
    ↓
Controller
    ↓
Jackson
    ↓
JSON Response
```

---

# 🧩 Layer Responsibilities

## Controller

Responsible for:

* Handling HTTP requests
* Mapping URLs
* Reading request parameters
* Reading JSON request bodies
* Returning responses

Example annotations:

```java
@RestController
@RequestMapping
@GetMapping
@PostMapping
@PutMapping
@DeleteMapping
```

---

## Service

Responsible for:

* Business logic
* Validation
* Coordinating multiple DAO operations
* Preparing combined responses

Example:

```text
ContactService
      │
      ├── ContactDAO
      │
      └── AddressDAO
```

---

## DAO

Defines database operation contracts.

Example:

```java
public interface ContactDAO {

    int addContact(Contact contact);

    Contact getContact(int id);

    List<Contact> getAllContacts();

    int updateContact(int id, Contact contact);

    int deleteContact(int id);

    List<Contact> searchContact(String name);
}
```

---

## Repository

Implements the DAO and performs actual database operations using `JdbcTemplate`.

Example:

```java
@Repository
public class ContactRepository implements ContactDAO {
    
}
```

---

## RowMapper

Converts a PostgreSQL `ResultSet` into Java model objects.

```text
ResultSet
    ↓
ContactRowMapper
    ↓
Contact
```

---

# ✅ Business Rules

The application follows these rules:

1. Contact name is mandatory.
2. Phone number is mandatory.
3. Email should be valid.
4. Contact IDs are unique.
5. An address must belong to an existing contact.
6. A contact can have multiple addresses.
7. Deleting a contact removes its associated addresses using cascade deletion.
8. Contact search supports partial name matching.
9. Address updates identify the specific address using `addressId`.
10. Contact details combine contact and address information.

---

# 🚀 How to Run the Project

## Step 1 — Create PostgreSQL Database

Create a database:

```sql
CREATE DATABASE addressbook;
```

Connect to the database:

```sql
\c addressbook
```

---

## Step 2 — Create Contacts Table

```sql
CREATE TABLE contacts (
    contact_id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(150)
);
```

---

## Step 3 — Create Addresses Table

```sql
CREATE TABLE addresses (
    address_id SERIAL PRIMARY KEY,
    contact_id INT NOT NULL,
    street VARCHAR(200),
    city VARCHAR(100),
    state VARCHAR(100),
    pincode VARCHAR(10),

    CONSTRAINT fk_contact
        FOREIGN KEY (contact_id)
        REFERENCES contacts(contact_id)
        ON DELETE CASCADE
);
```

---

## Step 4 — Configure Database Connection

Update `applicationContext.xml`:

```xml
<property name="url"
          value="jdbc:postgresql://localhost:5432/addressbook"/>

<property name="username"
          value="postgres"/>

<property name="password"
          value="YOUR_PASSWORD"/>
```

---

## Step 5 — Build the Project

Using Maven:

```bash
mvn clean install
```

---

## Step 6 — Deploy to Tomcat

Deploy the generated WAR file to Tomcat 10.1.

Example:

```text
target/AddressBookApp.war
```

Place it inside:

```text
tomcat/webapps/
```

Start Tomcat.

---

## Step 7 — Test with Postman

Example base URL:

```text
http://localhost:8080/AddressBookApp
```

Then:

```text
POST http://localhost:8080/AddressBookApp/contacts
```

---

# 🧪 Testing Checklist

Before considering the project complete, test:

```text
☐ Add contact
☐ Get contact by ID
☐ Get all contacts
☐ Update contact
☐ Delete contact
☐ Search contact
☐ Add address
☐ Get addresses
☐ Update address
☐ Delete address
☐ Get complete contact details
☐ Add address for invalid contact
☐ Get nonexistent contact
☐ Update nonexistent contact
☐ Delete nonexistent contact
☐ Verify cascade deletion
☐ Verify partial name search
☐ Verify JSON request/response
```

---

# ⚠️ Common Errors

## 415 Unsupported Media Type

If you receive:

```text
HTTP Status 415
Unsupported Media Type
```

ensure Jackson is available and `dispatcher-servlet.xml` contains:

```xml
<mvc:annotation-driven/>
```

Also send:

```text
Content-Type: application/json
```

from Postman.

---

## Parameter Name Not Available

If Spring reports:

```text
Name for argument of type java.lang.String
not specified
```

use explicit parameter names:

```java
@PathVariable("id") int id
```

and:

```java
@RequestParam("name") String name
```

This avoids relying on Java compiler parameter metadata.

---

# 🔐 Validation and Error Handling

The service layer validates important business rules before accessing the database.

Examples:

```text
Missing name
Missing phone
Invalid email
Contact does not exist
Address does not exist
```

A future enhancement can introduce:

```java
@RestControllerAdvice
```

for centralized exception handling and standardized error responses.

---

# 📈 Future Enhancements

Possible improvements include:

* Bean Validation using `@Valid`
* Custom exception classes
* Global exception handling
* Standard `ResponseEntity` responses
* Pagination
* Sorting
* Advanced contact search
* Email and phone validation
* Address ownership validation
* Transaction management
* Connection pooling
* Unit testing
* Integration testing
* Swagger/OpenAPI documentation
* Logging using SLF4J
* Dockerized PostgreSQL
* Authentication and authorization

---

# 🎯 Learning Objectives

This project demonstrates practical understanding of:

* Spring MVC architecture
* DispatcherServlet
* XML-based Spring configuration
* Dependency Injection
* IoC container
* REST API development
* Spring annotations
* `JdbcTemplate`
* DataSource configuration
* DAO pattern
* Repository pattern
* Service layer
* RowMapper
* PostgreSQL
* SQL CRUD operations
* One-to-many relationships
* Foreign keys
* Cascade deletion
* JSON serialization/deserialization
* HTTP methods and status codes
* Maven
* Tomcat deployment

---

# 👨‍💻 Author

**Saravanan S**

Java Developer | Spring MVC | JDBC | PostgreSQL

---

# 📄 License

This project is created for learning and development purposes.
