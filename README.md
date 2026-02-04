# ETL API - Spring Boot 17 con Arquitectura Hexagonal

API REST completa para procesamiento ETL (Extract, Transform, Load) con arquitectura hexagonal.

## Características

- ✅ **Arquitectura Hexagonal**: Separación clara entre dominio e infraestructura
- ✅ **ETL Pipeline**: Extract, Transform, Load automatizado
- ✅ **Java 17**: Últimas características del lenguaje
- ✅ **Spring Boot 3.1**: Framework moderno y robusto
- ✅ **PostgreSQL**: Base de datos relacional
- ✅ **Docker**: Contenerización completa
- ✅ **API REST**: Endpoints bien definidos
- ✅ **Scheduled Jobs**: ETL programado
- ✅ **Validación**: Validación de datos con Bean Validation
- ✅ **Logging**: Logging estructurado

## Requisitos

- Java 17+
- Maven 3.8+
- Docker & Docker Compose
- PostgreSQL 15+

## Inicio Rápido

### Con Docker (Recomendado)

```bash
# Construir y levantar servicios
docker-compose up -d

# Ver logs
docker-compose logs -f etl-api

# Acceder a la API
curl http://localhost:8080/etl-api/actuator/health
```

### Sin Docker
```bash
# Iniciar PostgreSQL localmente
# Configurar variables de entorno

export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=etl_db
export DB_USERNAME=etl_user
export DB_PASSWORD=etl_pass
```

# Construir y ejecutar
```
mvn clean package
```

API Endpoints
- ✅ ETL Operations
- ✅ POST /api/v1/etl/execute - Ejecutar ETL con archivo CSV
- ✅ GET /api/v1/etl/jobs/{jobId} - Obtener estado de job
- ✅ GET /api/v1/etl/jobs - Listar jobs recientes

- ✅ Data Operations
- ✅ GET /api/v1/data - Listar datos procesados
- ✅ GET /api/v1/data/{id} - Obtener dato por ID
- ✅ DELETE /api/v1/data/{id} - Eliminar dato

- Actuator
- ✅ GET /actuator/health - Health check
- ✅ GET /actuator/info - Información de la aplicación
- ✅ GET /actuator/metrics - Métricas

- Ejemplo de Uso

```bash
# Subir archivo CSV y ejecutar ETL
curl -X POST http://localhost:8080/etl-api/api/v1/etl/execute \
  -F "file=@sample.csv"

# Obtener estado del job
curl http://localhost:8080/etl-api/api/v1/etl/jobs/{jobId}

# Listar datos procesados
curl http://localhost:8080/etl-api/api/v1/data?page=0&size=10
Estructura de Directorios
```

```

src/main/java/com/etl/api/
├── domain/           # Lógica de negocio pura
│   ├── model/       # Entidades del dominio
│   ├── ports/       # Interfaces (puertos)
│   └── service/     # Servicios del dominio
├── infrastructure/  # Implementaciones (adaptadores)
│   ├── adapter/     # Adaptadores de puertos
│   ├── persistence/ # Persistencia JPA
│   └── scheduler/   # Tareas programadas
└── web/            # Capa web (REST controllers)
```

### Tecnologías
- Backend: Spring Boot 3.1, Java 17
- Base de Datos: PostgreSQL 15
- Persistencia: Spring Data JPA, Hibernate
- ETL: OpenCSV, Jackson
- Contenedores: Docker, Docker Compose
- Testing: JUnit 5, Testcontainers

## Configuración


### Ver application.yml para configuración completa.
### Variables de entorno disponibles:
```
DB_HOST - Host de PostgreSQL
DB_PORT - Puerto de PostgreSQL
DB_NAME - Nombre de base de datos
DB_USERNAME - Usuario de base de datos
DB_PASSWORD - Contraseña de base de datos
```

Pruebas
```bash
mvn test
```

Licencia
MIT License

