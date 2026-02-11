mvn clean install
cd security
mvn spring-boot:run

 # (endpoints)
POST /api/auth/login
GET /api/user/me
GET /api/admin/users
