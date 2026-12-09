# Proyecto final · Semana 3 · GitHub Copilot

**Alumno:** `Francisco Eduardo Galeana Gómez` · **Usuario de GitHub:** `FranciscoGaleana`

## 1. Qué construí

| | Feature | Especificación |
|---|---|---|
| [x] | `PATCH /tasks/{id}/assignee` — cambiar el responsable | [`specs/assignee.md`](../specs/assignee.md) |

## 2. El pull request

- **URL del PR (mergeado):** `https://github.com/FranciscoGaleana/taskflow-copilot-FranciscoGaleana/pull/5`
- **Commit del merge en `main`:** `b7cf166 (HEAD -> main, origin/main) Merge pull request #5 from FranciscoGaleana/feature/assignee`
- **Comentarios de Copilot code review:** `2`

## 3. Cómo lo hice

| Paso | Qué hice | Evidencia |
|---|---|---|
| Rama y spec | `git switch -c feature/assignee` y copié la spec a `specs/` | `git log --oneline main..feature/assignee` (antes del merge) |
| Implementación | `copilot -p "/crear-endpoint-taskflow …"` con `gpt-6-luna` | `semana3/sesion-implementacion.md` (tiene la línea `Skill "crear-endpoint-taskflow" loaded successfully`) |
| Revisión | agente `revisor` sobre `semana3/proyecto-final.diff` | `semana3/revision.md` (termina con `Veredicto: APROBADO`) |
| Tests | `mvn test` en verde | `87` |
| Comprobación REST | `verificar.ps1` con `casos-assignee.ps1` | sección 5 de este documento |
| Code review | Copilot en el PR | la pestaña *Files changed* del PR |

## 4. Qué hizo el agente y qué corregí yo

| # | Qué hizo mal el agente (archivo) | Quién lo detectó | Cómo quedó corregido |
|---|---|---|---|
| 1 | En `patchAssignee_tareaTerminada_devuelve422()` usó `TaskStatus.TODO` en el stub en lugar de `TaskStatus.DONE` - `ReasignarTareaControllerTest.java` | `Copilot Code Review` | Corregido a mano en VS Code cambiando el stub a `tarea(TaskStatus.DONE, 1L)` (commit `fix: comentarios de Copilot code review`) |
| 2 | *(Hallazgo falso)* Pidió agregar bloqueo transaccional o `@Version` por posible condición de carrera al reasignar - `TaskService.java` | Copilot code review | Rechazado en el hilo del PR: `Task` no usa `@Version` ni bloqueos en TaskFlow y la spec pide seguir el mismo patrón de validación en memoria que `PATCH /tasks/{id}/status` |

**Lo que el agente hizo bien a la primera**: Creó el DTO `TaskAssigneeUpdateRequest.java`, implementó la lógica en `TaskService.java` y el endpoint en `TaskController.java`, agregó las dos clases nuevas de tests (`ReasignarTareaServiceTest.java` y `ReasignarTareaControllerTest.java`) sin modificar ningún test existente en `main`, y pasó todas las comprobaciones REST (`16/16 OK`) a la primera.

## 5. Comprobaciones REST

```text
URL de la app: http://127.0.0.1:8080
Empaquetando con Maven (mvn -q package -DskipTests), tarda unos segundos...
App arrancando (PID 35460). Esperando a que /info responda...
App lista en 8 s.
[OK]    GET /tasks/overdue devuelve solo la tarea 7
[OK]    GET /tasks/unassigned devuelve las tareas 4 y 6
[OK]    GET /projects/1/summary
[OK]    GET /projects/2/summary
[OK]    GET /projects/3/summary
[OK]    GET /projects/99/summary responde 404
[OK]    GET /projects/1/summary sin token responde 401
[OK]    PATCH /tasks/4/assignee asigna a luis
[OK]    GET /tasks/4 conserva el responsable nuevo
[OK]    PATCH /tasks/4/status a DONE ahora responde 200
[OK]    PATCH /tasks/2/assignee (DONE) responde 422
[OK]    PATCH /tasks/99/assignee responde 404
[OK]    PATCH /tasks/6/assignee con {} responde 400 y nombra assigneeId
[OK]    PATCH /tasks/6/assignee con 0 responde 400
[OK]    PATCH /tasks/6/assignee sin token responde 401
App detenida (PID 35460).
[OK]    App apagada: el puerto 8080 ya no responde
RESULTADO: 16/16 OK
```

## 6. Créditos de la semana

| Qué | AI credits |
|---|---|
| Usados en diciembre según github.com (incluye semanas anteriores si usaste Copilot antes) | `0` |
| Implementación con la skill (`AI Credits` del PF-2) | `0.9` |
| Revisión del `revisor` (`AI Credits` del PF-3) | `0.58` |
| Correcciones del PF-4 y del PF-6, si hubo (`AI Credits`) | `0` |
