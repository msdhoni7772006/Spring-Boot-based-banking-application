# Banking Management System

A comprehensive Banking Management System built with Spring Boot, Spring Data JPA, Hibernate, and MySQL.

## Features

### 1. Authentication
- Admin and Manager login with role-based access control
- Admin: Full access (CRUD operations, transactions, reports)
- Manager: Limited access (view accounts, search, reports only)

### 2. Account Management
- Create new customer bank accounts
- Update account details and balances
- Delete customer accounts
- View all accounts with pagination

### 3. Transaction Management
- Deposit money to accounts
- Withdraw money from accounts
- Balance validation and updates

### 4. Search & Sort
- Search accounts by customer name or account type
- Sort accounts by balance or account number

### 5. Reports
- All active accounts report
- Low-balance accounts report (balance < 1000)
- Summary report with total accounts and bank balance

## Database Setup (MySQL)

### Prerequisites
- MySQL Server 8.0 or higher
- Java 17 or higher
- Maven 3.6 or higher

### Database Configuration

1. **Install MySQL** (if not already installed):
   ```bash
   # On Ubuntu/Debian
   sudo apt update
   sudo apt install mysql-server
   
   # On macOS with Homebrew
   brew install mysql
   
   # On Windows - Download from MySQL official website
   ```

2. **Start MySQL Service**:
   ```bash
   # On Ubuntu/Debian
   sudo systemctl start mysql
   
   # On macOS
   brew services start mysql
   
   # On Windows - Use MySQL Workbench or Services
   ```

3. **Create Database and User** (Optional - app will create database automatically):
   ```sql
   -- Connect to MySQL as root
   mysql -u root -p
   
   -- Create database (optional - app creates it automatically)
   CREATE DATABASE IF NOT EXISTS bankdb;
   
   -- Create dedicated user (recommended for production)
   CREATE USER 'bankuser'@'localhost' IDENTIFIED BY 'bankpass123';
   GRANT ALL PRIVILEGES ON bankdb.* TO 'bankuser'@'localhost';
   FLUSH PRIVILEGES;
   ```

4. **Update application.properties** (if using custom user):
   ```properties
   spring.datasource.username=bankuser
   spring.datasource.password=bankpass123
   ```

### Default Configuration
The application is configured to:
- Connect to MySQL on `localhost:3306`
- Use database name `bankdb` (created automatically)
- Use username `root` with password `password`
- Create tables automatically on startup
- Insert sample data on first run

## Running the Application

1. **Clone and build**:
   ```bash
   git clone <repository-url>
   cd banking-management-system
   mvn clean install
   ```

2. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

3. **Access the application**:
   - Web Interface: http://localhost:8080
   - API Documentation: http://localhost:8080/api (for Postman testing)

## Default Login Credentials

### Admin User (Full Access)
- Username: `admin`
- Password: `admin123`

### Manager User (Limited Access)
- Username: `manager`
- Password: `manager123`

## API Endpoints (for Postman Testing)

### Authentication
- `POST /api/login` - Login with username/password

### Account Management (Admin only)
- `GET /api/accounts` - Get all accounts
- `POST /api/accounts` - Create new account
- `PUT /api/accounts/{id}` - Update account
- `DELETE /api/accounts/{id}` - Delete account

### Transactions (Admin only)
- `POST /api/accounts/{id}/deposit` - Deposit money
- `POST /api/accounts/{id}/withdraw` - Withdraw money

### Search & Reports (Admin & Manager)
- `GET /api/accounts/search?name={name}` - Search by name
- `GET /api/accounts/search?type={type}` - Search by account type
- `GET /api/accounts/sort?by={field}&order={asc|desc}` - Sort accounts
- `GET /api/reports/all` - All accounts report
- `GET /api/reports/low-balance` - Low balance accounts
- `GET /api/reports/summary` - Summary statistics

## Sample Data

The application automatically creates:
- 2 admin users (admin, manager)
- 5 sample customer accounts with varying balances
- Different account types (SAVINGS, CURRENT)

## Production Considerations

1. **Security**: 
   - Change default passwords
   - Use environment variables for database credentials
   - Implement password hashing (currently plain text for demo)

2. **Database**:
   - Use connection pooling
   - Configure proper backup strategy
   - Set up database monitoring

3. **Application**:
   - Configure logging levels
   - Set up application monitoring
   - Use HTTPS in production

## Troubleshooting

### Common Issues

1. **MySQL Connection Error**:
   - Ensure MySQL is running
   - Check username/password in application.properties
   - Verify database exists or set `createDatabaseIfNotExist=true`

2. **Port Already in Use**:
   - Change server.port in application.properties
   - Kill process using port 8080: `lsof -ti:8080 | xargs kill -9`

3. **Permission Denied**:
   - Grant proper privileges to database user
   - Check MySQL user permissions

### Logs
Check application logs for detailed error information:
```bash
tail -f logs/spring.log
```