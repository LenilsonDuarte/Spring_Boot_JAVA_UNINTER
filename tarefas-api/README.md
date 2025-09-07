# Tarefas API (Sping Boot + MySQL)

Desenvolvimento Web Back End - Tarefas usando API RESTful
Lenilson Duarte - 3469514

# Stack utilizada:
- Java 21
- Spring Boot
- MySQL
- Maven

# Endpoints (base: `http://localhost:8080/api/v1/tarefas`)
- POST `/` — cria tarefa
- GET `/` — lista todas
- GET `/{id}` — busca por id
- PUT `/{id}` — atualiza
- DELETE `/{id}` — remove

# Docker

Subir MySQL:
docker run -d --name tarefas-mysql -p 3306:3306 \
  -e MYSQL_DATABASE=tarefasdb \
  -e MYSQL_USER=tarefas_user \
  -e MYSQL_PASSWORD=tarefas_pass \
  -e MYSQL_ROOT_PASSWORD=rootpass \
  mysql:8.0

docker exec -it tarefas-mysql mysql -u tarefas_user -p
senha: tarefas_pass

# Executando (no Windows):
mvnw.cmd spring-boot:run
