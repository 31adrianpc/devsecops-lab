package pe.adrian.devsecopslab.model;

import jakarta.validation.constraints.NotBlank;

public record CreateTaskRequest(
        @NotBlank(message = "El título no puede estar vacío") String title) {
}
