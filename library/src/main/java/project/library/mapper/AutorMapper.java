package project.library.mapper;

import org.springframework.stereotype.Component;
import project.library.dto.AutorRequest;
import project.library.dto.AutorResponse;
import project.library.entity.Autor;


@Component
public class AutorMapper {

    public Autor toEntity (AutorRequest solicitud) {

        Autor autor = new Autor();
        autor.setNombre(solicitud.nombre()); // record: nombre()
        autor.setPaisDeNacimiento(solicitud.paisDeNacimiento());
        return autor;

    }

    public AutorResponse toResponse (Autor respuesta) {

        return new AutorResponse(
                respuesta.getId(),
                respuesta.getNombre(),
                respuesta.getPaisDeNacimiento()
        );
    }


}
