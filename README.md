# Sistema de Gestión de Restaurante - Arquitectura de Microservicios

## Descripción

Proyecto desarrollado con Spring Boot basado en una arquitectura de microservicios para la gestión de clientes, pedidos, menú, pagos, delivery y notificaciones.

## Arquitectura

Microservicios incluidos:

* MS-CLIENTE
* MS-MENU
* MS-PEDIDOS
* MS-PAGO
* MS-DELIVERY
* MS-NOTIFICACION
* API-GATEWAY
* EUREKA-SERVER

## Componentes

### Eureka Server

Servicio de descubrimiento de microservicios.

Puerto: 8761

### API Gateway

Punto de entrada único para todos los microservicios.

Puerto: 8090

### MS-CLIENTE

Gestión de clientes.

Puerto: 8081

### MS-MENU

Gestión de platos y menú.

Puerto: 8082

### MS-PAGO

Procesamiento de pagos.

Puerto: 8083

### MS-DELIVERY

Gestión de despachos y entregas.

Puerto: 8084

### MS-NOTIFICACION

Envío de notificaciones.

Puerto: 8085

### MS-PEDIDOS

Administración de pedidos.

Puerto: 8080

## Flujo General

Cliente → API Gateway → Microservicio correspondiente

Todos los servicios se registran en Eureka y son consumidos a través del API Gateway.

## Tecnologías

* Java 21
* Spring Boot
* Spring Data JPA
* MySQL
* Eureka Server
* Spring Cloud Gateway
* OpenAPI / Swagger
* Maven
* GitHub

## Ejecución del Proyecto

1. Iniciar Eureka Server.
2. Iniciar los microservicios.
3. Iniciar API Gateway.
4. Acceder a Eureka:
   http://localhost:8761
5. Consumir APIs mediante Gateway:
   http://localhost:8090

## Autor
Britany Carreño
Carlos Colonia
Enzo palominos
