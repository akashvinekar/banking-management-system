# Banking Management System

A backend REST API application developed using Java and Spring Boot to manage banking operations such as account creation, deposits, withdrawals, balance enquiries and fund transfers.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

## Features

- Create and manage bank accounts
- Retrieve account details
- View all bank accounts
- Update and delete accounts
- Deposit money into accounts
- Withdraw money from accounts
- Transfer money between accounts
- Check account balances
- Database operations using Spring Data JPA
- Transaction management using `@Transactional`

## Architecture

The application follows a layered architecture:

- **Controller:** Handles incoming REST API requests.
- **Service:** Contains business logic.
- **Repository:** Communicates with the MySQL database.
- **Entity:** Represents database tables.
- **DTO:** Transfers request data between API layers.

## Database

MySQL is used to store account information and related banking data.

Configure your database credentials using environment variables before running the application.

## Running the Project

1. Clone the repository.
2. Open the project in your IDE.
3. Configure MySQL database credentials.
4. Create the required database.
5. Run the Spring Boot application.
6. Test the REST APIs using Postman.

## Future Enhancements

- Spring Security and JWT authentication
- Role-based authorization
- Transaction history
- Email OTP verification
- Unit and integration testing
