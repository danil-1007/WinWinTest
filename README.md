Startt docker-compose.yml

Step 1: Registrationn

curl -i -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@test.com",
    "password": "123"
  }'
Step 2: Login
curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@test.com",
    "password": "123456"
  }'
    you will get your JWt
Step 3: send a request 
curl -i -X POST http://localhost:8080/api/process \
  -H "Authorization: Bearer <JWT_HERE>" \
  -H "Content-Type: application/json" \
  -d '{
    "text": "hello"
  }'
 do not forget to include your JWT, otherwise it wont work  
