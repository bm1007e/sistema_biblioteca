package project.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.Set;


public record TituloRequest(
        @NotEmpty(message = "debe asignar al menos un id de autor") Set<@NotNull(message = "ningun ID de autor pue ser nulo") Long> autoresId,
        @NotEmpty(message = "debe asignar al menos un id de genero")Set<@NotNull(message = "ningun ID de genero pue ser nulo")Long> generosId,
        @NotBlank (message = "esta en blanco o no escribio un nombre") String nombreTitulo) {
}
