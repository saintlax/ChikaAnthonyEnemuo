mvn clean install
cd security
mvn spring-boot:run

 # (endpoints)
POST /api/auth/login
GET /api/user/me
GET /api/admin/users


# (credentials)
ADMIN: username: admin, password: admin123
USER: username: user, password: password

# ( Design Decisions)
JWT handled in reusable starter
Auto-configuration via Spring Boot
Centralized error handling
Stateless security