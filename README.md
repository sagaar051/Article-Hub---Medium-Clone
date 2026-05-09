# Article-Hub---Medium-Clone
A Medium-like blogging platform built with Java &amp; Spring Boot. Create, publish, and manage articles with public/private visibility control.
# Article Hub - Medium Clone

A modern blogging web application built with Java and Spring Boot that allows users to create, publish, and manage articles with public and private visibility controls.

## 🌟 Features

- **User Authentication**
  - User registration with secure password handling
  - Login/Logout functionality
  - Session-based user management

- **Article Management**
  - Create articles with rich content
  - Publish articles with visibility control (Public/Private)
  - View articles based on visibility and user permissions
  - Delete articles

- **Visibility Control**
  - **Public Articles**: Visible to all users
  - **Private Articles**: Visible only to the author

- **User-Friendly Interface**
  - Responsive design inspired by Medium
  - Intuitive article creation form
  - Article viewing and management dashboard

## 🛠️ Technology Stack

- **Backend Framework**: Spring Boot
- **Language**: Java 8+
- **Build Tool**: Maven
- **Database**: (Configure based on your setup - PostgreSQL
- **Template Engine**: Thymeleaf
- **Server**: Apache Tomcat (embedded with Spring Boot)
- **Session Management**: Jakarta Servlet

## 📋 Prerequisites

Before you begin, ensure you have installed:

- Java JDK 8 or higher
- Maven 3.6 or higher
- Git
- IDE (IntelliJ IDEA, Eclipse, or VS Code recommended)
- Database server (MySQL/PostgreSQL) - if using external database

## 🚀 Installation

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/article-hub.git
cd article-hub
```

### 2. Configure Database Connection
Edit `src/main/resources/application.properties`:
```properties
# MySQL Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/blogging_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# Server Configuration
server.port=8080
```

### 3. Install Dependencies
```bash
mvn clean install
```

### 4. Run the Application
```bash
mvn spring-boot:run
```

The application will start at `http://localhost:8080`

## 📁 Project Structure

```
article-hub/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/blogging_1/
│   │   │       ├── controller/
│   │   │       │   └── ArticleController.java
│   │   │       ├── model/
│   │   │       │   ├── UserModel.java
│   │   │       │   ├── ArticleModel.java
│   │   │       │   └── Visibility.java (Enum)
│   │   │       ├── service/
│   │   │       │   ├── ArticleService.java
│   │   │       │   └── UserService.java
│   │   │       ├── repository/
│   │   │       │   ├── ArticleRepository.java
│   │   │       │   └── UserRepository.java
│   │   │       └── BloggingApplication.java
│   │   ├── resources/
│   │   │   ├── application.properties
│   │   │   ├── static/
│   │   │   │   ├── css/
│   │   │   │   ├── js/
│   │   │   │   └── images/
│   │   │   └── templates/
│   │   │       ├── medium.html
│   │   │       ├── viewArticles.html
│   │   │       ├── deleteArticle.html
│   │   │       ├── register.html
│   │   │       └── login.html
│   └── test/
│       └── java/
├── pom.xml
└── README.md
```

## 🎯 API Endpoints

### Article Management
- **GET** `/articles/create` - Show article creation form
- **POST** `/articles/create` - Create a new article
- **GET** `/articles/view` - View all visible articles
- **GET** `/articles/delete` - Show delete article page
- **POST** `/articles/delete` - Delete an article by ID

## 📝 Usage Examples

### Create an Article
1. Log in to your account
2. Navigate to "Create Article"
3. Fill in the title and content
4. Select visibility (Public/Private)
5. Click "Publish"

### View Articles
1. Go to "View Articles"
2. See all articles you have permission to view
3. Private articles are only visible to their authors

### Delete an Article
1. Navigate to "Delete Article"
2. Enter the article ID
3. Confirm deletion

## 🔐 Security Features

- Session-based authentication
- User validation before article operations
- Visibility-based access control
- SQL injection prevention through parameterized queries

## 🧪 Testing

Run unit tests with Maven:
```bash
mvn test
```

## 📦 Dependencies

Key dependencies in `pom.xml`:
- Spring Boot Web
- Spring Boot Data JPA
- Spring Boot Thymeleaf
- MySQL/Database Driver
- Jakarta Servlet API

Example `pom.xml` snippet:
```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-thymeleaf</artifactId>
    </dependency>
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
    </dependency>
</dependencies>
```

## 🐛 Troubleshooting

### Port 8080 already in use
Change the port in `application.properties`:
```properties
server.port=8081
```

### Database connection error
- Verify database server is running
- Check database credentials in `application.properties`
- Ensure database exists and user has proper permissions

### Session expires immediately
Check session timeout configuration in `application.properties`:
```properties
server.servlet.session.timeout=30m
```

## 🚀 Future Enhancements

- [ ] Comment system on articles
- [ ] Search and filter functionality
- [ ] User profiles and follow system
- [ ] Article categories and tags
- [ ] Like/favorite articles feature
- [ ] Email notifications
- [ ] Article edit functionality
- [ ] Admin dashboard
- [ ] Social sharing options

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👨‍💻 Author

**Sagar Gouda**  
Java Full Stack Developer  
📧 Email: sagargy555@gmail.com 
📞 Phone: +91 7873164324
🔗 [LinkedIn](https://www.linkedin.com/in/sagar051/)

## 🙏 Acknowledgments

- Inspired by Medium
- Built with Spring Boot community resources
- Thanks to all contributors

## 📞 Support

For support, sagargyor open an issue on GitHub.

---

**Happy Blogging! 📝✨**
