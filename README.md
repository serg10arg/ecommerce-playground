# Ecommerce Playground

## Introducción
Ecommerce Playground es una plataforma de comercio electrónico basada en una arquitectura de microservicios, diseñada para demostrar patrones modernos de desarrollo backend. Este proyecto sirve como un entorno de aprendizaje y experimentación para implementar comunicación entre servicios, gestión de datos distribuidos y resiliencia en sistemas distribuidos.

## Características Principales
- **Arquitectura de Microservicios**: Descomposición del sistema en servicios independientes y escalables.
- **API Gateway Centralizado**: Punto de entrada único para enrutamiento de peticiones a los microservicios correspondientes.
- **Gestión de Pedidos (Order Service)**: Creación y gestión de pedidos con persistencia en base de datos.
- **Gestión de Inventario (Inventory Service)**: Control de stock de productos.
- **Notificaciones Asíncronas (Notification Service)**: Sistema de notificaciones basado en eventos utilizando Apache Kafka.
- **Resiliencia**: Implementación de Circuit Breaker (Resilience4j) para manejar fallos en la comunicación entre servicios.
- **Comunicación Síncrona y Asíncrona**: Uso de Feign Client para llamadas REST y Kafka para mensajería.
- **Base de Datos en Memoria**: Uso de H2 para facilitar el desarrollo y pruebas rápidas.
- **Contenerización**: Configuración de Docker Compose para servicios de infraestructura (Kafka, Zookeeper).

## Arquitectura del Sistema
El sistema sigue una arquitectura de microservicios donde cada componente tiene una responsabilidad única. Las peticiones externas entran a través del API Gateway, que las redirige al servicio apropiado. Los servicios se comunican entre sí de forma síncrona (HTTP/REST) para consultas directas y asíncrona (Kafka) para procesos desacoplados como notificaciones.

```mermaid
graph TD
    Client[Cliente] --> Gateway[API Gateway :8080]
    Gateway -->|/api/orders| Order[Order Service :8081]
    Gateway -->|/api/inventory| Inventory[Inventory Service :8082]
    
    Order -->|Feign Client| Inventory
    Order -->|Produce Evento| Kafka[Apache Kafka :9092]
    
    Kafka -->|Consume Evento| Notification[Notification Service :8083]
    
    subgraph Infrastructure
        Kafka
        Zookeeper[Zookeeper :2181]
    end
```

## Tecnologías Utilizadas
- **Lenguaje**: Java 24
- **Framework**: Spring Boot 3.5.0
- **Spring Cloud**: Gateway, OpenFeign, CircuitBreaker (Resilience4j)
- **Mensajería**: Apache Kafka, Spring Kafka
- **Base de Datos**: H2 Database (In-memory)
- **Persistencia**: Spring Data JPA, Hibernate
- **Herramientas de Construcción**: Gradle
- **Contenerización**: Docker, Docker Compose
- **Utilidades**: Lombok

## Documentación de la API
La API es accesible a través del API Gateway en el puerto `8080`.

### Endpoints Principales

#### Order Service
- **Crear Pedido**: `POST /api/orders`
- **Consultar Pedido**: `GET /api/orders/{id}`

#### Inventory Service
- **Consultar Inventario**: `GET /api/inventory/{skuCode}`

*Nota: Para acceder a la consola de la base de datos H2 de cada servicio, navegar a `/h2-console` en el puerto respectivo del servicio (8081, 8082).*
