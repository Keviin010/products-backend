# products-backend

API REST de gestión de productos (CRUD) hecha con Spring Boot y PostgreSQL.

![Java](https://img.shields.io/badge/Java-21-%23ED8B00.svg?style=flat&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-%236DB33F.svg?style=flat&logo=spring&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=flat&logo=postgresql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat&logo=Apache%20Maven&logoColor=white)
![Lombok](https://img.shields.io/badge/Lombok-EC1C24?style=flat)

Frontend: [react-products](https://github.com/Keviin010/react-products) (React, Vite y Bootstrap).

## Qué hace

- Lista, crea, edita y elimina productos.
- Valida los datos: el nombre y la descripción no pueden ir vacíos y el precio debe ser mayor que cero.
- Responde 404 si intentas editar o borrar un producto que no existe.

## Tecnologías

Java 21, Spring Boot 3.5, Spring Data JPA, Bean Validation, PostgreSQL, Lombok y Maven.

## Rutas

| Método | Ruta | Descripción |
| --- | --- | --- |
| GET | `/` | Muestra que el servidor está activo |
| GET | `/api/products` | Lista todos los productos |
| POST | `/api/products` | Crea un producto |
| PUT | `/api/products/{id}` | Actualiza un producto |
| DELETE | `/api/products/{id}` | Elimina un producto |

Cuerpo de ejemplo para crear o actualizar:

```json
{
  "name": "Teclado",
  "description": "Teclado mecánico",
  "price": 150000
}
```

## Cómo ejecutarlo en tu computador

1. Ten PostgreSQL corriendo en `localhost:5432` y crea la base de datos:

```sql
CREATE DATABASE products_db;
```

2. Ejecuta el backend:

```bash
./mvnw spring-boot:run
```

El servidor queda en `http://localhost:8080`. Si tu usuario o contraseña de PostgreSQL no son `postgres`, define `SPRING_DATASOURCE_USERNAME` y `SPRING_DATASOURCE_PASSWORD` antes de ejecutarlo.

3. Pruebas (no necesitan base de datos):

```bash
./mvnw test -Dtest="ProductServiceTests,ProductControllerTests"
```

## Variables de entorno

| Variable | Para qué sirve | Valor por defecto |
| --- | --- | --- |
| `SPRING_DATASOURCE_URL` | Dirección de la base de datos, empieza con `jdbc:postgresql://` | `jdbc:postgresql://localhost:5432/products_db` |
| `SPRING_DATASOURCE_USERNAME` | Usuario de la base de datos | `postgres` |
| `SPRING_DATASOURCE_PASSWORD` | Contraseña de la base de datos | `postgres` |
| `FRONTEND_URL` | Direcciones del frontend permitidas, separadas por coma | `http://localhost:5173` y `https://*.vercel.app` |
| `PORT` | Puerto del servidor, lo define el hosting | `8080` |

## Despliegue en Render

1. Crea una base de datos PostgreSQL gratuita (por ejemplo en Neon) y copia el host, el nombre de la base, el usuario y la contraseña.
2. Arma la dirección así y agrega `?sslmode=require` al final si el proveedor lo exige:

```
jdbc:postgresql://HOST/NOMBRE_BASE?sslmode=require
```

3. En Render crea un Web Service con este repositorio. Render detecta el `Dockerfile` y lo construye. Elige el plan Free.
4. En Environment agrega `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME` y `SPRING_DATASOURCE_PASSWORD`.
5. Cuando termine el despliegue, abre la dirección del servicio. Debe responder `Products API: servidor activo`.

En el plan gratuito Render apaga el servicio tras 15 minutos sin visitas y tarda cerca de un minuto en despertar.

## Autor

Kevin Royo, [@Keviin010](https://github.com/Keviin010) · [LinkedIn](https://www.linkedin.com/in/kevin-royo-09a427216/)
