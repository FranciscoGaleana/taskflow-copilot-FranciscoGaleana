# Copilot CLI Session

> [!NOTE]
> - **Session ID:** `821713b2-5576-41a7-a334-2b060fe7f384`  
> - **Started:** 8/12/2026, 5:16:40 p.m.  
> - **Duration:** 48s  
> - **Exported:** 8/12/2026, 5:17:29 p.m.  

---

<sub>2s</sub>

### User

Lee specs/summary.md, la sección Casos sin test de evidencia/dia4/revision.md y los tests de GET /projects/{id}/summary. Escribe los tests que falten y corre mvn -q test.

---

<sub>5s</sub>

### `view`

**view the file at C:\\Users\\franc\\taskflow-copilot-FranciscoGaleana\\specs\\summary.md.**

`C:\Users\franc\taskflow-copilot-FranciscoGaleana\specs\summary.md`

<details>
<summary>53 lines</summary>

````
## Qué se pide

Un endpoint nuevo, `GET /projects/{id}/summary`, que resume un proyecto: **cuántas tareas tiene en
cada estado y cuántas están vencidas**. Sirve para pintar un tablero sin descargar todas las tareas del
proyecto. Pide el token de `POST /auth/login`, como todo lo que no es público.

## Respuesta 200

```json
{
  "projectId": 2,
  "projectName": "App Móvil",
  "totalTasks": 4,
  "byStatus": { "TODO": 1, "IN_PROGRESS": 2, "DONE": 1 },
  "overdue": 1
}
```

| Campo | Tipo | Qué es |
|---|---|---|
| `projectId` | número | el `id` del proyecto pedido |
| `projectName` | texto | el `name` del proyecto |
| `totalTasks` | número | cuántas tareas tiene el proyecto |
| `byStatus` | objeto | una clave por cada valor de `TaskStatus` (`TODO`, `IN_PROGRESS`, `DONE`), **siempre las tres**, aunque valgan 0 |
| `overdue` | número | cuántas tareas del proyecto cumplen `Task.estaVencida()` |

## Reglas

1. **Vencida** es exactamente lo que ya dice `Task.estaVencida()`: tiene fecha límite, la fecha ya pasó y
   el estado no es `DONE`. Se reutiliza ese método; no se reescribe la regla en el servicio.
2. Un proyecto **sin tareas** responde 200 con `totalTasks` 0, las tres claves de `byStatus` en 0 y `overdue` 0.
3. Un proyecto **que no existe** responde **404** con el `ErrorResponse` uniforme de siempre
   (`ProjectNotFoundException`, igual que `GET /projects/{id}`).
4. **Sin token** responde **401**, como todo lo que no es público.
5. Cualquier usuario autenticado puede pedir el resumen de cualquier proyecto (igual que `GET /projects/{id}/tasks`).

## Resultado esperado con la semilla del perfil `h2`

| Petición | `totalTasks` | `byStatus` | `overdue` |
|---|---|---|---|
| `GET /projects/1/summary` | 5 | `TODO` 3 · `IN_PROGRESS` 1 · `DONE` 1 | 0 (la tarea 2 tiene fecha pasada, pero está `DONE`) |
| `GET /projects/2/summary` | 4 | `TODO` 1 · `IN_PROGRESS` 2 · `DONE` 1 | 1 (la tarea 7) |
| `GET /projects/3/summary` | 0 | `TODO` 0 · `IN_PROGRESS` 0 · `DONE` 0 | 0 |
| `GET /projects/99/summary` | — | — | 404 |

Si antes de probar creaste tareas en un proyecto (por la UI o con el servidor MCP), `totalTasks` y
`TODO` de ese proyecto suben en la misma cantidad. Al reiniciar la app con el perfil `h2` vuelven a
ser los de la tabla.

## Cómo se construye (convenciones de TaskFlow)

- DTO de salida: un `record` en `com.taskflow.dto`, `ProjectSummaryResponse`.
- La lógica de conteo va en el servicio (`ProjectService`), no en el controller.
- El controller solo traduce HTTP: busca el proyecto (404 si no existe) y delega.
- Tests:
  - **unit** del servicio con Mockito: un proyecto con tareas en los tres estados y una vencida; un proyecto sin tareas.
  - **slice** `@WebMvcTest` del controller: 200 con el JSON de arriba y 404 con un proyecto inexistente.
- `mvn -q test` en verde al terminar, sin modificar tests existentes.

## Criterios de aceptación

- [ ] `GET /projects/2/summary` con el token de `ana` devuelve el JSON del ejemplo.
- [ ] `GET /projects/3/summary` devuelve ceros en los cinco números.
- [ ] `GET /projects/99/summary` devuelve 404.
- [ ] `mvn -q test` en verde: los tests de antes más los nuevos.


[cost: 0% used · $0.30 left]
````

</details>


---

<sub>5s</sub>

### `view`

**view the file at C:\\Users\\franc\\taskflow-copilot-FranciscoGaleana\\evidencia\\dia4\\revision.md.**

`C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md`

```
File too large to read at once (77.2 KB). Consider using the rg tool to search within the file, or view with view_range to read specific sections.

[cost: 0% used · $0.30 left]
```


---

<sub>5s</sub>

### `glob`

**src/test/java/\*\*/\*Project\*Summary\***

`"src/test/java/**/*Project*Summary*"`

```
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java

[cost: 0% used · $0.30 left]
```


---

<sub>5s</sub>

### `rg`

**summary|Summary|resumen|Resumen**

`"summary|Summary|resumen|Resumen" (src\test\java)`

```
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java

[cost: 0% used · $0.30 left]
```


---

<sub>7s</sub>

### `rg`

**Casos sin test**

`"Casos sin test" (evidencia\dia4\revision.md)`

<details>
<summary>13 matches</summary>

```
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md-1914-
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md-1915-| # | Gravedad | Archivo:línea | Punto de la checklist | Qué pasa | Qué harías |
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md-1916-|---|---|---|---|---|---|
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md-1917-| 1 | Sugerencia | `src/test/java/com/taskflow/integration/SecurityRulesTest.java:57` | Tests que prueban algo | El test parametrizado de rutas protegidas no incluye `/projects/2/summary`; el slice nuevo desactiva los filtros (`ProjectSummaryControllerTest.java:25`). No se verifica para esta ruta el 401 sin token ni que un usuario autenticado que no sea dueño reciba 200. | Añadir la ruta al test de 401 y cubrir el acceso autenticado de un usuario no dueño. |
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md-1918-
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md:1919:**Casos sin test:** 401 sin token para el resumen; acceso por un usuario autenticado no dueño; resultados de los proyectos 1, 2 y 3 con la semilla `h2`. Los tests nuevos sí cubren los casos unitarios y de slice que pide la especificación. El endpoint, los conteos, la regla `Task.estaVencida()`, el 404 y las convenciones revisadas concuerdan con lo especificado.
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md-1920-
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md-1921-Veredicto: APROBADO
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md-1922-
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md-1923----
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md-1924-
C:\Users\franc\taskflow-copilot-FranciscoGaleana\evidencia\dia4\revision.md-1925-<sub>Generated by [GitHub Copilot CLI](https://github.com/features/copilot/cli)</sub>

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>7s</sub>

### `view`

**view the file at C:\\Users\\franc\\taskflow-copilot-FranciscoGaleana\\src\\test\\java\\com\\taskflow\\unit\\ProjectSummaryServiceTest.java.**

`C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java`

<details>
<summary>59 lines</summary>

```
package com.taskflow.unit;

import com.taskflow.dto.ProjectSummaryResponse;
import com.taskflow.exception.TaskValidationException;
import com.taskflow.model.Priority;
import com.taskflow.model.Project;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.repository.ProjectRepository;
import com.taskflow.repository.TaskRepository;
import com.taskflow.repository.UserRepository;
import com.taskflow.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjectSummaryServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ProjectService service;

    private final Project proyecto = new Project(2L, "App Móvil", "d", 1L, null);

    @Test
    void resumen_cuentaEstadosYVencidas() throws TaskValidationException {
        when(taskRepository.findByProjectId(2L)).thenReturn(List.of(
                tarea(1L, TaskStatus.TODO, LocalDate.now().minusDays(1)),
                tarea(2L, TaskStatus.IN_PROGRESS, null),
                tarea(3L, TaskStatus.IN_PROGRESS, null),
                tarea(4L, TaskStatus.DONE, LocalDate.now().minusDays(1))));

        assertEquals(new ProjectSummaryResponse(2L, "App Móvil", 4,
                Map.of(TaskStatus.TODO, 1L, TaskStatus.IN_PROGRESS, 2L, TaskStatus.DONE, 1L), 1),
                service.resumen(proyecto));
    }

    @Test
    void resumen_proyectoSinTareas_retornaTodosLosConteosEnCero() {
        when(taskRepository.findByProjectId(2L)).thenReturn(List.of());
        Map<TaskStatus, Long> porEstado = new EnumMap<>(TaskStatus.class);
        for (TaskStatus status : TaskStatus.values()) {
            porEstado.put(status, 0L);
        }

        assertEquals(new ProjectSummaryResponse(2L, "App Móvil", 0, porEstado, 0),
                service.resumen(proyecto));
    }

    private Task tarea(Long id, TaskStatus status, LocalDate dueDate) throws TaskValidationException {
        return new Task(id, "Tarea " + id, "d", status, Priority.MED, 2L, 1L, dueDate);
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>7s</sub>

### `view`

**view the file at C:\\Users\\franc\\taskflow-copilot-FranciscoGaleana\\src\\test\\java\\com\\taskflow\\slice\\ProjectSummaryControllerTest.java.**

`C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java`

<details>
<summary>54 lines</summary>

```
package com.taskflow.slice;

import com.taskflow.controller.ProjectController;
import com.taskflow.dto.ProjectSummaryResponse;
import com.taskflow.model.Project;
import com.taskflow.model.TaskStatus;
import com.taskflow.security.JwtAuthenticationFilter;
import com.taskflow.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProjectController.class)
@AutoConfigureMockMvc(addFilters = false)
class ProjectSummaryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProjectService projectService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Test
    void getResumen_proyectoExistente_devuelve200ConCadaCampo() throws Exception {
        when(projectService.buscarPorId(2L))
                .thenReturn(Optional.of(new Project(2L, "App Móvil", "d", 1L, null)));
        when(projectService.resumen(org.mockito.ArgumentMatchers.any(Project.class)))
                .thenReturn(new ProjectSummaryResponse(2L, "App Móvil", 4,
                        Map.of(TaskStatus.TODO, 1L, TaskStatus.IN_PROGRESS, 2L, TaskStatus.DONE, 1L), 1));

        mockMvc.perform(get("/projects/2/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projectId").value(2))
                .andExpect(jsonPath("$.projectName").value("App Móvil"))
                .andExpect(jsonPath("$.totalTasks").value(4))
                .andExpect(jsonPath("$.byStatus.TODO").value(1))
                .andExpect(jsonPath("$.byStatus.IN_PROGRESS").value(2))
                .andExpect(jsonPath("$.byStatus.DONE").value(1))
                .andExpect(jsonPath("$.overdue").value(1));
    }

    @Test
    void getResumen_proyectoInexistente_devuelve404() throws Exception {
        when(projectService.buscarPorId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/projects/99/summary"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>7s</sub>

### `rg`

**summary|Resumen|resumen**

`"summary|Resumen|resumen" (evidencia\dia4\revision.md)`

<details>
<summary>28 matches</summary>

````
[grep content: 430 matches across 1 file(s) under C:/Users/franc/taskflow-copilot-FranciscoGaleana/evidencia/dia4; delimited groups]

revision.md (430 match(es)):
  12- 
  13- ### User
  14- 
  15: Revisa evidencia/dia4/summary.diff contra la especificación specs/summary.md.
  16- 
  17- ---
  18- 
  20- 
  21- ### `view`
  22- 
  23: **view the file at C:\\Users\\franc\\taskflow-copilot-FranciscoGaleana\\evidencia\\dia4\\summary.diff.**
  24- 
  ... 406 more match(es) omitted in this file
  1879- 
  1880- ```
  1881- 
  1914- 
  1915- | # | Gravedad | Archivo:línea | Punto de la checklist | Qué pasa | Qué harías |
  1916- |---|---|---|---|---|---|
  1917: | 1 | Sugerencia | `src/test/java/com/taskflow/integration/SecurityRulesTest.java:57` | Tests que prueban algo | El test parametrizado de rutas protegidas no incluye `/projects/2/summary`; el slice nuevo desactiva los filtros (`ProjectSummaryControllerTest.java:25`). No se verifica para esta ruta el 401 sin token ni que un usuario autenticado que no sea dueño reciba 200. | Añadir la ruta al test de 401 y cubrir el acceso autenticado de un usuario no dueño. |
  1918- 
  1919: **Casos sin test:** 401 sin token para el resumen; acceso por un usuario autenticado no dueño; resultados de los proyectos 1, 2 y 3 con la semilla `h2`. Los tests nuevos sí cubren los casos unitarios y de slice que pide la especificación. El endpoint, los conteos, la regla `Task.estaVencida()`, el 404 y las convenciones revisadas concuerdan con lo especificado.
  1920- 
  1921- Veredicto: APROBADO
  1922- 

[cost: 1% used · $0.30 left]
````

</details>


---

<sub>10s</sub>

### `view`

**view the file at C:\\Users\\franc\\taskflow-copilot-FranciscoGaleana\\src\\test\\java\\com\\taskflow\\integration\\SecurityRulesTest.java.**

`C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\test\java\com\taskflow\integration\SecurityRulesTest.java`

<details>
<summary>95 lines</summary>

```
package com.taskflow.integration;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * SecurityRulesTest — INTEGRACIÓN: la seguridad se prueba DONDE VIVE (decisión de diseño: el
 * slice NO prueba seguridad — la prueba el contexto completo con token real). Patrón: TOKEN
 * REAL en el setup (login vía MockMvc contra los usuarios semilla) con el helper tokenDe. NO se usa
 * @WithMockUser porque brincaría el filtro JWT, justo la pieza que se quiere probar.
 *
 * Cierra la tabla 401 vs 403 con evidencia (sin token 401; con token 200; luis no-owner 403; owner/admin
 * 204), más un parametrizado de rutas protegidas sin token.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class SecurityRulesTest {

    @Autowired
    private MockMvc mockMvc;

    /** Helper: login real contra un usuario semilla; devuelve su JWT. */
    private String tokenDe(String username, String password) throws Exception {
        String body = """
                { "username": "%s", "password": "%s" }
                """.formatted(username, password);
        String json = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(json, "$.token");
    }

    /**
     * Rutas protegidas SIN token -> 401, en un solo parametrizado. Cada ruta
     * es un test independiente en el reporte; añadir una ruta protegida = añadir un string, no un método.
     */
    @ParameterizedTest(name = "GET {0} sin token → 401")
    @ValueSource(strings = {"/projects", "/tasks", "/projects/1/tasks"})
    void rutaProtegida_sinToken_devuelve401(String ruta) throws Exception {
        mockMvc.perform(get(ruta))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void getProjects_conTokenDeAna_devuelve200() throws Exception {
        String token = tokenDe("ana", "ana123");
        mockMvc.perform(get("/projects").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void deleteProject_comoLuisNoOwner_devuelve403() throws Exception {
        // luis (USER) no es owner del proyecto 1 (es de ana) ni ADMIN -> 403 (NO 401: la API sabe quién es).
        String token = tokenDe("luis", "luis123");
        mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    @Test
    void deleteProject_comoAnaOwner_devuelve204() throws Exception {
        String token = tokenDe("ana", "ana123");
        mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteProject_comoAdmin_devuelve204() throws Exception {
        String token = tokenDe("admin", "admin123");
        mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }

    /**
     * Token MANIPULADO: se altera un carácter de la firma. El parser lanza DENTRO del filtro
     * JWT; el try/catch del filtro responde 401 (no 500).
     */
    @Test
    void getProjects_conTokenManipulado_devuelve401() throws Exception {
        String token = tokenDe("ana", "ana123");
        String[] parts = token.split("\\.");
        char[] firma = parts[2].toCharArray();
        firma[0] = (firma[0] == 'A') ? 'B' : 'A';
        String manipulado = parts[0] + "." + parts[1] + "." + new String(firma);
        mockMvc.perform(get("/projects").header("Authorization", "Bearer " + manipulado))
                .andExpect(status().isUnauthorized());
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>10s</sub>

### `rg`

**@SpringBootTest|@ActiveProfiles|/auth/login|MockMvc**

`"@SpringBootTest|@ActiveProfiles|/auth/login|MockMvc" in **/*.java (src\test\java\com\taskflow)`

<details>
<summary>89 matches</summary>

```
[grep content: 79 matches across 8 file(s) under C:/Users/franc/taskflow-copilot-FranciscoGaleana/src/test/java/com/taskflow; delimited groups]

slice/ProjectControllerTest.java (9 match(es)):
  13: import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
  19: import org.springframework.test.web.servlet.MockMvc;
  29: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
  30: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
  31: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
  32: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
  33: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
  49: @AutoConfigureMockMvc(addFilters = false)
  53:     private MockMvc mockMvc;

slice/ProjectSummaryControllerTest.java (7 match(es)):
  11: import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
  14: import org.springframework.test.web.servlet.MockMvc;
  20: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
  21: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
  22: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
  25: @AutoConfigureMockMvc(addFilters = false)
  29:     private MockMvc mockMvc;

slice/TaskControllerTest.java (13 match(es)):
  18: import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
  22: import org.springframework.test.web.servlet.MockMvc;
  33: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
  34: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
  35: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
  36: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
  37: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
  38: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
  39: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
  42:  * TaskControllerTest — SLICE web. El CRUD no necesita un @SpringBootTest lento: le basta
  49:  *   3. @AutoConfigureMockMvc(addFilters = false) -> la seguridad NO se prueba en el slice: se prueba
  62: @AutoConfigureMockMvc(addFilters = false)
  66:     private MockMvc mockMvc;

integration/InfoControllerTest.java (10 match(es)):
  5: import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
  8: import org.springframework.test.web.servlet.MockMvc;
  10: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
  11: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
  12: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
  19:  * @SpringBootTest + MockMvc, perfil test (H2 en memoria). Se escribe PRIMERO, con la expectativa
  26: @SpringBootTest
  27: @AutoConfigureMockMvc
  28: @ActiveProfiles("test")
  32:     private MockMvc mockMvc;

integration/AuthControllerTest.java (12 match(es)):
  7: import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
  11: import org.springframework.test.web.servlet.MockMvc;
  16: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
  17: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
  18: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
  22:  * seguridad + JPA + advice reales; por eso VIVEN en integration/. @SpringBootTest + MockMvc, perfil
  25: @SpringBootTest
  26: @AutoConfigureMockMvc
  27: @ActiveProfiles("test")
  32:     private MockMvc mockMvc;
  83:         mockMvc.perform(post("/auth/login")
  96:         mockMvc.perform(post("/auth/login")

integration/SecurityRulesTest.java (12 match(es)):
  8: import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
  12: import org.springframework.test.web.servlet.MockMvc;
  15: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
  16: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
  17: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
  18: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
  23:  * REAL en el setup (login vía MockMvc contra los usuarios semilla) con el helper tokenDe. NO se usa
  29: @SpringBootTest
  30: @AutoConfigureMockMvc
  31: @ActiveProfiles("test")
  36:     private MockMvc mockMvc;
  43:         String json = mockMvc.perform(post("/auth/login")

integration/FlujoCompletoE2ETest.java (13 match(es)):
  6: import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
  10: import org.springframework.test.web.servlet.MockMvc;
  13: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
  14: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
  15: import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
  16: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
  17: import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
  20:  * FlujoCompletoE2ETest — el test de INTEGRACIÓN de verdad. @SpringBootTest levanta TODO el contexto
  28: @SpringBootTest
  29: @AutoConfigureMockMvc
  30: @ActiveProfiles("test")
  35:     private MockMvc mockMvc;
  55:         String loginJson = mockMvc.perform(post("/auth/login")

integration/TaskflowApiApplicationTests.java (3 match(es)):
  11:  * @ActiveProfiles("test"): H2 EN MEMORIA del perfil test — NO escribe en data/taskflow.mv.db.
  13: @SpringBootTest
  14: @ActiveProfiles("test")

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>10s</sub>

### `glob`

**src/test/resources/\*\*/\***

`"src/test/resources/**/*"`

```
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\test\resources\sql\escenario-tareas.sql

[cost: 1% used · $0.30 left]
```


---

<sub>10s</sub>

### `rg`

**class DataSeeder|@Profile|spring.datasource|SecurityFilterChain|hasRole|requestMatchers**

`"class DataSeeder|@Profile|spring.datasource|SecurityFilterChain|hasRole|requestMatchers" in **/*.java (src\main\java)`

<details>
<summary>14 matches</summary>

```
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\security\ProjectSecurity.java:13: *   @PreAuthorize("hasRole('ADMIN') or @projectSecurity.esOwner(#id, authentication.name)")
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\config\SecurityConfig.java:24:import org.springframework.security.web.SecurityFilterChain;
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\config\SecurityConfig.java:30: *   - la SecurityFilterChain por defecto -> nuestra chain con lambda DSL (moderna: el
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\config\SecurityConfig.java:50:     * La SecurityFilterChain. ORDEN de los matchers: de lo específico a lo general, y
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\config\SecurityConfig.java:55:    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\config\SecurityConfig.java:84:                        .requestMatchers(HttpMethod.GET,
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\config\SecurityConfig.java:87:                        .requestMatchers("/auth/**").permitAll()
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\config\SecurityConfig.java:92:                        .requestMatchers("/info").permitAll()
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\config\SecurityConfig.java:93:                        .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\config\SecurityConfig.java:94:                        .requestMatchers("/h2-console/**").permitAll()
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\config\DataSeeder.java:43:public class DataSeeder implements CommandLineRunner {
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\controller\ProjectController.java:139:    @PreAuthorize("hasRole('ADMIN') or @projectSecurity.esOwner(#id, authentication.name)")
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\service\JpaUserDetailsService.java:18: * hasRole/prefijo: hasRole("ADMIN") espera la authority ROLE_ADMIN. El builder

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>14s</sub>

### `view`

**view the file at C:\\Users\\franc\\taskflow-copilot-FranciscoGaleana\\src\\main\\java\\com\\taskflow\\config\\DataSeeder.java.**

`C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\config\DataSeeder.java`

<details>
<summary>117 lines</summary>

```
package com.taskflow.config;

import com.taskflow.exception.TaskValidationException;
import com.taskflow.model.Priority;
import com.taskflow.model.Project;
import com.taskflow.model.Role;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.model.User;
import com.taskflow.repository.ProjectRepository;
import com.taskflow.repository.TaskRepository;
import com.taskflow.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * DataSeeder — la semilla del proyecto. Escribe en la BD (H2 archivo en runtime) a través de los
 * repositorios JPA, condicionada a count()==0 (con ddl-auto=update los datos SOBREVIVEN al reinicio;
 * sembrar en cada arranque duplicaría todo).
 *
 * Los usuarios llevan passwordHash. Decisión de diseño:
 * sembrar con el PasswordEncoder INYECTADO (no data.sql con hashes a mano) — hashes siempre válidos y
 * el código DOCUMENTA los passwords de prueba. El mismo password produce hashes DISTINTOS cada vez
 * (salt) -> se verifica con matches(), jamás comparando strings.
 *
 * Usuarios semilla (los usan los tests y la colección de Postman):
 *   ana   / ana123   / USER  (id 1) — owner del proyecto 1
 *   luis  / luis123  / USER  (id 2) — owner del proyecto 2 (App Movil), NO del 1 -> por eso es el
 *                                    protagonista del 403: borrar el proyecto 1, que es de ana
 *   admin / admin123 / ADMIN (id 3) — puede borrar cualquier proyecto
 * El proyecto 1 tiene ownerId = ana (id 1), la base de la regla "solo owner o ADMIN borra el proyecto".
 *
 * IMPORTANTE al cambiar una entidad (p.ej. añadir a User una columna como password_hash): con ddl-auto=update, borra
 * data/*.mv.db y deja que este seeder resiembre — si no, la columna vieja no cuadra.
 *
 * IDs por orden de inserción en BD fresca: users ana(1)/luis(2)/admin(3); projects 1..3; tasks 1..9.
 * El ORDEN users -> projects -> tasks lo OBLIGA la FK task.project_id.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final PasswordEncoder passwordEncoder;   // para hashear los passwords semilla

    public DataSeeder(UserRepository userRepository, ProjectRepository projectRepository,
                      TaskRepository taskRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (taskRepository.count() > 0) {
            return;   // ya hay datos (arranque posterior con ddl-auto=update): no re-sembrar
        }
        try {
            sembrarUsuarios();
            sembrarProyectos();
            sembrarTareas();
        } catch (TaskValidationException e) {
            // La semilla es válida por construcción: si falla, es un error de programación, no de negocio.
            throw new IllegalStateException("La semilla inicial no pudo construirse: " + e.getMessage(), e);
        }
    }

    /**
     * 3 usuarios semilla con passwordHash (BCrypt vía el encoder inyectado): ana (id 1, USER, owner
     * del proyecto 1), luis (id 2, USER), admin (id 3, ADMIN). En H2 se ve la columna password_hash
     * con prefijo $2a$.
     */
    private void sembrarUsuarios() {
        userRepository.save(new User(null, "ana", passwordEncoder.encode("ana123"),
                "ana@taskflow.dev", Role.USER));      // -> id 1, owner del proyecto 1
        userRepository.save(new User(null, "luis", passwordEncoder.encode("luis123"),
                "luis@taskflow.dev", Role.USER));     // -> id 2, protagonista del 403
        userRepository.save(new User(null, "admin", passwordEncoder.encode("admin123"),
                "admin@taskflow.dev", Role.ADMIN));   // -> id 3, borra cualquier proyecto
    }

    /** 3 proyectos (ids 1..3). El proyecto 1 pertenece a ana (id 1); el 3 se queda SIN tareas. */
    private void sembrarProyectos() {
        projectRepository.save(new Project(null, "Plataforma TaskFlow",
                "El backend REST de TaskFlow", 1L, LocalDate.now().minusDays(30)));    // -> id 1, owner ana
        projectRepository.save(new Project(null, "App Móvil",
                "Cliente móvil que consume la API", 2L, LocalDate.now().minusDays(20))); // -> id 2, owner luis
        projectRepository.save(new Project(null, "Migración Legacy",
                "Aún sin tareas cargadas", 1L, LocalDate.now().minusDays(5)));           // -> id 3, sin tareas
    }

    /**
     * 9 tareas por el CONSTRUCTOR de rehidratación (id = null -> la BD lo asigna). El orden de
     * inserción fija los ids 1..9. Reparto: proyecto 1 = tareas 1..5; proyecto 2 = tareas 6..9;
     * proyecto 3 = 0. Fechas RELATIVAS a hoy. La tarea 7 es la única VENCIDA; la 6 es la única sin
     * responsable elegible para el 422; DONE = tareas 2 y 8.
     */
    private void sembrarTareas() throws TaskValidationException {
        // --- Proyecto 1: Plataforma TaskFlow (tareas 1..5) ---
        taskRepository.save(new Task(null, "Diseñar esquema de BD", "Tablas projects/tasks/users",
                TaskStatus.TODO, Priority.HIGH, 1L, 1L, LocalDate.now().plusDays(5)));           // id 1
        taskRepository.save(new Task(null, "Configurar Spring Boot", "Initializr + starter-web",
                TaskStatus.DONE, Priority.MED, 1L, 1L, LocalDate.now().minusDays(2)));           // id 2 (DONE)
        taskRepository.save(new Task(null, "Endpoint de login", "POST /auth/login con JWT",
                TaskStatus.IN_PROGRESS, Priority.HIGH, 1L, 2L, LocalDate.now().plusDays(3)));    // id 3
        taskRepository.save(new Task(null, "Escribir tests MockMvc", "Capa web con @SpringBootTest",
                TaskStatus.TODO, Priority.MED, 1L, null, LocalDate.now().plusDays(7)));          // id 4 (SIN assignee)
        taskRepository.save(new Task(null, "Optimizar consultas de la API", "Índices y paginación",
                TaskStatus.TODO, Priority.LOW, 1L, 1L, null));                                   // id 5

        // --- Proyecto 2: App Móvil (tareas 6..9) ---
        taskRepository.save(new Task(null, "Publicar en la tienda", "Alta en App Store / Play",
                TaskStatus.TODO, Priority.HIGH, 2L, null, LocalDate.now().plusDays(10)));        // id 6 (SIN assignee -> 422)
        taskRepository.save(new Task(null, "Corregir bug de fechas", "Zona horaria en el cliente",
                TaskStatus.IN_PROGRESS, Priority.LOW, 2L, 2L, LocalDate.now().minusDays(1)));    // id 7 (VENCIDA)
        taskRepository.save(new Task(null, "Integrar pasarela de pago", "Checkout con Stripe",
                TaskStatus.DONE, Priority.HIGH, 2L, 1L, LocalDate.now().minusDays(5)));          // id 8 (DONE)
        taskRepository.save(new Task(null, "Documentar la API con Swagger", "OpenAPI 3",
                TaskStatus.IN_PROGRESS, Priority.MED, 2L, 2L, null));                            // id 9
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>14s</sub>

### `glob`

**src/main/resources/\*\*/\***

`"src/main/resources/**/*"`

<details>
<summary>18 matches</summary>

```
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\help.html
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\register.html
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\projects.html
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\project.html
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\index.html
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\application-h2.yml
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\application-docker.yml
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\application-test.yml
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\application.yml
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\js\ui.js
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\js\register.js
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\css\styles.css
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\js\projects.js
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\js\project.js
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\js\login.js
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\js\config.js
C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\static\js\api.js

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>14s</sub>

### `view`

**view the file at C:\\Users\\franc\\taskflow-copilot-FranciscoGaleana\\src\\test\\java\\com\\taskflow\\integration\\FlujoCompletoE2ETest.java.**

`C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\test\java\com\taskflow\integration\FlujoCompletoE2ETest.java`

<details>
<summary>103 lines</summary>

```
package com.taskflow.integration;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * FlujoCompletoE2ETest — el test de INTEGRACIÓN de verdad. @SpringBootTest levanta TODO el contexto
 * (JPA, seguridad, seeder, advice) y automatiza PARA SIEMPRE el recorrido completo de un usuario:
 * un solo test-viaje que prueba seguridad + advice + JPA + dominio JUNTOS, UNA vez. Esto es lo que el
 * slice ya NO necesita repetir (cada capa se prueba donde es barata; el flujo entero, una vez).
 *
 * Disciplina que en CI es ley: el test CREA SUS PROPIOS DATOS (register de un usuario nuevo)
 * — no depende de la semilla. Corre sobre H2 en memoria (perfil test); @Transactional -> rollback.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class FlujoCompletoE2ETest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void viajeCompleto_registerLoginCrearCompletarYVerificar() throws Exception {
        // 1) REGISTER — usuario propio nuevo (nada de semilla). La respuesta trae su id -> será el assignee.
        String registerBody = """
                {
                  "username": "e2e_maria",
                  "email": "e2e_maria@taskflow.dev",
                  "password": "maria123"
                }
                """;
        String registerJson = mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerBody))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        int usuarioId = JsonPath.read(registerJson, "$.id");

        // 2) LOGIN — extraer el token del JSON.
        String loginJson = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "username": "e2e_maria", "password": "maria123" }
                                """))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        String token = JsonPath.read(loginJson, "$.token");
        String bearer = "Bearer " + token;

        // 3) CREAR PROYECTO (con Bearer) -> extraer su id.
        String proyectoJson = mockMvc.perform(post("/projects")
                        .header("Authorization", bearer)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "name": "Proyecto E2E", "description": "Viaje completo" }
                                """))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        int proyectoId = JsonPath.read(proyectoJson, "$.id");

        // 4) CREAR TAREA bajo el proyecto, asignada al usuario que devolvió register -> extraer su id.
        String tareaBody = """
                {
                  "title": "Preparar el release",
                  "description": "El primero end-to-end",
                  "priority": "HIGH",
                  "assigneeId": %d,
                  "dueDate": "2099-12-31"
                }
                """.formatted(usuarioId);
        String tareaJson = mockMvc.perform(post("/projects/" + proyectoId + "/tasks")
                        .header("Authorization", bearer)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(tareaBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("TODO"))
                .andReturn().getResponse().getContentAsString();
        int tareaId = JsonPath.read(tareaJson, "$.id");

        // 5) PATCH a DONE (con assignee presente, la regla lo permite).
        mockMvc.perform(patch("/tasks/" + tareaId + "/status")
                        .header("Authorization", bearer)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"status\": \"DONE\" }"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DONE"));

        // 6) VERIFICAR: las tareas del proyecto muestran la tarea en DONE.
        mockMvc.perform(get("/projects/" + proyectoId + "/tasks").header("Authorization", bearer))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].status").value("DONE"));

        // 7) Bonus barato: GET /tasks (ejercita listar() -> POR_URGENCIA) responde 200 con el token.
        mockMvc.perform(get("/tasks").header("Authorization", bearer))
                .andExpect(status().isOk());
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>14s</sub>

### `view`

**view the file at C:\\Users\\franc\\taskflow-copilot-FranciscoGaleana\\src\\main\\java\\com\\taskflow\\controller\\ProjectController.java.**

`C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\java\com\taskflow\controller\ProjectController.java (lines 1-200)`

<details>
<summary>134 lines</summary>

```
package com.taskflow.controller;

import com.taskflow.dto.ProjectRequest;
import com.taskflow.dto.ProjectResponse;
import com.taskflow.dto.ProjectSummaryResponse;
import com.taskflow.dto.TaskResponse;
import com.taskflow.exception.ProjectNotFoundException;
import com.taskflow.mapper.ProjectMapper;
import com.taskflow.mapper.TaskMapper;
import com.taskflow.model.Project;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * ProjectController — la puerta HTTP de los proyectos: CRUD completo, en DTOs
 * (ProjectRequest / ProjectResponse); las tareas de un proyecto salen como TaskResponse.
 *
 * Repetición deliberada del patrón de TaskController: mismos gestos (201 + Location, @Valid, 404 vía
 * orElseThrow -> advice). Con el lado Project queda completa la tabla de endpoints de la API (menos /auth/*).
 */
@RestController
@Tag(name = "Projects", description = "CRUD de proyectos y sus tareas. Borrar un proyecto arrastra sus tareas (cascada).")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /** GET /projects — todos los proyectos como ProjectResponse. */
    @Operation(summary = "Lista todos los proyectos",
            description = "Devuelve todos los proyectos como ProjectResponse (lista vacía si no hay ninguno).")
    @GetMapping("/projects")
    public List<ProjectResponse> getProjects() {
        return projectService.listar().stream()
                .map(ProjectMapper::aResponse)
                .toList();
    }

    /** GET /projects/{id} — 200 con ProjectResponse; 404 uniforme si no existe. */
    @Operation(summary = "Obtiene un proyecto por id",
            description = "200 con el ProjectResponse; 404 uniforme si el id no existe.")
    @GetMapping("/projects/{id}")
    public ProjectResponse getProject(@PathVariable("id") Long id) {
        Project proyecto = projectService.buscarPorId(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        return ProjectMapper.aResponse(proyecto);
    }

    /**
     * GET /projects/{id}/tasks — las tareas de un proyecto como TaskResponse. Distinción clave:
     * proyecto inexistente -> 404 (orElseThrow); proyecto sin tareas -> 200 con []. El filtro
     * ?status= es opcional (mismo enum que /tasks). Delega en ProjectService.tareasDe.
     */
    @Operation(summary = "Lista las tareas de un proyecto",
            description = "Tareas del proyecto como TaskResponse; 404 si el proyecto no existe, 200 con [] si no tiene tareas. Filtro opcional ?status=.")
    @GetMapping("/projects/{id}/tasks")
    public List<TaskResponse> getTareasDeProyecto(
            @PathVariable("id") Long id,
            @RequestParam(name = "status", required = false) TaskStatus status) {   // status: opcional
        projectService.buscarPorId(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        List<Task> tareas = projectService.tareasDe(id);
        if (status != null) {                          // filtro opcional por estado
            tareas = tareas.stream().filter(t -> t.getStatus() == status).toList();
        }
        return tareas.stream().map(TaskMapper::aResponse).toList();
    }

    /** GET /projects/{id}/summary — resumen de tareas; 404 uniforme si el proyecto no existe. */
    @Operation(summary = "Resume las tareas de un proyecto",
            description = "Devuelve el total, el conteo por estado y las tareas vencidas; 404 si el proyecto no existe.")
    @GetMapping("/projects/{id}/summary")
    public ProjectSummaryResponse getResumen(@PathVariable("id") Long id) {
        Project proyecto = projectService.buscarPorId(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        return projectService.resumen(proyecto);
    }

    /**
     * POST /projects — 201 + Location a /projects/{id}. @Valid dispara Bean Validation (400 si falla).
     * El owner sale del JWT — el Authentication (inyectado por Spring Security) trae el username
     * del token; el service lo resuelve a ownerId. El dueño es QUIEN crea, no una constante.
     */
    @Operation(summary = "Crea un proyecto",
            description = "El owner se toma del usuario autenticado (el username del JWT).")
    @PostMapping("/projects")
    public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody ProjectRequest request,
                                                         Authentication authentication) {
        Project creado = projectService.crear(request, authentication.getName());
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/projects/{id}")
                .buildAndExpand(creado.getId())
                .toUri();
        return ResponseEntity.created(location).body(ProjectMapper.aResponse(creado));
    }

    /** PUT /projects/{id} — reemplazo COMPLETO. 200 con ProjectResponse; 404 si no existe. */
    @Operation(summary = "Reemplaza un proyecto",
            description = "Conserva id, owner y createdAt; name y description vienen del cuerpo.")
    @PutMapping("/projects/{id}")
    public ProjectResponse updateProject(@PathVariable("id") Long id,
                                         @Valid @RequestBody ProjectRequest request) {
        Project actualizado = projectService.reemplazar(id, request);
        return ProjectMapper.aResponse(actualizado);
    }

    /**
     * DELETE /projects/{id} — 204 No Content; 404 si no existe. Borra en cascada las tareas del
     * proyecto (regla "no Task sin Project").
     *
     * La regla de negocio, aplicada: @PreAuthorize se evalúa ANTES del método: pasa si el
     * usuario es ADMIN o es el owner del proyecto (bean @projectSecurity, data-driven). Un USER que no
     * es owner -> 403 (la API SÍ sabe quién es, por eso 403 y no 401). Proyecto inexistente ->
     * esOwner devuelve true a propósito para que hable el 404 del servicio.
     */
    @Operation(summary = "Borra un proyecto y sus tareas",
            description = "Solo ADMIN o el owner. Un USER no-owner recibe 403.")
    @PreAuthorize("hasRole('ADMIN') or @projectSecurity.esOwner(#id, authentication.name)")
    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable("id") Long id) {
        projectService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>14s</sub>

### `view`

**view the file at C:\\Users\\franc\\taskflow-copilot-FranciscoGaleana\\src\\main\\resources\\application-test.yml.**

`C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\main\resources\application-test.yml`

<details>
<summary>26 lines</summary>

```
# application-test.yml — perfil 'test' (se activa con @ActiveProfiles("test")).
#
# Regla: los tests NO tocan los datos reales. El runtime usa H2 en ARCHIVO
# (data/taskflow.mv.db); los @SpringBootTest usan H2 en MEMORIA, efímera y con esquema fresco, así
# NADA se escribe en el archivo.
#
# ${random.uuid} en el nombre de la BD: cada contexto de Spring (el de los MockMvc y el de contextLoads
# se cachean por separado) recibe una BD en memoria DISTINTA -> no se contaminan entre sí. DB_CLOSE_DELAY=-1
# mantiene viva la BD mientras el contexto exista (aunque el pool cierre conexiones).
#
# NOTA: @DataJpaTest NO usa este perfil — trae su propia BD embebida (auto-reemplazo del datasource).
# Este perfil es para la suite @SpringBootTest (los tests de integration/: MockMvc + contextLoads).
spring:
  datasource:
    url: jdbc:h2:mem:taskflow-test-${random.uuid};DB_CLOSE_DELAY=-1
    username: sa
    password: ""
  jpa:
    hibernate:
      ddl-auto: create-drop   # crea el esquema al arrancar el contexto, lo BORRA al pararlo (efímero)
    show-sql: false           # el log de los tests no se ahoga en SQL
    open-in-view: false
  h2:
    console:
      enabled: false


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>21s</sub>

### Copilot

La revisión detecta cinco casos faltantes: 401 sin token, lectura por usuario no propietario y respuestas con semilla para proyectos 1, 2 y 3. Añadiré una clase de integración nueva para cubrirlos sin tocar los tests existentes.

---

<sub>21s</sub>

### `apply_patch`

<details>
<summary>Arguments</summary>

```json
"*** Begin Patch\n*** Add File: src/test/java/com/taskflow/integration/ProjectSummaryIntegrationTest.java\n+package com.taskflow.integration;\n+\n+import com.jayway.jsonpath.JsonPath;\n+import org.junit.jupiter.api.Test;\n+import org.junit.jupiter.params.ParameterizedTest;\n+import org.junit.jupiter.params.provider.MethodSource;\n+import org.springframework.beans.factory.annotation.Autowired;\n+import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;\n+import org.springframework.boot.test.context.SpringBootTest;\n+import org.springframework.http.MediaType;\n+import org.springframework.test.context.ActiveProfiles;\n+import org.springframework.test.web.servlet.MockMvc;\n+import org.springframework.transaction.annotation.Transactional;\n+\n+import java.util.stream.Stream;\n+\n+import static org.junit.jupiter.api.Assertions.assertEquals;\n+import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;\n+import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;\n+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;\n+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;\n+\n+@SpringBootTest\n+@AutoConfigureMockMvc\n+@ActiveProfiles(\"test\")\n+@Transactional\n+class ProjectSummaryIntegrationTest {\n+\n+    @Autowired\n+    private MockMvc mockMvc;\n+\n+    @Test\n+    void getResumen_sinToken_devuelve401() throws Exception {\n+        mockMvc.perform(get(\"/projects/2/summary\"))\n+                .andExpect(status().isUnauthorized());\n+    }\n+\n+    @Test\n+    void getResumen_comoUsuarioNoPropietario_devuelve200() throws Exception {\n+        String token = tokenDe(\"ana\", \"ana123\");\n+\n+        mockMvc.perform(get(\"/projects/2/summary\")\n+                        .header(\"Authorization\", \"Bearer \" + token))\n+                .andExpect(status().isOk())\n+                .andExpect(jsonPath(\"$.projectId\").value(2))\n+                .andExpect(jsonPath(\"$.projectName\").value(\"App Móvil\"));\n+    }\n+\n+    @ParameterizedTest\n+    @MethodSource(\"resumenesDeSemilla\")\n+    void getResumen_conSemilla_devuelveConteosEsperados(\n+            long projectId, String projectName, int totalTasks,\n+            int todo, int inProgress, int done, int overdue) throws Exception {\n+        String token = tokenDe(\"ana\", \"ana123\");\n+\n+        mockMvc.perform(get(\"/projects/\" + projectId + \"/summary\")\n+                        .header(\"Authorization\", \"Bearer \" + token))\n+                .andExpect(status().isOk())\n+                .andExpect(jsonPath(\"$.projectId\").value(projectId))\n+                .andExpect(jsonPath(\"$.projectName\").value(projectName))\n+                .andExpect(jsonPath(\"$.totalTasks\").value(totalTasks))\n+                .andExpect(jsonPath(\"$.byStatus.TODO\").value(todo))\n+                .andExpect(jsonPath(\"$.byStatus.IN_PROGRESS\").value(inProgress))\n+                .andExpect(jsonPath(\"$.byStatus.DONE\").value(done))\n+                .andExpect(jsonPath(\"$.overdue\").value(overdue));\n+    }\n+\n+    private static Stream<org.junit.jupiter.params.provider.Arguments> resumenesDeSemilla() {\n+        return Stream.of(\n+                org.junit.jupiter.params.provider.Arguments.of(\n+                        1L, \"Plataforma TaskFlow\", 5, 3, 1, 1, 0),\n+                org.junit.jupiter.params.provider.Arguments.of(\n+                        2L, \"App Móvil\", 4, 1, 2, 1, 1),\n+                org.junit.jupiter.params.provider.Arguments.of(\n+                        3L, \"Migración Legacy\", 0, 0, 0, 0, 0));\n+    }\n+\n+    private String tokenDe(String username, String password) throws Exception {\n+        String body = \"\"\"\n+                { \"username\": \"%s\", \"password\": \"%s\" }\n+                \"\"\".formatted(username, password);\n+        String json = mockMvc.perform(post(\"/auth/login\")\n+                        .contentType(MediaType.APPLICATION_JSON)\n+                        .content(body))\n+                .andExpect(status().isOk())\n+                .andReturn().getResponse().getContentAsString();\n+        return JsonPath.read(json, \"$.token\");\n+    }\n+}\n*** End Patch\n"
```

</details>

```
Added 1 file(s): C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\test\java\com\taskflow\integration\ProjectSummaryIntegrationTest.java

[cost: 2% used · $0.29 left]
```


---

<sub>23s</sub>

### `apply_patch`

<details>
<summary>Arguments</summary>

```json
"*** Begin Patch\n*** Update File: src/test/java/com/taskflow/integration/ProjectSummaryIntegrationTest.java\n@@\n import org.junit.jupiter.api.Test;\n import org.junit.jupiter.params.ParameterizedTest;\n+import org.junit.jupiter.params.provider.Arguments;\n import org.junit.jupiter.params.provider.MethodSource;\n@@\n-import static org.junit.jupiter.api.Assertions.assertEquals;\n import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;\n@@\n-    private static Stream<org.junit.jupiter.params.provider.Arguments> resumenesDeSemilla() {\n+    private static Stream<Arguments> resumenesDeSemilla() {\n         return Stream.of(\n-                org.junit.jupiter.params.provider.Arguments.of(\n-                        1L, \"Plataforma TaskFlow\", 5, 3, 1, 1, 0),\n-                org.junit.jupiter.params.provider.Arguments.of(\n-                        2L, \"App Móvil\", 4, 1, 2, 1, 1),\n-                org.junit.jupiter.params.provider.Arguments.of(\n-                        3L, \"Migración Legacy\", 0, 0, 0, 0, 0));\n+                Arguments.of(1L, \"Plataforma TaskFlow\", 5, 3, 1, 1, 0),\n+                Arguments.of(2L, \"App Móvil\", 4, 1, 2, 1, 1),\n+                Arguments.of(3L, \"Migración Legacy\", 0, 0, 0, 0, 0));\n*** End Patch\n"
```

</details>

```
Modified 1 file(s): C:\Users\franc\taskflow-copilot-FranciscoGaleana\src\test\java\com\taskflow\integration\ProjectSummaryIntegrationTest.java

[cost: 2% used · $0.29 left]
```


---

<sub>47s</sub>

### `powershell`

**Ejecuta la suite completa de Maven**

<details>
<summary>Arguments</summary>

```json
{
  "command": "mvn -q test",
  "description": "Ejecuta la suite completa de Maven",
  "initial_wait": 120,
  "mode": "sync"
}
```

</details>

<details>
<summary>7 lines</summary>

```
Output too large to read at once (29.9 KB). Saved to: C:\Users\franc\AppData\Local\Temp\1796771846385-copilot-tool-output-28100-38119404-bb97-4b25-88fe-88d1cd05dc8f.txt
Consider using tools like rg (for searching), head/tail (for viewing start/end), view with view_range (for specific sections), or jq (for JSON) to examine portions of the output.

Preview (first 500 chars):
17:17:13.010 [main] INFO org.springframework.test.context.support.AnnotationConfigContextLoaderUtils -- Could not detect default configuration classes for test class [com.taskflow.integration.AuthControllerTest]: AuthControllerTest does not declare any static, non-private, non-final, nested classes annotated with @Configuration.
17:17:13.339 [main] INFO org.springframework.boot.test.context.SpringBootTestContextBootstrapper -- Found @SpringBootConfiguration com.taskflow.TaskflowApiApplication fo
<shellId: 0 completed with exit code 0>

[cost: 2% used · $0.29 left]
```

</details>


---

<sub>48s</sub>

### Copilot

Añadí `ProjectSummaryIntegrationTest`: `getResumen_sinToken_devuelve401`, `getResumen_comoUsuarioNoPropietario_devuelve200` y el parametrizado `getResumen_conSemilla_devuelveConteosEsperados`, que verifica los proyectos 1, 2 y 3.

`mvn -q test` terminó correctamente.

---

<sub>Generated by [GitHub Copilot CLI](https://github.com/features/copilot/cli)</sub>
