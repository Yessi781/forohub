# ForoHub - API REST - Challenge Back End Alura

API REST para gestión de tópicos de un foro, desarrollada con Spring Boot 3, Spring Security y JWT.

---

## Tecnologías

- Java 17
- Spring Boot 3.2
- Spring Security + JWT (Auth0)
- Spring Data JPA + Hibernate
- Flyway Migrations
- MySQL 8
- Lombok
- Maven

---

## Instalación y configuración (paso a paso)

### 1. Requisitos previos
- Java JDK 17+
- Maven 4+
- MySQL 8+
- IntelliJ IDEA (recomendado)

### 2. Clonar el repositorio
```bash
git clone https://github.com/TU_USUARIO/forohub.git
cd forohub
```

### 3. Crear la base de datos en MySQL
```sql
CREATE DATABASE forohub_db;
```

### 4. Configurar `application.properties`
Edita `src/main/resources/application.properties` y cambia:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forohub_db?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD_AQUI
```

### 5. Ejecutar el proyecto
```bash
mvn spring-boot:run
```
Flyway creará automáticamente las tablas e insertará un usuario de prueba.

---

##  Usuario de prueba (ya insertado por Flyway)

| Campo | Valor |
|-------|-------|
| correo | admin@forohub.com |
| contraseña | 123456 |

---

## Autenticación

Todas las rutas (excepto `/login`) requieren un token JWT válido en el header:

```
Authorization: Bearer <TOKEN>
```

### Obtener token
**POST** `http://localhost:8080/login`

Body (JSON):
```json
{
  "correo": "admin@forohub.com",
  "contrasena": "123456"
}
```

Respuesta:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

---

##  Endpoints de Tópicos

### Crear tópico
**POST** `/topicos`

```json
{
  "titulo": "Duda sobre Spring Security",
  "mensaje": "¿Cómo configurar JWT con Spring Boot 3?",
  "autor": "Yessica Alejandra Rodriguez",
  "curso": "Spring Boot 3"
}
```

### Listar todos los tópicos
**GET** `/topicos`

### Ver detalle de un tópico
**GET** `/topicos/{id}`

### Actualizar tópico
**PUT** `/topicos/{id}`

```json
{
  "titulo": "Nuevo título",
  "mensaje": "Nuevo mensaje",
  "status": "CERRADO"
}
```

Valores de `status`: `ABIERTO`, `CERRADO`, `SOLUCIONADO`, `NO_RESPONDIDO`

### Eliminar tópico
**DELETE** `/topicos/{id}`

---

## Estructura del proyecto

```
src/main/java/com/alura/forohub/
├── ForohubApplication.java
├── config/
│   └── SecurityConfigurations.java
├── controller/
│   ├── AutenticacionController.java
│   └── TopicoController.java
├── dto/
│   ├── DatosAutenticacion.java
│   ├── DatosTokenJWT.java
│   ├── DatosRegistroTopico.java
│   ├── DatosActualizarTopico.java
│   ├── DatosRespuestaTopico.java
│   └── DatosListadoTopico.java
├── exception/
│   └── TratadorDeErrores.java
├── model/
│   ├── Topico.java
│   ├── StatusTopico.java
│   └── Usuario.java
├── repository/
│   ├── TopicoRepository.java
│   └── UsuarioRepository.java
├── security/
│   ├── SecurityFilter.java
│   └── TokenService.java
└── service/
    └── AutenticacionService.java

src/main/resources/
├── application.properties
└── db/migration/
    ├── V1__create_usuarios_table.sql
    └── V2__create_topicos_table.sql
```

---

## Reglas de negocio implementadas

- Todos los campos son obligatorios al crear un tópico
- No se permiten tópicos duplicados (mismo título Y mensaje)
- Solo usuarios autenticados pueden usar la API
- El token JWT expira en 24 horas

---

##  Pruebas con Postman

1. Ejecutar POST `/login` para obtener el token
2. Copiar el token
3. En las demás peticiones, agregar el header:
   - Key: `Authorization`
   - Value: `Bearer <TOKEN>`
