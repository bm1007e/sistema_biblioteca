package project.library.dto;

import java.util.List;
import java.util.Set;

public record TituloResponse(Long id, Set<AutorInformacion> autores, Set<GeneroInformacion> generos, String nombreTitulo) {
}
