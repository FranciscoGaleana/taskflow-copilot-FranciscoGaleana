package com.taskflow.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * TaskAssigneeUpdateRequest — cuerpo del PATCH /tasks/{id}/assignee.
 * El endpoint solo permite cambiar el id del responsable.
 */
public record TaskAssigneeUpdateRequest(

        @NotNull(message = "El responsable es obligatorio.")
        @Positive(message = "El id del responsable debe ser mayor que cero.")
        Long assigneeId
) {
}
