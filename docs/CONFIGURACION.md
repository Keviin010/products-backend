# Configuración local

Esta guía describe las variables de entorno de conexión a PostgreSQL. No contiene credenciales ni valores reales.

## Variables de entorno

| Variable | Descripción |
| --- | --- |
| `DB_URL` | Dirección de conexión JDBC de PostgreSQL, incluyendo servidor, puerto y nombre de la base de datos. |
| `DB_USERNAME` | Usuario de PostgreSQL autorizado para acceder a la base de datos de la aplicación. |
| `DB_PASSWORD` | Contraseña privada del usuario de base de datos. Debe mantenerse fuera del repositorio. |

## Preparación

1. Crea una base de datos de desarrollo independiente de producción.
2. Define las tres variables en el entorno del proceso que ejecutará la aplicación, desde tu terminal o la configuración de ejecución del IDE.
3. Revisa que src/main/resources/application.properties utilice las variables anteriores para la conexión.
4. Ejecuta `mvn spring-boot:run` y comprueba los registros de arranque.

Spring Boot no carga automáticamente un archivo .env. Si lo utilizas, tu terminal, IDE o herramienta de ejecución debe exportar sus valores antes de iniciar la aplicación.

## Configuración privada alternativa

Puedes mantener ajustes exclusivos de tu equipo en application-local.properties dentro de los recursos y activar el perfil local mediante `SPRING_PROFILES_ACTIVE=local`. Este archivo, .env y los archivos con extensión .env están ignorados por Git. Ignorar un archivo no elimina secretos que ya estén en el historial.

## Pruebas y compilación

- `mvn test`: requiere PostgreSQL disponible para la prueba de contexto de Spring Boot.
- `mvn -B package -DskipTests`: empaqueta sin ejecutar las pruebas; no valida la conexión ni el comportamiento de la API.

## Diagnóstico

Si falla la conexión, comprueba el estado de PostgreSQL, la base de datos, el puerto, los permisos del usuario y que las variables lleguen al proceso Java. No compartas contraseñas ni registros que las contengan.
