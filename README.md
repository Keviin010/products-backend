# Products Backend

API REST para gestionar un catálogo de productos mediante operaciones de creación, consulta, actualización y eliminación.

## Tecnologías

- Java 21
- Spring Boot 3.5.12
- Maven
- PostgreSQL

## Requisitos

- JDK 21 y Maven instalados.
- Una instancia de PostgreSQL disponible y una base de datos creada.
- Credenciales de base de datos configuradas en el entorno local.

## Cómo ejecutar

1. Obtén una copia del repositorio y entra en su directorio.
2. Revisa la configuración de conexión en src/main/resources/application.properties.
3. Configura la conexión a tu instancia de PostgreSQL sin publicar contraseñas.
4. Ejecuta `mvn spring-boot:run`.

Para compilar el proyecto: `mvn -B package -DskipTests`.
Para ejecutar las pruebas: `mvn test`. La prueba de contexto de Spring Boot requiere PostgreSQL disponible y correctamente configurado. Omitir las pruebas al compilar no verifica el comportamiento de la aplicación.

## Endpoints

| Método | Ruta | Operación |
| --- | --- | --- |
| GET | /api/products | Consultar productos |
| POST | /api/products | Crear un producto |
| PUT | /api/products/{id} | Actualizar un producto |
| DELETE | /api/products/{id} | Eliminar un producto |

Los cuerpos y campos aceptados deben consultarse en los modelos y controladores del proyecto.

## Estructura

- `src/main/java`: código de la aplicación y componentes de la API.
- `src/main/resources`: configuración y recursos.
- `src/test/java`: pruebas automatizadas.
- `pom.xml`: dependencias y configuración de Maven.

## Desarrollo responsable

Trabaja en ramas pequeñas y abre una pull request con el objetivo, los cambios y las comprobaciones realizadas. No publiques credenciales ni archivos de configuración privados.
