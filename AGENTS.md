# AGENTS.md

## Proposito
Este repositorio implementa la libreria compartida `plazoleta-common-lib`. Su objetivo es centralizar componentes reutilizables para todos los microservicios del reto plazoleta y evitar duplicacion de implementacion.

## Responsabilidades
- compartir seguridad JWT
- compartir formato de errores HTTP
- compartir excepciones reutilizables
- compartir constantes comunes
- compartir trazabilidad y logging comun
- ser publicada localmente con `publishToMavenLocal`

## Reglas obligatorias
- Antes de modificar codigo o ejecutar comandos, explicar en espanol que se hara.
- Preguntar al usuario antes de pasar al siguiente paso.
- No avanzar hasta que el usuario pruebe lo anterior.
- Todo el codigo debe quedar en ingles.
- Todos los logs deben quedar en ingles.
- Los JavaDoc de clases deben quedar en espanol con formato `/** */`.
- Usar Lombok donde reduzca boilerplate sin ocultar logica importante.
- No crear clases o utilidades no aprobadas si la necesidad no esta clara.
- Mantener el proyecto limpio de hallazgos de SonarLint antes de cerrar cada paso.
- Mientras no exista SonarQube o SonarCloud configurado, validar calidad con criterio equivalente a SonarLint mediante build, test, cobertura y revisión estática local.
- No dejar archivos `package-info.java` si generan alertas o ruido en las herramientas de calidad.

## Alcance
Esta libreria si puede depender de Spring donde sea necesario para seguridad y manejo global de excepciones compartidas.

Esta libreria puede contener:
- componentes reutilizables para validacion de JWT
- configuracion base de seguridad compartida
- contratos y utilidades comunes de errores
- filtros y soporte comun de trazabilidad
- propiedades reutilizables

Esta libreria no debe:
- emitir JWT
- contener entidades de dominio de microservicios
- contener DTO HTTP de negocio
- contener repositories especificos
- contener use cases especificos

## Componentes esperados
- `security/`
  - `JwtAuthenticationFilter`
  - `JwtTokenValidator`
  - `JwtClaimsExtractor`
  - `BaseSecurityConfig`
- `exception/`
  - `BusinessException`
  - `BadRequestException`
  - `ResourceNotFoundException`
  - `UnauthorizedException`
  - `ForbiddenException`
  - `ConflictException`
  - `ExternalServiceException`
  - `InvalidTokenException`
  - `TokenExpiredException`
- `error/`
  - `ErrorResponse`
  - `ErrorCode`
  - contratos compartidos de error
- `constants/`
  - `SecurityConstants`
  - `ApiConstants`
- `logging/`
  - `TraceIdFilter`
  - `logging helpers`
  - soporte para `traceId` y `requestId`
- `properties/`
  - propiedades compartidas si son necesarias

## Forma de trabajo
1. proponer el componente a crear
2. esperar aprobacion
3. implementar
4. indicar como publicar en Maven local
5. explicar como consumirlo desde un microservicio
6. esperar validacion antes de continuar

## Validacion obligatoria
Antes de cerrar un paso:
- listar archivos modificados
- entregar comandos:
  - `./gradlew clean build`
  - `./gradlew test`
  - `./gradlew publishToMavenLocal`
- entregar comando de coverage cuando JaCoCo quede configurado
- ejecutar y revisar `./gradlew jacocoTestReport` o `./gradlew test jacocoTestReport` en cambios relevantes
- entregar la ruta del reporte HTML de JaCoCo
- no cerrar un paso si la cobertura cae frente al ultimo estado validado sin aprobacion explicita del usuario
- explicar donde validar el artefacto publicado
- revisar y corregir hallazgos de SonarLint o, si no hay CLI disponible, dejar el codigo limpio usando build, test y revision estatica equivalente

## Consumo esperado
Los demas microservicios deben consumir esta libreria desde `mavenLocal()` y reutilizar exactamente la misma implementacion compartida de seguridad, errores y trazabilidad, sin duplicar clases equivalentes en cada repositorio.
