# Arquitectura de TaskFlow

TaskFlow es una API REST construida con Spring Boot. El código de la aplicación vive bajo
`src/main/java/com/taskflow/` y se organiza por responsabilidades: HTTP, casos de uso, dominio,
persistencia y seguridad. La regla general es que los controladores reciben y devuelven DTOs; las
entidades del dominio no forman parte del contrato HTTP.

## Capas y paquetes

- `controller`: adaptadores HTTP. `TaskController` y `ProjectController` convierten rutas, parámetros
  y cuerpos JSON en llamadas a servicios; `AuthController` expone registro y login.
- `dto` y `dto.auth`: contratos de entrada y salida. Por ejemplo, `TaskRequest` valida la forma de
  una petición y `TaskResponse` representa la respuesta. Los DTOs son records y evitan exponer
  directamente entidades.
- `service`: casos de uso y coordinación. `TaskService` opera sobre tareas; `ProjectService` resuelve
  operaciones de proyectos y tareas asociadas; `AuthService` maneja registro e inicio de sesión.
- `model`: entidades y tipos de dominio, como `Task`, `Project`, `User`, `TaskStatus`, `Priority` y
  `Role`. Las entidades también mapean las tablas JPA.
- `repository`: interfaces Spring Data JPA, como `TaskRepository`, `ProjectRepository` y
  `UserRepository`. Spring genera sus implementaciones en tiempo de ejecución.
- `mapper`: conversión manual entre DTOs y dominio. `TaskMapper` concentra el mapeo de tareas y
  llama a la fábrica del dominio para crear una tarea.
- `security` y `config`: autenticación JWT y configuración de la aplicación. `JwtService` crea y
  valida tokens; `JwtAuthenticationFilter` los procesa por petición; `SecurityConfig` declara la
  cadena de filtros y las reglas de acceso.
- `exception` y `advice`: excepciones de aplicación y su traducción a respuestas HTTP. Por ejemplo,
  `GlobalExceptionHandler` convierte errores conocidos en cuerpos `ErrorResponse` uniformes.

El punto de arranque es `TaskflowApiApplication`. La configuración de seguridad está en
`src/main/java/com/taskflow/config/SecurityConfig.java`; el manejo HTTP global de errores, en
`src/main/java/com/taskflow/advice/GlobalExceptionHandler.java`.

## Recorrido de `POST /projects/{projectId}/tasks`

1. Spring Security procesa la petición antes de MVC. La ruta requiere autenticación. Si el encabezado
   `Authorization` contiene `Bearer <token>`, `JwtAuthenticationFilter` pide a `JwtService` validar
   su firma y vigencia, carga al usuario mediante `JpaUserDetailsService` y deja su autenticación en
   el `SecurityContext`.
2. `TaskController.createTask` recibe `projectId` de la ruta y el JSON como `TaskRequest`. `@Valid`
   activa Bean Validation para las restricciones de forma, como título no vacío y longitud de 3 a
   120 caracteres, y prioridad obligatoria.
3. Antes de crear, el controlador consulta `ProjectService.buscarPorId(projectId)`. Si no existe,
   lanza `ProjectNotFoundException`, que `GlobalExceptionHandler` convierte en 404.
4. El controlador llama a `TaskService.crear(request, projectId)`. El servicio delega la conversión
   en `TaskMapper.aEntidadNueva`; el mapper invoca `Task.crear` con los datos del DTO y el ID de
   proyecto de la ruta. El cliente no puede enviar ni elegir `id`, `status` o `projectId` en
   `TaskRequest`.
5. `Task.crear` aplica las reglas de creación: fija `status` en `TODO`, deja el ID sin asignar y
   rechaza una fecha límite anterior al día actual. El constructor de `Task` también protege
   invariantes como el título y la presencia de proyecto. Si una regla lanza
   `TaskValidationException`, el advice responde 400.
6. `TaskService` entrega la entidad a `TaskRepository.save`. La interfaz extiende `JpaRepository`;
   Spring Data JPA/Hibernate persiste la entidad `Task` en la tabla `tasks` y la base de datos asigna
   el ID. `Task.projectId` mapea la columna `project_id`.
7. El controlador construye `Location` con la ruta de lectura `/tasks/{id}` y devuelve 201 con el
   cuerpo generado por `TaskMapper.aResponse`, que convierte la entidad a `TaskResponse`.

El código principal de este recorrido está en `src/main/java/com/taskflow/controller/TaskController.java`,
`src/main/java/com/taskflow/service/TaskService.java`,
`src/main/java/com/taskflow/mapper/TaskMapper.java`,
`src/main/java/com/taskflow/model/Task.java`,
`src/main/java/com/taskflow/repository/TaskRepository.java` y
`src/main/java/com/taskflow/dto/TaskRequest.java`.

## Reglas de negocio

Las reglas que dependen del estado y los datos de una tarea viven en `Task`, no en el controlador.
`Task.crear` representa la creación de negocio y valida la fecha; `Task.setStatus` impide pasar a
`DONE` si no hay responsable; `Task.estaVencida` calcula si una tarea está vencida. El constructor
de rehidratación permite reconstruir tareas ya existentes aunque su fecha haya pasado.

`TaskService` coordina esas operaciones y la persistencia, y traduce `TaskValidationException` a
`TaskStateException` al cambiar estados; `GlobalExceptionHandler` asigna 422 a esa transición
inválida y 400 a errores de creación o validación. La existencia del proyecto antes de crear una
tarea se comprueba en `TaskController`, con ayuda de `ProjectService`.

## Seguridad con JWT

`SecurityConfig` configura sesiones sin estado (`STATELESS`), incorpora
`JwtAuthenticationFilter` antes del filtro de autenticación de usuario y permite sin token las rutas
de autenticación, documentación, `/info`, consola H2 y archivos de la interfaz. Las demás rutas
requieren autenticación. El borrado de proyecto añade una autorización específica: el propietario
o un usuario con rol `ADMIN`, evaluada mediante `@PreAuthorize` y `ProjectSecurity`.

El login público entra por `AuthController` y `AuthService`: `AuthenticationManager` comprueba las
credenciales contra los usuarios cargados por `JpaUserDetailsService`, que obtiene el rol desde la
base de datos y expone la contraseña BCrypt almacenada. Si son válidas, `JwtService` emite el token
firmado, con username como sujeto y una fecha de expiración. En peticiones posteriores, el filtro
valida el token y carga de nuevo los datos y authorities del usuario desde la base de datos; la
autorización usa esas authorities. Un token inválido o expirado produce 401 desde el filtro; un
usuario autenticado sin permiso recibe 403.

## Organización de los tests

Los tests están bajo `src/test/java/com/taskflow/` y se agrupan por nivel:

- `unit`: pruebas rápidas sin contexto Spring. `TaskValidationTest`, en
  `src/test/java/com/taskflow/unit/TaskValidationTest.java`, prueba reglas del dominio;
  `TaskServiceTest`, en `src/test/java/com/taskflow/unit/TaskServiceTest.java`, usa Mockito para
  aislar el servicio y verificar sus interacciones.
- `slice`: pruebas de una capa. `TaskControllerTest`, en
  `src/test/java/com/taskflow/slice/TaskControllerTest.java`, usa `@WebMvcTest` y `MockMvc` para
  HTTP, validación y respuestas del advice, con servicios simulados. `TaskRepositoryTest`, en
  `src/test/java/com/taskflow/slice/TaskRepositoryTest.java`, usa `@DataJpaTest` y H2 en memoria
  para consultas y mapeo JPA.
- `integration`: pruebas con el contexto completo, seguridad y perfil `test`. `SecurityRulesTest`,
  en `src/test/java/com/taskflow/integration/SecurityRulesTest.java`, verifica el filtro con JWT
  reales; `FlujoCompletoE2ETest`, en
  `src/test/java/com/taskflow/integration/FlujoCompletoE2ETest.java`, recorre registro, login,
  creación y consultas a través de HTTP.
- `TaskRepositoryPostgresIT`, en
  `src/test/java/com/taskflow/integration/TaskRepositoryPostgresIT.java`, prueba el repositorio
  contra PostgreSQL con Testcontainers; requiere Docker y se incluye al activar
  `-Ddocker.tests=true`.

La suite habitual se ejecuta con `mvn -q test`. Las pruebas de slice de JPA usan H2, mientras que la
prueba `*IT` de PostgreSQL es optativa porque depende de Docker. La organización refleja la
estrategia: probar reglas y capas de forma aislada y reservar el contexto completo para validar los
flujos que las conectan.
La fecha límite se valida en `Task.crear`, en `src/main/java/com/taskflow/model/Task.java`.
