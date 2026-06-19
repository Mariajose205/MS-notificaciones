# Fitlife MS-notificaciones

Microservicio de gestión de notificaciones para FitLife. Este servicio maneja el envío y gestión de notificaciones a usuarios, incluyendo notificaciones de pagos y eventos del sistema.

## Características

- **Gestión de Notificaciones**: CRUD completo para notificaciones
- **Eventos de RabbitMQ**: Consumidor de eventos de pagos desde RabbitMQ
- **Estados de Notificación**: Pendiente, Enviada, Leída, Fallida
- **Integración con Pagos**: Escucha eventos del microservicio de pagos
- **REST API**: Endpoints completos para gestión de notificaciones
- **Unit Testing**: Pruebas unitarias con JUnit y Mockito

## Tecnologías

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- RabbitMQ
- MySQL 8.0
- Maven
- Docker

## Endpoints

### Gestión de Notificaciones
- `POST /notificaciones` - Crear nueva notificación
- `GET /notificaciones` - Obtener todas las notificaciones
- `GET /notificaciones/{id}` - Obtener notificación por ID
- `PUT /notificaciones/{id}` - Actualizar notificación
- `DELETE /notificaciones/{id}` - Eliminar notificación
- `GET /notificaciones/usuario/{usuarioId}` - Obtener notificaciones por usuario

## Configuración

### Variables de Entorno

```env
SPRING_DATASOURCE_URL=jdbc:mysql://mysql-notificaciones:3306/fitlife_notificaciones_db
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=root
SPRING_JPA_HIBERNATE_DDL_AUTO=update
SPRING_RABBITMQ_HOST=rabbitmq
SPRING_RABBITMQ_PORT=5672
SPRING_RABBITMQ_USERNAME=guest
SPRING_RABBITMQ_PASSWORD=guest
```

## Desarrollo

### Compilar el proyecto
```bash
mvn clean package
```

### Ejecutar pruebas
```bash
mvn test
```

### Ejecutar localmente
```bash
mvn spring-boot:run
```

## Docker

### Construir imagen
```bash
docker build -t fitlife-notificaciones:latest .
```

### Ejecutar contenedor
```bash
docker run -p 8084:8084 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/fitlife_notificaciones_db \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=root \
  -e SPRING_RABBITMQ_HOST=host.docker.internal \
  fitlife-notificaciones:latest
```

## GitHub Actions

Este repositorio utiliza GitHub Actions para CI/CD:

- **Build**: Compila el proyecto con Maven
- **Test**: Ejecuta pruebas unitarias
- **Docker Build**: Construye la imagen Docker
- **Docker Push**: Sube la imagen a Docker Hub

## Contribución

1. Fork el repositorio
2. Crea una rama para tu feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit tus cambios (`git commit -m 'Agrega nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Abre un Pull Request

## Licencia

Este proyecto es parte de FitLife Gym Management System.
