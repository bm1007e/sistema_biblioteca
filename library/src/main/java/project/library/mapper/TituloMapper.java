package project.library.mapper;

import org.springframework.stereotype.Component;
import project.library.dto.AutorInformacion;
import project.library.dto.GeneroInformacion;
import project.library.dto.TituloRequest;
import project.library.dto.TituloResponse;
import project.library.entity.Autor;
import project.library.entity.Genero;
import project.library.entity.Titulo;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class TituloMapper {

    public Titulo toEntity (String nombreTitulo, Set<Autor> autores, Set<Genero> generos) {
        Titulo nuevotitulo = new Titulo();
        nuevotitulo.setNombreTitulo(nombreTitulo);
           nuevotitulo.setAutores(autores);
          nuevotitulo.setGeneros(generos);
        return nuevotitulo;

    }

    public TituloResponse toResponse (Titulo titulo) {

        Set<AutorInformacion> autoresInformacionDTO = titulo.getAutores().stream()
                .map(m -> new AutorInformacion(m.getId(), m.getNombre()))
                .collect(Collectors.toSet());

        Set<GeneroInformacion> generoInformacionDTO = titulo.getGeneros().stream()
                .map(m -> new GeneroInformacion(m.getId(), m.getNombre()))
                .collect(Collectors.toSet());

        TituloResponse nuevoTituloResponse = new TituloResponse(
                titulo.getId(),
                autoresInformacionDTO,
                generoInformacionDTO,
                titulo.getNombreTitulo()
        );

        return nuevoTituloResponse;
    }
}
