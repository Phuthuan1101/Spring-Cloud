Spring Cloud skeleton generated from project-plan.md

Modules:
- config-server
- eureka-server
- gateway-server
- admin-server
- auth-server (resource-server config to validate Keycloak JWT)
- service-product
- service-user
- mail-service

How to build (from project root):

# Build all modules
mvn -U -e -DskipTests clean package

# Run docker-compose (requires docker)
cd infra
docker compose up --build

Notes:
- Keycloak exposed to host on http://localhost:8084 but other containers should use http://keycloak:8080
- Config repo is mounted into the config-repo container at /config-repo; Config Server points to file:///config-repo
