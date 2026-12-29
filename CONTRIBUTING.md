# Guía de contribución

Gracias por ayudar a mejorar Products Backend. Mantén cada propuesta pequeña, explicable y centrada en un objetivo.

## Preparación

1. Revisa el README y la configuración local.
2. Usa Java 21, Maven y una instancia de PostgreSQL de desarrollo.
3. Actualiza tu copia de main antes de crear una rama.

## Nombres de ramas

Usa un prefijo y una descripción corta en minúsculas separada por guiones:

- `feature/`: nuevas funcionalidades, por ejemplo `feature/busqueda-productos`.
- `fix/`: correcciones, por ejemplo `fix/validacion-producto`.
- `docs/`: documentación, por ejemplo `docs/guia-local`.
- `ci/`: integración continua, por ejemplo `ci/compilacion-java`.
- `chore/`: mantenimiento, por ejemplo `chore/limpieza-configuracion`.

## Commits convencionales

Formato recomendado: `tipo(alcance opcional): descripción breve`.

Tipos habituales: `feat`, `fix`, `docs`, `test`, `refactor`, `ci` y `chore`.
Ejemplos: `feat(products): añadir búsqueda` y `docs: aclarar requisitos`.
Explica los cambios incompatibles en la descripción de la pull request y marca el tipo con `!` cuando corresponda.

## Comprobaciones antes de proponer cambios

- Ejecuta `mvn -B package -DskipTests` para comprobar el empaquetado.
- Ejecuta `mvn test` con PostgreSQL configurado para validar las pruebas de contexto.
- Añade o adapta pruebas si cambia el comportamiento.
- Revisa que no se publiquen contraseñas, archivos de entorno ni datos personales.
- Actualiza la documentación si cambian los endpoints o la configuración.

## Pull requests

Abre una pull request hacia main y completa la plantilla: objetivo, cambios, comprobaciones y riesgos. Indica con honestidad las pruebas no ejecutadas y el motivo. Resuelve los comentarios y conflictos antes de integrar.

## Incidencias

Usa la plantilla de errores para fallos reproducibles y la de mejoras para nuevas propuestas. Comparte únicamente registros depurados y datos de prueba.
