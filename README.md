# Payment Orchestrator Microservice

## Objective

Design and build a Microservice for a Transaction Orchestration API following
the Hexagonal Architecture model using Spring Boot.

## General Context

- The application must allow the entry of information through a RESTful
  interface.
- Input information must be validated for mandatory fields.
- The entered information must be stored in a data repository.
- It must be possible to consult the information stored in the data repository
  through a query API.
- The design and implementation should consider good software development
  practices, including application architecture design, OOP concepts, and clean
  code.

## Key Features

### 1. API Contract (REST)

#### Transaction Processing

- **Endpoint:** `POST /api/v1/transactions`
- **Request/Response:** Structures with fields in `snake_case`.

##### Request Fields

**Mandatory:**

- `client_transaction_id`: Unique transaction identifier from the client system.
- `amount`: Transaction amount in cents.
- `currency`: 3-letter currency code (ISO 4217).
- `country_code`: 2-letter country code (ISO 3166-1 Alpha-2).
- `payment_method_id`: Payment method identifier.
- `webhook_url`: Webhook URL for transaction status updates.
- `redirect_url`: URL to redirect the client after payment.
- `customer`: Customer information object.

**Optional:**

- `description`: Transaction description.
- `expiration_time`: Payment link expiration time.

**Customer Object Fields:**

- `document_type`: Customer's legal document type.
- `document_number`: Customer's legal document number.
- `country_calling_code`: Customer's country calling code.
- `phone_number`: Customer's phone number.
- `email`: Customer's email address.
- `first_name`: Customer's first name.
- `middle_name`: Customer's middle name.
- `last_name`: Customer's last name.
- `second_last_name`: Customer's second last name.

##### Response Fields

**Mandatory:**

- `response_code`: Process response code (`000` for success).
- `response_message`: Descriptive message of the operation result.
- `data`: Variable field for the API response.

**Transaction Object in Response (inside `data`):**

- `transaction_id`: Unique transaction identifier assigned by the microservice.
- `processing_date`: Transaction processing date.
- `client_transaction_id`: Unique transaction identifier from the client system.
- `payment_method_id`: Payment method identifier.
- `currency`: 3-letter currency code (ISO 4217).
- `country_code`: 2-letter country code (ISO 3166-1 Alpha-2).
- `description`: Transaction description.

#### Transaction Query

- **Endpoint:** `GET /api/v1/transactions/{transaction_id}`
- **Description:** Retrieve transaction information by its unique identifier.

##### Response

Returns the same structure as the Transaction Processing response, containing
the stored transaction details.

### 2. Error Handling & Status Codes

The API uses a standardized response structure for both success and error
scenarios.

| HTTP Status               | Response Code | Message                 | Description                                          |
| :------------------------ | :------------ | :---------------------- | :--------------------------------------------------- |
| 200 OK                    | `000`         | Successful operation    | Transaction processed or found successfully.         |
| 400 Bad Request           | `100`         | Validation Error        | General validation error.                            |
| 400 Bad Request           | `101`         | Mandatory field missing | A required field is missing in the request.          |
| 400 Bad Request           | `102`         | Invalid format          | A field has an invalid format (e.g., email, number). |
| 500 Internal Server Error | `200`         | Internal Server Error   | Unexpected system error.                             |
| 502 Bad Gateway           | `300`         | Provider Error          | Error communicating with the payment provider.       |

### 3. Backend Logic

- **Hexagonal Architecture:** The core logic is isolated from external
  dependencies.
- **Orchestration:**
  1.  Validate request data (mandatory fields, formats).
  2.  Persist transaction state to the database (status: PENDING).
  3.  Send transaction to the Payment Provider Adapter.
  4.  Update transaction state based on provider response.
  5.  Return response to the client.

### 4. Storage (Database Schema)

The solution uses a relational database (e.g., PostgreSQL/H2) with the following
schema design:

**Table: `transactions`**

- `id` (PK): UUID, Microservice transaction ID.
- `client_transaction_id`: String, Client's reference.
- `amount`: BigInt, Amount in cents.
- `currency`: String(3).
- `country_code`: String(2).
- `payment_method_id`: String.
- `status`: String (PENDING, APPROVED, REJECTED).
- `created_at`: Timestamp.
- `updated_at`: Timestamp.
- `customer_id` (FK): Reference to customers table.

**Table: `customers`**

- `id` (PK): UUID.
- `document_type`: String.
- `document_number`: String.
- `email`: String.
- `first_name`: String.
- `last_name`: String.
- ... (other customer fields)

### 5. Architecture

This project uses a **Hexagonal Architecture** (Ports and Adapters):

- **`domain`**: Pure business entities (`Transaction`, `Customer`) and
  exceptions.
- **`application`**:
  - **Ports**: Interfaces for inbound (`TransactionUseCase`) and outbound
    (`TransactionRepositoryPort`, `PaymentGatewayPort`) communication.
  - **Services**: Implementation of use cases (`TransactionService`).
- **`infrastructure`**:
  - **Adapters**:
    - **Inbound**: REST Controllers (`TransactionController`).
    - **Outbound**: JPA Repositories (`JpaTransactionRepository`), Payment
      Gateway Client (`MockPaymentGateway`).

## How to Build and Run

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Build

To build the project and generate the JAR file, run the following command from
the project root:

```bash
./mvnw clean install
```

### Run

To start the application, run the following command:

```bash
java -jar target/orchestrator-0.0.1-SNAPSHOT.jar
```

The application will be available at `http://localhost:8080`.

### Swagger / OpenAPI

API documentation is available at: `http://localhost:8080/swagger-ui.html`

## Database Configuration

### Default: H2 In-Memory

By default, this application uses an **H2 in-memory database**.

- **Implication**: All data is **lost** when the application is restarted.
- **Console**: You can access the H2 console at
  `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:paymentdb`, User:
  `sa`, Password: `password`).

### Production: PostgreSQL

To use a persistent PostgreSQL database suitable for production:

1.  Ensure you have a PostgreSQL instance running.
2.  Create a database named `paymentdb`.
3.  Update (or override) the following properties in
    `src/main/resources/application.properties` (or via environment variables):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/paymentdb
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

## Docker Support

You can verify the application works in a containerized environment using the
provided `Dockerfile`.

### 1. Build the JAR

```bash
./mvnw clean package -DskipTests
```

### 2. Build the Docker Image

```bash
docker build -t payment-orchestrator .
```

### 3. Run the Container

```bash
docker run -p 8080:8080 payment-orchestrator
```

## Quick Test (cURL)

You can test the transaction creation endpoint immediately using the following
command. This payload uses the required `snake_case` format:

```bash
curl -X POST http://localhost:8080/api/v1/transactions \
-H "Content-Type: application/json" \
-d '{
    "client_transaction_id": "CLI-001",
    "amount": 15000,
    "currency": "USD",
    "country_code": "US",
    "payment_method_id": "VISA",
    "webhook_url": "https://webhook.site/test",
    "redirect_url": "https://example.com",
    "description": "Test Transaction",
    "customer": {
        "document_type": "DNI",
        "document_number": "12345678",
        "country_calling_code": "+1",
        "phone_number": "5551234",
        "email": "test@example.com",
        "first_name": "John",
        "first_last_name": "Doe"
    }
}'
```

## How to Run Tests

To execute the unit and integration tests, run the following command from the
project root:

```bash
./mvnw test
```
