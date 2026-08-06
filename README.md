# Cafe Management System

A comprehensive Java-based desktop application for managing cafe operations, built with Java Swing for the GUI and MySQL for data persistence.

## 📋 Table of Contents
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Database Setup](#database-setup)
- [Usage](#usage)
- [Project Structure](#project-structure)
- [Screenshots](#screenshots)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

### User Management
- **User Registration & Login**: Secure user authentication system
- **Password Recovery**: Forgot password functionality
- **User Verification**: Admin can verify and manage user accounts
- **Role-based Access**: Different access levels for admin and regular users

### Product Management
- **Add New Products**: Create new menu items with details
- **View/Edit/Delete Products**: Complete CRUD operations for products
- **Category Management**: Organize products into categories
- **Inventory Tracking**: Monitor product availability

### Order Management
- **Place Orders**: Interactive order placement system
- **Bill Generation**: Automatic bill creation with PDF export
- **Order History**: View past orders and billing details
- **Real-time Updates**: Dynamic order processing

### Reporting
- **PDF Bill Generation**: Professional invoice generation using iText library
- **Order Reports**: Comprehensive order and sales reporting
- **User Activity**: Track user interactions and transactions

## 🛠️ Technologies Used

- **Programming Language**: Java
- **GUI Framework**: Java Swing
- **Database**: MySQL
- **PDF Generation**: iText Library (v2.1.7 & v5.5.13.4)
- **Database Connectivity**: MySQL Connector/J (v9.0.0)
- **Build Tool**: Apache Ant
- **IDE**: NetBeans

## 📋 Prerequisites

Before running this application, ensure you have the following installed:

- **Java Development Kit (JDK)**: Version 8 or higher
- **MySQL Server**: Version 5.7 or higher
- **MySQL Workbench** (optional, for database management)
- **NetBeans IDE** (recommended) or any Java IDE

## 🚀 Installation

1. **Clone the Repository**
   ```bash
   git clone <repository-url>
   cd CafeManagementSystem
   ```

2. **Open in NetBeans**
   - Launch NetBeans IDE
   - Go to `File > Open Project`
   - Navigate to the project directory and select it

3. **Build the Project**
   - Right-click on the project in NetBeans
   - Select `Clean and Build`

## 🗄️ Database Setup

1. **Create Database**
   ```sql
   CREATE DATABASE cms;
   USE cms;
   ```

2. **Update Database Configuration**
   - Navigate to `src/service/DatabaseConnection.java`
   - Update the database credentials:
     ```java
     private static final String url = "jdbc:mysql://localhost:3306/cms";
     private static final String user = "your_username";
     private static final String password = "your_password";
     ```

3. **Create Required Tables**
   The application will create necessary tables automatically on first run, or you can create them manually:
   ```sql
   -- Add your table creation scripts here
   -- Tables typically include: users, products, categories, orders, bills
   ```

## 💻 Usage

1. **Start the Application**
   - Run the project from NetBeans (F6)
   - Or execute the generated JAR file from the `dist` directory

2. **First Time Setup**
   - The application starts with the Login page
   - Create a new account using the Sign Up option
   - Admin users have additional privileges for user verification and product management

3. **Main Features**
   - **Login**: Access the system with your credentials
   - **Home Page**: Navigate to different modules
   - **Product Management**: Add, edit, or delete products (Admin only)
   - **Order Placement**: Create new orders and generate bills
   - **User Management**: Verify users and manage accounts (Admin only)

## 📁 Project Structure

```
CafeManagementSystem/
├── src/
│   ├── cafemanagementsystem/
│   │   ├── LoginPage.java          # User authentication
│   │   ├── SignUpPage.java         # User registration
│   │   ├── HomePage.java           # Main dashboard
│   │   ├── ForgotPassword.java     # Password recovery
│   │   ├── AddNewProduct.java      # Product creation
│   │   ├── ViewEditDeleteProduct.java # Product management
│   │   ├── ManageCategory.java     # Category management
│   │   ├── PlaceOrder.java         # Order processing
│   │   ├── ViewBillsAndOrderDetails.java # Order history
│   │   ├── VerifyUsers.java        # User verification
│   │   └── OpenPDF.java            # PDF utilities
│   ├── service/
│   │   └── DatabaseConnection.java # Database connectivity
│   ├── extras/                     # Additional utilities
│   └── images/                     # Application images
├── lib/                            # External libraries
│   ├── mysql-connector-j-9.0.0.jar
│   ├── itext-2.1.7.jar
│   └── itextpdf-5.5.13.4.jar
├── build/                          # Compiled classes
├── dist/                           # Distribution files
├── nbproject/                      # NetBeans project files
└── build.xml                       # Ant build configuration
```

## 🔧 Configuration

### Database Configuration
Update the database connection settings in `src/service/DatabaseConnection.java`:
```java
private static final String url = "jdbc:mysql://localhost:3306/cms";
private static final String user = "root";
private static final String password = "your_password";
```

### Build Configuration
The project uses Apache Ant for building. Configuration is available in `build.xml`.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🐛 Known Issues

- Database credentials are currently hardcoded (should be moved to configuration file)
- Some UI components may need responsive design improvements
- Error handling can be enhanced in certain modules

## 🔮 Future Enhancements

- [ ] Web-based interface using Spring Boot
- [ ] Advanced reporting and analytics
- [ ] Integration with payment gateways
- [ ] Mobile application support
- [ ] Cloud database integration
- [ ] Multi-language support

## 📞 Support

For support and questions, please create an issue in the repository or contact the development team.

---

**Note**: Make sure to update the database credentials and create the necessary database schema before running the application.
