package project.library.dto;

import java.util.List;

public record TituloResponse(Long id, List<String> autor, List<String> genero) {
}
