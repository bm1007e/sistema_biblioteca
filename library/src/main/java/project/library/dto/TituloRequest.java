package project.library.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;


public record TituloRequest(@NotBlank (message = "esta en blanco o no escribio un nombre") List<Long> autorId, @NotBlank (message = "esta en blanco o no escribio un nombre")
List<Long> generoId, @NotBlank (message = "esta en blanco o no escribio un nombre") String nombreTitulo) {
}
