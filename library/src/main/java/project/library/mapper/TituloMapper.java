package project.library.mapper;

import org.springframework.stereotype.Component;
import project.library.dto.TituloRequest;
import project.library.dto.TituloResponse;
import project.library.entity.Autor;
import project.library.entity.Titulo;

import java.util.Set;

@Component
public class TituloMapper {

    public Titulo toEntity (String nombreTitulo, Set<Autor> autores) {
        Titulo nuevotitulo = new Titulo();
        nuevotitulo.setNombre(nombreTitulo);
        nuevotitulo.setAutores(autores);
        /// nuevotitulo.setGeneros(nombreGeneros);
        return nuevotitulo;

    }

    public TituloResponse toResponse (Titulo titulo) {
        return null;
    }
}
