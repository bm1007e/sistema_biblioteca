package project.library.dto;

import java.util.List;

public record TituloResponse(Long id, List<AutorInformacion> autores, List<GeneroInformacion> generos, String nombreTitulo) {
}
