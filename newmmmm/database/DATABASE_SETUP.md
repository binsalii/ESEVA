# Database Setup Guide for Akshaya Portal

## Prerequisites
- MySQL Workbench installed and running
- Java 17+ installed
- Maven installed

## Step 1: Database Setup in MySQL Workbench

1. **Open MySQL Workbench** and connect to your MySQL server
2. **Create the database** (if not already created):
   ```sql
   CREATE DATABASE akshaya_portal;
   ```

3. **Run the setup script**:
   - Open the `backend/database_setup.sql` file
   - Copy all the SQL commands
   - Paste and execute them in MySQL Workbench
   - This will create all required tables and insert sample data

## Step 2: Verify Database Connection

1. **Test the connection** using the test script:
   ```bash
   cd backend
   javac -cp "mysql-connector-java-8.0.33.jar" test_connection.java
   java -cp ".:mysql-connector-java-8.0.33.jar" TestConnection
   ```

2. **Expected output**:
   ```
   ✅ Database connection successful!
   Connected to: akshaya_portal
   ```

## Step 3: Start the Backend Application

1. **Navigate to backend directory**:
   ```bash
   cd backend
   ```

2. **Install dependencies**:
   ```bash
   mvn clean install
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Expected output**:
   ```
   🚀 Akshaya Backend Server is running!
   📊 Health check: http://localhost:8080/api/health
   ```

## Step 4: Test the API

1. **Test health endpoint**:
   ```bash
   curl http://localhost:8080/api/health
   ```

2. **Test services endpoint**:
   ```bash
   curl http://localhost:8080/api/services
   ```

## Troubleshooting

### Common Issues:

1. **Connection Refused**:
   - Ensure MySQL server is running
   - Check if port 3306 is accessible
   - Verify username/password

2. **Database Not Found**:
   - Run the database setup script
   - Ensure database name is `akshaya_portal`

3. **Access Denied**:
   - Check MySQL user permissions
   - Ensure user has access to `akshaya_portal` database

4. **Port Already in Use**:
   - Change port in `application.yml` if 8080 is busy
   - Kill existing processes using port 8080

### Database Configuration:

The application is configured to connect to:
- **Host**: localhost
- **Port**: 3306
- **Database**: akshaya_portal
- **Username**: root
- **Password**: Victus@S10

### Tables Created:

1. `users` - User accounts and profiles
2. `services` - Available government services
3. `centres` - Service centers/locations
4. `bookings` - Appointment bookings
5. `applications` - Service applications
6. `application_status_logs` - Status tracking history

### Sample Data:

The setup script includes:
- 4 default services (Birth Certificate, Income Certificate, etc.)
- 3 default centres (Trivandrum, Kochi, Kozhikode)
- Proper indexes for performance

## Next Steps:

1. Start the frontend application
2. Test user registration and login
3. Test service booking functionality
4. Verify application tracking

## Support:

If you encounter any issues:
1. Check MySQL Workbench connection
2. Verify database exists and has correct tables
3. Check application logs for detailed error messages
4. Ensure all dependencies are installed correctly

