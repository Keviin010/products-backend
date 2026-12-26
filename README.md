# Products Backend

**API REST para la gestión de productos con Java 21, Spring Boot y PostgreSQL, organizada en capas y con validación de datos.**

![Java 21](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot 3.5.12](https://img.shields.io/badge/Spring_Boot-3.5.12-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

## Características

- **Gestión de productos:** listado, creación, actualización y eliminación mediante endpoints REST.
- **Arquitectura en capas:** controladores HTTP, lógica de servicio, repositorio de datos y entidad de dominio.
- **Persistencia en PostgreSQL** con Spring Data JPA.
- **Validación de entradas:** nombre y descripción obligatorios; precio obligatorio y mayor que cero.
- **Respuestas HTTP explícitas:** `404 Not Found` al actualizar o eliminar un producto inexistente y `204 No Content` tras una eliminación correcta.
- **CORS configurable** para integrar clientes frontend con la API.
- **Configuración por variables de entorno** para la conexión a la base de datos, el puerto y los orígenes permitidos.

## Tecnologías

| Tecnología | Uso en el proyecto |
| --- | --- |
| Java 21 | Lenguaje del backend |
| Spring Boot 3.5.12 | Configuración y ejecución de la aplicación |
| Spring Web | Controladores REST y respuestas HTTP |
| Spring Data JPA | Acceso a datos y persistencia |
| PostgreSQL | Base de datos relacional |
| Jakarta Validation | Validación de los datos recibidos |
| Lombok | Reducción de código repetitivo en la entidad |
| Maven Wrapper | Gestión de dependencias y ejecución del proyecto |

## Estructura de carpetas

```text
products-backend/
├── .mvn/                         # Configuración del Maven Wrapper
├── src/
│   ├── main/
│   │   ├── java/com/kevin/products_backend/
│   │   │   ├── config/           # Configuración CORS
│   │   │   ├── controller/       # Endpoints HTTP
│   │   │   ├── entity/           # Entidad Product y validaciones
│   │   │   ├── repository/       # Acceso a datos
│   │   │   ├── service/          # Lógica de gestión de productos
│   │   │   └── ProductsBackendApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/java/com/kevin/products_backend/
├── Dockerfile
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Endpoints

| Método | Ruta | Descripción | Respuesta correcta |
| --- | --- | --- | --- |
| `GET` | `/` | Mensaje de servidor activo | `200 OK` |
| `GET` | `/api/products` | Listar productos | `200 OK` |
| `POST` | `/api/products` | Crear un producto | `200 OK` |
| `PUT` | `/api/products/{id}` | Actualizar un producto existente | `200 OK` |
| `DELETE` | `/api/products/{id}` | Eliminar un producto existente | `204 No Content` |

Las operaciones de creación y actualización reciben un cuerpo JSON con los campos `name`, `description` y `price`:

```json
{
  "name": "Teclado mecánico",
  "description": "Teclado compacto para escritorio",
  "price": 59.9
}
```

El identificador se genera al crear el producto. Para actualizarlo o eliminarlo se utiliza el `id` de la ruta. Si no existe, la API responde con `404 Not Found`.

## Cómo ejecutar

### 1. Requisitos

- JDK 21 instalado.
- PostgreSQL en ejecución y una base de datos creada.
- Una copia local del repositorio.

El repositorio incluye Maven Wrapper; no es necesario instalar Maven por separado.

### 2. Configurar el entorno

Antes de iniciar la aplicación, configura estas variables de entorno para tu base de datos:

- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`

Configura también `FRONTEND_URL` si necesitas ajustar los orígenes permitidos por CORS. La variable `PORT` permite cambiar el puerto; si no se define, se utiliza `8080`.

> Mantén las credenciales fuera del repositorio. La configuración de persistencia utiliza `spring.jpa.hibernate.ddl-auto=update`; revisa esta estrategia antes de utilizarla en producción.

### 3. Iniciar la API

Desde la carpeta raíz del proyecto:

```bash
./mvnw spring-boot:run
```

En Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Con el puerto predeterminado, puedes consultar el listado de productos en:

**http://localhost:8080/api/products**

## Autor

**Kevin Royo**

[GitHub](https://github.com/Keviin010) · [LinkedIn](https://www.linkedin.com/in/kevin-royo-09a427216/) · [Portafolio](https://keviin010.github.io/)
